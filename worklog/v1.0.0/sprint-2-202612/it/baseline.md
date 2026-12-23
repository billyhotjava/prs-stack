# 底座基线验证

日期：2026-12-23；对象：分支 `feat/prs-v1-foundation` 的 `sources/`；执行：Claude 在开发机上执行，未经测试团队或业务验收。

## 自动化测试
命令：`mvn -f sources/pom.xml verify`，JDK 25。结果：BUILD SUCCESS，15 条通过。

| 模块 | 通过 | 覆盖 |
|---|---|---|
| prs-common | 4 | 响应结构、身份头中文姓名编解码等 |
| prs-auth | 3 | 租户唯一且为数字，否则 403 |
| prs-app 边界 | 1 | ModularityTest |
| prs-app 集成 | 7 | PostgreSQL 18.7 上的租户隔离 |

`docker compose config` 通过；`helm lint` 0 失败，未部署到 K8s。

## 端到端
环境：`deploy/docker-compose.dev.yml` 全套，含 Traefik、Keycloak、Valkey、PostgreSQL。

| 检查 | 结果 | 受测产物 |
|---|---|---|
| 匿名访问 `/api/v1/me` | 401 | 正式镜像 |
| `/actuator/health` | 200 | 正式镜像 |
| alice（租户 1）查项目 | 只有 9001 | 正式镜像 |
| bob（租户 2）查项目 | 只有 9002 | 正式镜像 |
| alice 伪造 `X-DTS-Tenant-Id: 2` | 仍只有 9001 | 正式镜像 |
| 容器运行用户 | uid 65532 | 正式镜像 |
| 匿名并伪造身份头 | 401 | 挂载 jar |
| `/api/internal/sync/projects`、`/api/internal/auth/forward` | 404 | 挂载 jar |

环境启动后数秒内 Keycloak 未就绪，此时匿名请求会得到 500；就绪后恢复为 401。

## 原缺陷对照
在临时 PostgreSQL 18.4 容器中按原 compose 的账号配置复现：该账号同时具有超级用户与绕过行级安全权限，声明租户 1 后仍能读到租户 2 的项目。换成普通账号后只读到本租户项目。

## 已知问题与未验证项

| 项 | 状态 | 去向 |
|---|---|---|
| 三月原型后端测试 23 条中 1 条失败（`FinanceProjectionTest` 第 65 行） | 既有问题，未修 | F1/S3/T03 |
| `scripts/validate-pack.sh` 校验和过期 | 既有问题，未修 | F1/S3/T03 |
| 三月原型前端测试 | 未运行，缺依赖目录 | F1/S3/T03 |
| 远端 CI | 未运行。工作流只在推送 main 或发起 PR 时触发；`prototype` 作业预计因上述问题失败 | 首次运行后补记 |
| 镜像来源 | 本机无法连接 Docker Hub，改从 public.ecr.aws 拉取同版本镜像 | F22 制定镜像来源 |
| 性能、备份恢复、安全扫描、目标部署环境 | 未验证 | F22 |
