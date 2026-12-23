/** 租户隔离：事务开始时向 PostgreSQL 声明当前租户，由行级安全执行过滤。 */
@org.springframework.modulith.ApplicationModule(displayName = "租户", allowedDependencies = {})
package com.yuzhi.prs.app.tenancy;
