# F24：AI 助手与团队协作（Feature / EPIC）

产品 Feature：PF-ASSISTANT；层次：系统；计划波次：W1；负责人：待确认；状态：DRAFT

## 目标
员工用自己的账号通过 AI 助手查询业务、整理报花草稿，同事之间在 PRS 内完成提交与确认；业务规则、权限和数据始终由 PRS 掌握。

## 范围
AionUi 薄改造、统一登录、受控运行、PRS 业务工具（MCP）、报花草稿与人工确认、试点。

后续范围（本期不建 Story）：草稿转正式报花单（依赖 F11/S3/T03）；备货分配建议（依赖 F12/S1）；企业微信、钉钉、飞书入口；更多业务查询。

不包含：用 AI 代替租金、库存、审批、结算规则；多人共用同一个 AI 对话；让 AI 替员工执行代码；经营分析问数（归 F23/S3）。

## 全局规则
- AI 只能查询和生成草稿，正式提交与确认由人在 PRS 页面完成
- AI 助手是可更换的外壳；业务工具、草稿、权限、审计都在 PRS
- 每次调用使用员工本人身份，不设公共业务账号
- AI 助手停用时，PRS 的业务不受影响
- AionUi 自带的 Team Mode 是多个 AI 分工，不是员工协作，本期不使用

共享设计：[架构](../../../design/architecture.md) · [模块关系](../../../design/module-map.md) · [界面设计](../../../design/ui-design.md)

## 协作方式
```mermaid
flowchart LR
  U[员工] --> A[AI 助手 AionUi]
  A -->|本人令牌，仅限工具入口| M["/mcp 业务工具"]
  U --> W[PRS 页面]
  W -->|提交、确认、退回| P[PRS 权限、规则、事务]
  M -->|查询、预览、存草稿| P
  P --> DB[(PostgreSQL)]
```

## Story
| ID | 场景 | Task | 估算（点） | 前置 | 状态 |
|---|---|---|---|---|---|
| [S1](stories/S1-AionUi-基线与去留验证/README.md) | AionUi 基线与去留验证 | 4 | 8 | [F1/S1](../../../sprint-2-202612/features/F1-可靠的模块化单体底座/stories/S1-底座收敛为模块化单体并修复隔离/README.md) | DRAFT |
| [S2](stories/S2-统一登录与本人身份调用/README.md) | 统一登录与本人身份调用 | 4 | 11 | [F24/S1](stories/S1-AionUi-基线与去留验证/README.md)、[F3/S1](../../../backlog/F3-登录-组织与权限/stories/S1-统一登录与会话/README.md) | DRAFT |
| [S3](stories/S3-受控运行与服务器部署/README.md) | 受控运行与服务器部署 | 4 | 9 | [F24/S1](stories/S1-AionUi-基线与去留验证/README.md) | DRAFT |
| [S4](stories/S4-PRS-业务工具与只读查询/README.md) | PRS 业务工具与只读查询 | 4 | 9 | [F1/S1](../../../sprint-2-202612/features/F1-可靠的模块化单体底座/stories/S1-底座收敛为模块化单体并修复隔离/README.md) | DRAFT |
| [S5](stories/S5-报花草稿与人工确认/README.md) | 报花草稿与人工确认 | 5 | 12 | [F24/S4](stories/S4-PRS-业务工具与只读查询/README.md)、[F3/S1](../../../backlog/F3-登录-组织与权限/stories/S1-统一登录与会话/README.md)、[F1/S2](../../../sprint-2-202612/features/F1-可靠的模块化单体底座/stories/S2-版本升级与关键框架兼容验证/README.md) | DRAFT |
| [S6](stories/S6-小范围试点与下一步决定/README.md) | 小范围试点与下一步决定 | 4 | 7 | [F24/S2](stories/S2-统一登录与本人身份调用/README.md)、[F24/S3](stories/S3-受控运行与服务器部署/README.md)、[F24/S5](stories/S5-报花草稿与人工确认/README.md) | DRAFT |

合计 6 个 Story、25 个 Task、56 点。估算为规划假设，未经团队校准。

## 联合验收
alice 用 PRS 账号登录 AI 助手，查到自己的项目，把一段文字整理成草稿，在 PRS 页面核对后提交；dave 确认；bob 全程看不到该草稿；助手令牌不能调用确认接口；停用 AI 助手后草稿仍可在页面处理。

## 完成标准
- 上述 Story 全部通过各自验收，联合验收有真实执行记录。
- S1 结论为更换外壳时，S2、S3 按新外壳重写，保留原编号与结论。
- 遗留缺陷有处理结论，未完成范围保留原编号。
