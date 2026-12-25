# PRS v1.0.0 工作队列

版本目标：用模块化单体、PostgreSQL 与 React 重建花卉租赁系统，核心运营一次性切换。

## 总览
- 24 个 Feature（DRAFT 22、IN_PROGRESS 2）
- 109 个 Story（DONE 1、DRAFT 106、IN_PROGRESS 2）
- 303 个 Task（DONE 9、DRAFT 294），估算 837 点

点数只表示相对大小，团队人员与历史速度未确认，不能换算为工期或承诺日期。

## 执行波次
波次表示依赖顺序，不是日历时间。每个自然月建一个 Sprint，从 backlog 选取 Story，保留原编号。

| 波次 | 主题 | 出口条件 |
|---|---|---|
| W0 | 底座与依据 | F1、F2 完成；审批引擎与持久化方式有结论 |
| W1 | 身份、界面框架、公共能力 | 可登录、可按角色看到菜单；单号、附件、消息可用 |
| W2 | 审批与人事试点、基础物品 | 试点部门用新系统请假一个月 |
| W3 | 项目与实摆 | 位置、实摆、租金计算与旧系统对得上 |
| W4 | 报花、备货、仓储 | 首条换花主链在集成环境走通 |
| W5 | 监管、任务、工作台、跨模块联验 | 核心运营全部主链与作废补偿通过 |
| W6 | 应收、费用、结算凭证 | 历史账期重算差异可解释 |
| W7 | 迁移、并行核对、切换 | 两次演练达标，正式切换 |

以下 Story 不随所属 Feature 的波次：

| Story | 波次 | 原因 |
|---|---|---|
| [F4/S4](backlog/F4-界面框架与设计系统/stories/S4-单据填写与详情体验/README.md) 单据填写与详情体验 | W2 | 时间线组件需要审批接口 |
| [F4/S6](backlog/F4-界面框架与设计系统/stories/S6-可用性-兼容与无障碍验收/README.md) 可用性、兼容与无障碍验收 | W2 | 验收依赖 F4/S4 |
| [F19/S1](backlog/F19-跨模块业务闭环/stories/S1-模块契约与事件规范/README.md) 模块契约与事件规范 | W3 | 契约须先于 W4 各模块开发 |
| [F19/S6](backlog/F19-跨模块业务闭环/stories/S6-业务到财务主链/README.md) 业务到财务主链 | W6 | 财务模块完成后才能联合验证 |
| [F21/S1](backlog/F21-数据迁移与一次性切换/stories/S1-源库画像与映射规则/README.md) 源库画像与映射规则 | W3 | 数据画像与映射供 F10、F16 新旧对比使用 |
| [F22/S5](backlog/F22-质量-安全与运行保障/stories/S5-性能与容量/README.md) 性能与容量 | W6 | 压测对象为主链与月结 |

F22 的测试与观测从 W2 起持续进行。财务口径签字（F2/S2）是 W3 租金计算和整个 W6 的前置，越早开始越好。

