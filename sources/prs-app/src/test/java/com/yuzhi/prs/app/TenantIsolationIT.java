package com.yuzhi.prs.app;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.yuzhi.prs.common.security.CurrentUser;
import com.yuzhi.prs.common.security.UserContextHolder;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.support.TransactionTemplate;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;
import org.testcontainers.utility.MountableFile;

/** 用部署同款建库脚本和账号，验证租户隔离由数据库执行。 */
@Testcontainers
@SpringBootTest(properties = {
    "spring.flyway.locations=classpath:db/migration,classpath:db/seed",
    "spring.datasource.hikari.maximum-pool-size=1"})
@AutoConfigureMockMvc
class TenantIsolationIT {

  @Container
  static final PostgreSQLContainer PG = new PostgreSQLContainer("postgres:18.7")
      .withDatabaseName("prs")
      .withUsername("postgres")
      .withEnv("PRS_PG_OWNER_PASSWORD", "owner-pw")
      .withEnv("PRS_PG_PASSWORD", "app-pw")
      .withCopyFileToContainer(
          MountableFile.forHostPath("../deploy/postgres/init/01-roles.sh", 0755),
          "/docker-entrypoint-initdb.d/01-roles.sh");

  @DynamicPropertySource
  static void datasource(DynamicPropertyRegistry registry) {
    registry.add("spring.datasource.url", PG::getJdbcUrl);
    registry.add("spring.datasource.username", () -> "prs_app");
    registry.add("spring.datasource.password", () -> "app-pw");
    registry.add("spring.flyway.user", () -> "prs_owner");
    registry.add("spring.flyway.password", () -> "owner-pw");
  }

  @Autowired
  MockMvc mvc;

  @Autowired
  JdbcClient jdbc;

  @Autowired
  PlatformTransactionManager txManager;

  @AfterEach
  void clearUser() {
    UserContextHolder.clear();
  }

  @Test
  void eachTenantSeesOnlyItsOwnProjects() throws Exception {
    for (String tenant : List.of("1", "2", "1")) {
      mvc.perform(get("/api/v1/projects")
              .header("X-DTS-User-Id", "u").header("X-DTS-Tenant-Id", tenant))
          .andExpect(status().isOk())
          .andExpect(jsonPath("$.data.total").value("1"))
          .andExpect(jsonPath("$.data.list[0].id").value("900" + tenant));
    }
  }

  @Test
  void anonymousRequestIsRejected() throws Exception {
    mvc.perform(get("/api/v1/projects")).andExpect(status().isUnauthorized());
  }

  @Test
  void invalidPageIsBadRequest() throws Exception {
    mvc.perform(get("/api/v1/projects?page=0")
            .header("X-DTS-User-Id", "u").header("X-DTS-Tenant-Id", "1"))
        .andExpect(status().isBadRequest());
  }

  @Test
  void noTenantSeesNothingEvenOnReusedConnection() {
    assertThat(asTenant("1", this::countProjects)).isEqualTo(1);
    assertThat(asTenant(null, this::countProjects)).isZero();
  }

  @Test
  void writingAnotherTenantsRowIsRejected() {
    assertThatThrownBy(() -> asTenant("1", () -> jdbc.sql("""
        INSERT INTO prs.project (id, tenant_id, name, status, type) VALUES (1, 2, 'x', '1', '1')
        """).update())).rootCause().hasMessageContaining("row-level security");
  }

  @Test
  void runtimeRoleCannotBypassRowLevelSecurity() {
    assertThat(jdbc.sql("""
        SELECT rolsuper OR rolbypassrls FROM pg_roles WHERE rolname = current_user
        """).query(Boolean.class).single()).isFalse();
  }

  /** 新增业务表忘记启用行级安全时在这里失败。 */
  @Test
  void everyBusinessTableForcesRowLevelSecurity() {
    assertThat(jdbc.sql("""
        SELECT c.relname FROM pg_class c
         WHERE c.relnamespace = 'prs'::regnamespace AND c.relkind IN ('r', 'p')
           AND NOT (c.relrowsecurity AND c.relforcerowsecurity
                    AND EXISTS (SELECT 1 FROM pg_policy p WHERE p.polrelid = c.oid))
        """).query(String.class).list()).isEmpty();
  }

  private int countProjects() {
    return jdbc.sql("SELECT count(*) FROM prs.project").query(Integer.class).single();
  }

  private int asTenant(String tenant, java.util.function.IntSupplier action) {
    if (tenant == null) {
      UserContextHolder.clear();
    } else {
      UserContextHolder.set(new CurrentUser("u", "u", "u", Set.of(), null, tenant));
    }
    return new TransactionTemplate(txManager).execute(s -> action.getAsInt());
  }
}
