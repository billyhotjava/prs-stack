package com.yuzhi.prs.app.project;

import com.yuzhi.prs.common.web.PageResult;
import java.util.List;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** 项目查询。SQL 不写租户条件，由行级安全过滤。 */
@Service
public class ProjectQueryService {

  private static final String WHERE = """
       WHERE del_flag = '0'
         AND (:status = '' OR status = :status)
         AND (:type = '' OR type = :type)
      """;

  private final JdbcClient jdbc;

  ProjectQueryService(JdbcClient jdbc) {
    this.jdbc = jdbc;
  }

  @Transactional(readOnly = true)
  public PageResult<ProjectSummary> list(String status, String type, int page, int size) {
    long total = jdbc.sql("SELECT count(*) FROM prs.project" + WHERE)
        .param("status", status)
        .param("type", type)
        .query(Long.class)
        .single();
    List<ProjectSummary> list = jdbc.sql(
            "SELECT id, code, name, status, type, manager_id FROM prs.project" + WHERE
                + " ORDER BY id LIMIT :size OFFSET :offset")
        .param("status", status)
        .param("type", type)
        .param("size", size)
        .param("offset", (long) (page - 1) * size)
        .query(ProjectSummary.class)
        .list();
    return new PageResult<>(page, size, total, list);
  }
}
