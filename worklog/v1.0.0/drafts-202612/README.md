# 2026-12 的功能草案（F3 至 F23）

2026-12-30 起不再作为任务来源，仅供查阅业务规则、验收示例和旧接口去向。新的规划见 [工作队列](../sprint-queue.md)。

这里的估算、状态、前置关系和“AI 不能做”等约束均已失效。业务规则与[业务规格](../spec/README.md)不一致时，以规格和业务签字为准。

## 编号对照
`design/` 与 `spec/` 中出现的 F3 至 F23 都是这里的旧编号，按下表对应到新的 Feature。

| 旧编号 | Story | Task | 新 Feature |
|---|---|---|---|
| [F1 可靠的模块化单体底座](../sprint-2-202612/features/F1-可靠的模块化单体底座/README.md) | 3 | 12 | [底座、登录与公共能力](../backlog/PF-BASE-底座-登录与公共能力.md)（PF-BASE） |
| [F2 迁移清单与业务口径确认](../sprint-2-202612/features/F2-迁移清单与业务口径确认/README.md) | 3 | 9 | [底座、登录与公共能力](../backlog/PF-BASE-底座-登录与公共能力.md)（PF-BASE） |
| [F3 登录、组织与权限](F3-登录-组织与权限/README.md) | 4 | 15 | [底座、登录与公共能力](../backlog/PF-BASE-底座-登录与公共能力.md)（PF-BASE） |
| [F4 界面框架与设计系统](F4-界面框架与设计系统/README.md) | 6 | 18 | [电脑和手机双端界面](../backlog/PF-UI-电脑和手机双端界面.md)（PF-UI） |
| [F5 公共业务能力](F5-公共业务能力/README.md) | 6 | 15 | [底座、登录与公共能力](../backlog/PF-BASE-底座-登录与公共能力.md)（PF-BASE） |
| [F6 统一审批中心](F6-统一审批中心/README.md) | 3 | 8 | [审批与人事](../backlog/PF-APPROVAL-审批与人事.md)（PF-APPROVAL） |
| [F7 人事与请假](F7-人事与请假/README.md) | 3 | 10 | [审批与人事](../backlog/PF-APPROVAL-审批与人事.md)（PF-APPROVAL） |
| [F8 物品与价格](F8-物品与价格/README.md) | 3 | 7 | [客户、项目与实摆](../backlog/PF-PLACEMENT-客户-项目与实摆.md)（PF-PLACEMENT） |
| [F9 客户、合同与项目点](F9-客户-合同与项目点/README.md) | 5 | 11 | [客户、项目与实摆](../backlog/PF-PLACEMENT-客户-项目与实摆.md)（PF-PLACEMENT） |
| [F10 实摆与租金基线](F10-实摆与租金基线/README.md) | 5 | 13 | [客户、项目与实摆](../backlog/PF-PLACEMENT-客户-项目与实摆.md)（PF-PLACEMENT） |
| [F11 报花单据](F11-报花单据/README.md) | 7 | 20 | [报花、采购与仓储](../backlog/PF-FLOWERBIZ-报花-采购与仓储.md)（PF-FLOWERBIZ） |
| [F12 备货、采购与配送](F12-备货-采购与配送/README.md) | 4 | 10 | [报花、采购与仓储](../backlog/PF-FLOWERBIZ-报花-采购与仓储.md)（PF-FLOWERBIZ） |
| [F13 仓储管理](F13-仓储管理/README.md) | 5 | 11 | [报花、采购与仓储](../backlog/PF-FLOWERBIZ-报花-采购与仓储.md)（PF-FLOWERBIZ） |
| [F14 养护、监管与盘点](F14-养护-监管与盘点/README.md) | 4 | 10 | [养护、监管与任务](../backlog/PF-CARE-养护-监管与任务.md)（PF-CARE） |
| [F15 任务与初摆](F15-任务与初摆/README.md) | 4 | 11 | [养护、监管与任务](../backlog/PF-CARE-养护-监管与任务.md)（PF-CARE） |
| [F16 应收、开票与回款](F16-应收-开票与回款/README.md) | 5 | 12 | [财务](../backlog/PF-FINANCE-财务.md)（PF-FINANCE） |
| [F17 费用、报销与付款](F17-费用-报销与付款/README.md) | 4 | 10 | [财务](../backlog/PF-FINANCE-财务.md)（PF-FINANCE） |
| [F18 结算、凭证与资金](F18-结算-凭证与资金/README.md) | 6 | 17 | [财务](../backlog/PF-FINANCE-财务.md)（PF-FINANCE） |
| [F19 跨模块业务闭环](F19-跨模块业务闭环/README.md) | 6 | 15 | [报花、采购与仓储](../backlog/PF-FLOWERBIZ-报花-采购与仓储.md)（PF-FLOWERBIZ） |
| [F20 工作台与多端体验](F20-工作台与多端体验/README.md) | 4 | 11 | [电脑和手机双端界面](../backlog/PF-UI-电脑和手机双端界面.md)（PF-UI） |
| [F21 数据迁移与一次性切换](F21-数据迁移与一次性切换/README.md) | 5 | 14 | [数据迁移与切换](../backlog/PF-CUTOVER-数据迁移与切换.md)（PF-CUTOVER） |
| [F22 质量、安全与运行保障](F22-质量-安全与运行保障/README.md) | 5 | 12 | [底座、登录与公共能力](../backlog/PF-BASE-底座-登录与公共能力.md)（PF-BASE） |
| [F23 经营报表与数据中台对接](F23-经营报表与数据中台对接/README.md) | 3 | 7 | [智能体、问数、BI 与批量导入](../backlog/PF-ASSISTANT-智能体-问数-BI-与批量导入.md)（PF-ASSISTANT） |
| F24 AI 助手（已由 Sprint 3 的 F1 取代，旧稿见提交 `35ff74a`） | — | — | [智能体、问数、BI 与批量导入](../backlog/PF-ASSISTANT-智能体-问数-BI-与批量导入.md)（PF-ASSISTANT） |

F1、F2 保留在 Sprint 2，编号和记录不变。
