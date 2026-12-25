# Sprint 3（2027-01）：AI 助手与团队协作首个可用版本

目标：员工用本人账号通过 AI 助手查询项目、整理报花草稿，由同事在 PRS 页面确认；同时交付新系统的首个登录页和业务页面。

时间盒：2027-01-01 至 2027-01-31；状态：DRAFT；交付目标：尚未评估。

业务正式单据不在本期：草稿确认后不占库存、不影响租金，待 F11 完成后再转正式报花单。

## 范围
| Story | 内容 | Task | 估算（点） | 优先级 | 状态 |
|---|---|---|---|---|---|
| [F24/S1](features/F24-AI-助手与团队协作/stories/S1-AionUi-基线与去留验证/README.md) | AionUi 基线与去留验证 | 4 | 8 | P0 | DRAFT |
| [F24/S2](features/F24-AI-助手与团队协作/stories/S2-统一登录与本人身份调用/README.md) | 统一登录与本人身份调用 | 4 | 11 | P1 | DRAFT |
| [F24/S3](features/F24-AI-助手与团队协作/stories/S3-受控运行与服务器部署/README.md) | 受控运行与服务器部署 | 4 | 9 | P1 | DRAFT |
| [F24/S4](features/F24-AI-助手与团队协作/stories/S4-PRS-业务工具与只读查询/README.md) | PRS 业务工具与只读查询 | 4 | 9 | P0 | DRAFT |
| [F24/S5](features/F24-AI-助手与团队协作/stories/S5-报花草稿与人工确认/README.md) | 报花草稿与人工确认 | 5 | 12 | P0 | DRAFT |
| [F24/S6](features/F24-AI-助手与团队协作/stories/S6-小范围试点与下一步决定/README.md) | 小范围试点与下一步决定 | 4 | 7 | P1 | DRAFT |
| [F3/S1](../backlog/F3-登录-组织与权限/stories/S1-统一登录与会话/README.md) | 统一登录与会话 | 4 | 8 | P0 | DRAFT |
| [F4/S1/T01](../backlog/F4-界面框架与设计系统/stories/S1-前端工程与应用外壳/T01-建立-web-h5-shared-工作区.md) | 建立前端工作区（该 Story 只选此 Task） | 1 | 3 | P0 | DRAFT |

统计：3 个 Feature、8 个 Story、30 个 Task（DRAFT 30）、67 点，其中 F24 为 25 个 Task、56 点。F3、F4 的内容仍在 backlog 原目录，此处只引用，不重复计数。

### 上期转入
Sprint 2 结束时仍未完成的工作保留原编号转入，不计入上面的统计。以下为 2026-12-25 的剩余量：

| Story | 剩余 Task | 剩余点数 | 与本期关系 |
|---|---|---|---|
| [F1/S2](../sprint-2-202612/features/F1-可靠的模块化单体底座/stories/S2-版本升级与关键框架兼容验证/README.md) | 3 | 7 | **T03 是 F24/S5/T02 的前置**，须优先；T02 升级 Boot 4.2 应在 F24/S4/T01 选型前后各跑一次测试 |
| [F1/S3](../sprint-2-202612/features/F1-可靠的模块化单体底座/stories/S3-三月原型处置与持续集成/README.md) | 2 | 2 | 持续集成，影响本期代码合入 |
| [F2/S1](../sprint-2-202612/features/F2-迁移清单与业务口径确认/stories/S1-补齐接口-表-页面清单与增量/README.md) | 2 | 3 | 不阻塞本期，影响后续业务模块 |
| [F2/S2](../sprint-2-202612/features/F2-迁移清单与业务口径确认/stories/S2-财务口径与历史问题签字/README.md) | 2 | 6 | 不阻塞本期，影响租金与财务 |
| [F2/S3](../sprint-2-202612/features/F2-迁移清单与业务口径确认/stories/S3-待决业务事项与旧系统冻结/README.md) | 3 | 4 | 不阻塞本期，须继续推进 |

### 容量不足时
人员与容量未确认，也没有历史速度，不能断定一个月内能全部完成。按以下顺序保留：

1. F24/S1、F24/S4：得出去留结论，并交付与外壳无关的业务工具。
2. F3/S1、F4/S1/T01、F24/S5：登录、页面与草稿确认，不依赖 AionUi，可用任意 MCP 客户端联调。
3. F24/S2、F24/S3：员工使用 AI 助手的条件，两项都通过前不得开放给员工。
4. F24/S6：最先移出；没有试点结论，不承诺减少后续页面。

## 执行顺序
```mermaid
flowchart LR
  S1[S1 去留验证] --> G{是否继续用 AionUi}
  G -->|是| S2[S2 登录与身份]
  G -->|是| S3[S3 受控部署]
  G -->|否| X[改用 qm 或内嵌助手，重排 S2 S3]
  S4[S4 业务工具] --> S5[S5 草稿与确认]
  L[F3/S1 登录、F4/S1/T01 前端] --> S5
  L --> S2
  S4 --> S2
  S2 --> S6[S6 联合验收与试点]
  S3 --> S6
  S5 --> S6
```

