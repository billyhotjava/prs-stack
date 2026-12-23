# PRS sources

花卉租赁系统的新后端：一个模块化单体 `prs-app`，加一个边缘鉴权服务 `prs-auth`。
架构与版本依据见 [`../worklog/v1.0.0/design/architecture.md`](../worklog/v1.0.0/design/architecture.md)。

| Maven 模块 | 端口 | 职责 |
|---|---|---|
| prs-common | — | 响应信封、分页、全局异常、Long 转字符串、`X-DTS-*` 身份上下文、OpenAPI |
| prs-auth | 8081 | Traefik forwardAuth 端点（JWT 与会话双模），只允许内网调用 |
| prs-app | 8080 | 全部业务模块、Flyway 迁移、租户隔离。新增模块见 [TEMPLATE.md](TEMPLATE.md) |

## 构建与测试（需 JDK 25；集成测试需 Docker）
```bash
mvn -B verify
```

## 本地运行与验证
```bash
cp deploy/.env.example deploy/.env
docker compose -f deploy/docker-compose.dev.yml up -d --build

EDGE=http://localhost:38080
token() { curl -s http://localhost:38082/realms/flower-test/protocol/openid-connect/token \
  -d grant_type=password -d client_id=prs-app -d username=$1 -d password=test1234 \
  | python3 -c "import sys,json;print(json.load(sys.stdin)['access_token'])"; }

curl -s $EDGE/actuator/health
curl -s -o /dev/null -w "%{http_code}\n" $EDGE/api/v1/me                      # 401
curl -s $EDGE/api/v1/me -H "Authorization: Bearer $(token alice)"             # 租户 1
curl -s $EDGE/api/v1/projects -H "Authorization: Bearer $(token alice)"       # 只有 9001
curl -s $EDGE/api/v1/projects -H "Authorization: Bearer $(token bob)"         # 只有 9002
```

旧 dev 数据卷由建库超级用户创建表，与当前账号划分不兼容，需先 `docker compose -f deploy/docker-compose.dev.yml down -v` 重建。

## 约定
- 数据库三个账号：`postgres` 只建库，`prs_owner` 跑迁移，`prs_app` 运行应用。应用不得用前两者连接，超级用户会绕过行级安全。
- 单号用数据库计数表按（租户、单据类型、期间）取号，不查最大值加一。
- 旧系统数据通过离线迁移工具一次性导入，应用内不提供同步接口。