## Feature 索引
| Feature | 稳定标识 | 层次 | 波次 | Story | Task | 点 | 状态 |
|---|---|---|---|---|---|---|---|
| [F1 可靠的模块化单体底座](sprint-2-202612/features/F1-可靠的模块化单体底座/README.md) | PF-BASE | 系统 | W0 | 3 | 12 | 20 | IN_PROGRESS |
| [F2 迁移清单与业务口径确认](sprint-2-202612/features/F2-迁移清单与业务口径确认/README.md) | PF-TRANSFER | 系统 | W0 | 3 | 9 | 17 | IN_PROGRESS |
| [F3 登录、组织与权限](backlog/F3-登录-组织与权限/README.md) | PF-IAM | 系统 | W1 | 4 | 15 | 33 | DRAFT |
| [F4 界面框架与设计系统](backlog/F4-界面框架与设计系统/README.md) | PF-UI | 界面 | W1 | 6 | 18 | 46 | DRAFT |
| [F5 公共业务能力](backlog/F5-公共业务能力/README.md) | PF-COMMON | 系统 | W1 | 6 | 15 | 37 | DRAFT |
| [F6 统一审批中心](backlog/F6-统一审批中心/README.md) | PF-WORKFLOW | 系统 | W2 | 3 | 8 | 23 | DRAFT |
| [F7 人事与请假](backlog/F7-人事与请假/README.md) | PF-HR | 模块 | W2 | 3 | 10 | 21 | DRAFT |
| [F8 物品与价格](backlog/F8-物品与价格/README.md) | PF-CATALOG | 模块 | W2 | 3 | 7 | 17 | DRAFT |
| [F9 客户、合同与项目点](backlog/F9-客户-合同与项目点/README.md) | PF-PROJECT | 模块 | W3 | 5 | 11 | 30 | DRAFT |
| [F10 实摆与租金基线](backlog/F10-实摆与租金基线/README.md) | PF-PLACEMENT | 模块 | W3 | 5 | 13 | 34 | DRAFT |
| [F11 报花单据](backlog/F11-报花单据/README.md) | PF-FLOWERBIZ | 模块 | W4 | 7 | 20 | 59 | DRAFT |
| [F12 备货、采购与配送](backlog/F12-备货-采购与配送/README.md) | PF-SUPPLY | 模块 | W4 | 4 | 10 | 31 | DRAFT |
| [F13 仓储管理](backlog/F13-仓储管理/README.md) | PF-WAREHOUSE | 模块 | W4 | 5 | 11 | 32 | DRAFT |
| [F14 养护、监管与盘点](backlog/F14-养护-监管与盘点/README.md) | PF-CARE | 模块 | W5 | 4 | 10 | 30 | DRAFT |
| [F15 任务与初摆](backlog/F15-任务与初摆/README.md) | PF-TASK | 模块 | W5 | 4 | 11 | 35 | DRAFT |
| [F16 应收、开票与回款](backlog/F16-应收-开票与回款/README.md) | PF-RECEIVABLE | 模块 | W6 | 5 | 12 | 39 | DRAFT |
| [F17 费用、报销与付款](backlog/F17-费用-报销与付款/README.md) | PF-PAYABLE | 模块 | W6 | 4 | 10 | 30 | DRAFT |
| [F18 结算、凭证与资金](backlog/F18-结算-凭证与资金/README.md) | PF-LEDGER | 模块 | W6 | 6 | 17 | 55 | DRAFT |
| [F19 跨模块业务闭环](backlog/F19-跨模块业务闭环/README.md) | PF-FLOW | 跨模块 | W5 | 6 | 15 | 50 | DRAFT |
| [F20 工作台与多端体验](backlog/F20-工作台与多端体验/README.md) | PF-WORKSPACE | 界面 | W5 | 4 | 11 | 30 | DRAFT |
| [F21 数据迁移与一次性切换](backlog/F21-数据迁移与一次性切换/README.md) | PF-CUTOVER | 系统 | W7 | 5 | 14 | 54 | DRAFT |
| [F22 质量、安全与运行保障](backlog/F22-质量-安全与运行保障/README.md) | PF-OPERATIONS | 系统 | W2 | 5 | 12 | 37 | DRAFT |
| [F23 经营报表与数据中台对接](backlog/F23-经营报表与数据中台对接/README.md) | PF-DATACONTRACT | 系统 | W7 | 3 | 7 | 21 | DRAFT |
| [F24 AI 助手与团队协作](sprint-3-202701/features/F24-AI-助手与团队协作/README.md) | PF-ASSISTANT | 系统 | W1 | 6 | 25 | 56 | DRAFT |

## Sprint
| Sprint | 目标 | 范围 | 状态 |
|---|---|---|---|
| sprint-1-202609 | 底座与三系统契约 | 归档于 [dts-rdc](https://github.com/billyhotjava/dts-rdc/tree/main/dts-worklog/spaces/prs/archive/prs-stack-worklog/v1.0.0) | 历史 |
| [sprint-2-202612](sprint-2-202612/README.md) | 修复底座，补齐清单，完成整体规划 | F1、F2 | IN_PROGRESS |
| [sprint-3-202701](sprint-3-202701/README.md) | AI 助手查询与报花草稿，首个登录页和业务页面 | F24、F3/S1、F4/S1/T01 | DRAFT |

## 切换单元
1. 人事试点（F7）可单独先切。
2. 核心运营（F8 至 F15、F19、F20）一次切换。
3. 财务（F16 至 F18）与旧系统并行核对至少一个完整账期后切换。

核心运营先切、财务仍在旧系统期间，财务所需业务数据如何提供，由 F21/S3/T01 与 F21/S4 一并设计。若结论是过渡成本过高，则财务与核心运营同时切换，并把并行核对提前到切换之前完成。

## 阻碍与外部依赖

| 事项 | 影响 | 需要谁 |
|---|---|---|
| 生产库只读访问或结构导出 | 29 张表无建表脚本，阻断映射与财务模型 | 运维 |
| 财务口径签字 | F10/S5、F16、F17、F18 | 财务负责人 |
| 各 Feature 负责人与团队容量 | 无法排日期 | 产品负责人 |
| 旧系统冻结日期 | 范围无法稳定 | 产品与业务负责人 |
| 目标浏览器、机型、现场网络 | 前端兼容与离线方案 | 客户 IT |
| 部署环境与恢复目标 | F22 | 客户 IT |