- 可并行的两条线：S1 验证外壳；S4、F3/S1、F4/S1/T01 建设 PRS 自身能力。
- 去留检查点：F24/S1/T04，建议不晚于 2027-01-15。
- 首次集成：F24/S4/T03 完成后，用测试账号从 MCP 客户端经 Traefik 查到项目，不等 AionUi 改造完成。

## 需要确认的事项
| 事项 | 暂定方案 | 影响 | 最晚 |
|---|---|---|---|
| 团队协作的含义 | 员工之间交接单据，不做多人共用一个 AI 对话 | F24 全部范围 | 开工前 |
| 现有 AionUi demo 的代码位置与改动 | 无默认，必须提供 | F24/S1/T01 | 开工前 |
| 谁维护 Rust 后端 | 无默认；没有人选时倾向更换外壳 | F24/S1/T04 | 去留检查点 |
| 客户与财务数据能否发往云端模型 | 不能；只用虚构或脱敏数据 | F24/S6 | F24/S6/T02 前 |
| 谁确认草稿 | 同租户 GM，提交人不能确认自己的 | F24/S5 | F24/S5/T01 前 |
| 员工常用企业微信、钉钉还是飞书 | 本期只做网页 | 后续范围 | F24/S6/T04 前 |
| 各 Task 负责人与可用时间 | 无默认 | 日期承诺 | 开工前 |

## 依据账本
| # | 事实 | 证据 | 影响 |
|---|---|---|---|
| 1 | AionCore 已按用户区分会话、定时任务、模型、MCP 配置和令牌 | AionCore 源码（2026-10-15 主干）`migrations/030_user_scope.sql`；未实际运行 | F24/S1/T02 验证 |
| 2 | AionCore 的外部用户接口绑定 AionPro 模式，没有 OIDC 登录 | 同上，`aionui-auth` | F24/S2 |
| 3 | AionCore 的进程管理注明不是安全沙箱；未发现角色、会话共享、审计表 | 同上，`containment.rs` 与全量检索 | F24/S1/T03、F24/S3 |
| 4 | 上游的多用户改造提案均未合并 | [AionUi #3960](https://github.com/iOfficeAI/AionUi/pull/3960)、[AionCore #815](https://github.com/iOfficeAI/AionCore/pull/815) | 只作参考 |
| 5 | qm 支持 OIDC 与按用户身份调用 MCP，但官方自称早期实验性软件，未发现国内渠道与中文界面 | [qm](https://github.com/yc-software/qm) README、SECURITY 与源码检索（2026-12-24） | 替代方案 |
| 6 | PRS 目前只有当前用户与项目列表两个业务接口，没有前端 | `sources/prs-app` | 本期只查项目，选入 F3/S1、F4/S1/T01 |
| 7 | 边缘只登记了 `/api/v1` 与健康检查，登录拦截只覆盖 `/api/**` | `deploy/traefik/dynamic/prs.yml`、`IdentityWebConfig` | F24/S4/T03 |
| 8 | 测试 realm 有租户 1 的 alice（PM）、dave（GM）和租户 2 的 bob；唯一客户端允许任意回调与密码直连，仅限开发 | `deploy/keycloak/realm-flower-test.json` | 验收账号；F24/S2 新建独立客户端 |

## 追溯
| 需求 | 设计 | 工作项 | 验证 |
|---|---|---|---|
| 用本地 Agent 支撑复杂操作 | architecture A-09 | F24/S4、F24/S5 | IT-03 至 IT-07 |
| 改造 AionUi 实现团队使用 | F24 规则 | F24/S1 至 F24/S3 | IT-01、IT-02、IT-08、IT-09 |
| 员工之间协作 | F24/S5 状态与权限 | F24/S5、F3/S1、F4/S1/T01 | IT-05 至 IT-07 |
| 用 AI 减少重构工作量 | — | F24/S6 | 试点报告 |

用例见 [it/README.md](it/README.md)。

## Gate
| Gate | 范围 | 状态 | 证据与缺口 |
|---|---|---|---|
| G0 | F24 | GAP | PRS 底座可运行（Sprint 2 基线）；AionUi 基线待 F24/S1/T01，上表“开工前”事项未确认 |
| G1 | F24 | GAP | 工作分解已完成；登录令牌、工具、草稿设计待 F24/S2/T01、F24/S4/T02、F24/S5/T01 |
| G2 | 全部 | PENDING | 未开发 |
| G3 | F24/S3 | PENDING | 部署、备份与恢复未做 |
| G4 | F24/S6 | PENDING | 联合验收与试点未执行 |
