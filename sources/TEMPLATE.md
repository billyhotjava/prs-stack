# 新增业务模块

PRS 是模块化单体。新增业务域 = 在 `prs-app` 的 `com.yuzhi.prs.app` 下加一个直接子包，不新建服务。

1. 建包 `com.yuzhi.prs.app.<模块>`，写 `package-info.java`，用 `@ApplicationModule(allowedDependencies = …)` 声明允许依赖的模块。
2. 包根目录的 `public` 类型是对其他模块开放的 API；实现类用包内可见，或放进子包。`ModularityTest` 会拒绝越界引用和循环依赖。
3. 需要同事务的跨模块写入，调用对方模块的公开服务；事后通知类协作发布领域事件。禁止直接读写其他模块的表。
4. 表放 `prs` schema，用 Flyway 新增 `V{n}__{说明}.sql`，必须有 `tenant_id`，并照 `V2__project.sql` 启用 `ENABLE` + `FORCE ROW LEVEL SECURITY` 和策略。`TenantIsolationIT` 会检查遗漏。
5. 读写业务表的服务方法必须带 `@Transactional`（只读用 `readOnly = true`）；租户在事务开始时设置，事务外查询返回 0 行。
6. 接口路径 `/api/v1/<资源>`，返回 `R<T>`，分页用 `PageResult<T>`。`/api/**` 默认要求登录。
