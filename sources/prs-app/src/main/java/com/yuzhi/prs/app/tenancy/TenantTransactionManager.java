package com.yuzhi.prs.app.tenancy;

import com.yuzhi.prs.common.security.CurrentUser;
import com.yuzhi.prs.common.security.UserContextHolder;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.sql.DataSource;
import org.springframework.jdbc.support.JdbcTransactionManager;
import org.springframework.transaction.TransactionDefinition;

/**
 * 每个事务开始时设置事务级 app.tenant_id，行级安全策略据此过滤。
 * 没有当前用户时不设置，策略返回 0 行并拒绝写入。业务表访问必须在事务内。
 */
class TenantTransactionManager extends JdbcTransactionManager {

  TenantTransactionManager(DataSource dataSource) {
    super(dataSource);
  }

  @Override
  protected void prepareTransactionalConnection(Connection con, TransactionDefinition definition)
      throws SQLException {
    super.prepareTransactionalConnection(con, definition);
    CurrentUser user = UserContextHolder.get();
    if (user == null) {
      return;
    }
    try (PreparedStatement ps =
        con.prepareStatement("SELECT set_config('app.tenant_id', ?, true)")) {
      ps.setString(1, user.tenantId());
      ps.execute();
    }
  }
}
