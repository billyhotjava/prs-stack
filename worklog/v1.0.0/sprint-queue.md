# PRS v1.0.0 工作队列

版本目标：重建花卉租赁系统。员工主要通过电脑和手机上的智能体完成工作，业务规则、库存与金额由 PRS 保证。核心运营一次性切换。

## 总览
- 9 个 Feature：IN_PROGRESS 1、DRAFT 8
- 已排入 Sprint 的 Story 14 个：DONE 1、IN_PROGRESS 2、DRAFT 11
- 已排入 Sprint 的 Task 54 个：DONE 9、DRAFT 45

未排入的 Feature 只写目标和范围，排入 Sprint 时再拆 Story 和 Task。点数只表示相对大小，不能换算为工期。

## Feature
| Feature | 稳定标识 | 波次 | 所在 Sprint | 状态 |
|---|---|---|---|---|
| [底座、登录与公共能力](backlog/PF-BASE-底座-登录与公共能力.md) | PF-BASE | W0 | Sprint 2 的 F1、F2；Sprint 3 的 F2 | IN_PROGRESS |
| [智能体、问数、BI 与批量导入](backlog/PF-ASSISTANT-智能体-问数-BI-与批量导入.md) | PF-ASSISTANT | W1 | Sprint 3 的 F1 | DRAFT |
| [电脑和手机双端界面](backlog/PF-UI-电脑和手机双端界面.md) | PF-UI | W1 | Sprint 3 的 F3 | DRAFT |
| [审批与人事](backlog/PF-APPROVAL-审批与人事.md) | PF-APPROVAL | W2 | 未排入 | DRAFT |
| [客户、项目与实摆](backlog/PF-PLACEMENT-客户-项目与实摆.md) | PF-PLACEMENT | W2 | 未排入 | DRAFT |
| [报花、采购与仓储](backlog/PF-FLOWERBIZ-报花-采购与仓储.md) | PF-FLOWERBIZ | W3 | 未排入 | DRAFT |
| [养护、监管与任务](backlog/PF-CARE-养护-监管与任务.md) | PF-CARE | W4 | 未排入 | DRAFT |
| [财务](backlog/PF-FINANCE-财务.md) | PF-FINANCE | W5 | 未排入 | DRAFT |
| [数据迁移与切换](backlog/PF-CUTOVER-数据迁移与切换.md) | PF-CUTOVER | W6 | 未排入 | DRAFT |

编号规则：每个 Sprint 内从 F1 开始；跨 Sprint 用稳定标识对应。旧的 F3 至 F24 与新 Feature 的对照见[旧草案说明](drafts-202612/README.md)。

## 执行波次
波次表示依赖顺序，不是日历时间。

| 波次 | 主题 | 出口条件 |
|---|---|---|
| W0 | 底座与依据 | 底座可用，业务口径和持久化方式有结论 |
| W1 | 智能体与双端入口 | 登录后可在两端查到本人权限内的可信数据，摆花清单可识别核对 |
| W2 | 审批人事、客户项目与实摆 | 试点部门可请假；导入批次可正式生效，实摆与租金对得上 |
| W3 | 报花、采购与仓储 | 换花主链和作废补偿走通，智能体可起草换花和备货方案 |
| W4 | 养护、监管与任务 | 语音养护、监管整改闭环 |
| W5 | 财务 | 历史账期重算差异可解释 |
| W6 | 迁移与切换 | 两次演练达标，正式切换 |

测试、安全、部署与观测从 W1 起随各波次进行。

## Sprint
| Sprint | 目标 | 范围 | 状态 |
|---|---|---|---|
| sprint-1-202609 | 底座与三系统契约 | 归档于 [dts-rdc](https://github.com/billyhotjava/dts-rdc/tree/main/dts-worklog/spaces/prs/archive/prs-stack-worklog/v1.0.0) | 历史 |
| [sprint-2-202612](sprint-2-202612/README.md) | 修复底座，补齐清单，完成整体规划 | PF-BASE | IN_PROGRESS |
| [sprint-3-202701](sprint-3-202701/README.md) | 电脑和手机共用的业务智能体 | PF-ASSISTANT、PF-BASE、PF-UI | DRAFT |

## 切换单元
1. 智能体的查询、图表可先于核心运营使用，不写业务数据。
2. 人事试点可单独先切。
3. 客户项目实摆、报花采购仓储、养护监管任务一次切换。
4. 财务与旧系统并行核对至少一个完整账期后切换。

核心运营先切、财务仍在旧系统期间，财务所需业务数据如何提供，在 PF-CUTOVER 中设计。若过渡成本过高，则两者同时切换，并把并行核对提前完成。

## 阻碍与外部依赖
| 事项 | 影响 | 需要谁 |
|---|---|---|
| ODS 只读账号、表清单与同步延迟 | PF-ASSISTANT 的问数、图表和导入匹配 | DTS 负责人 |
| 约 50 个真实经营问题及标准答案、约 10 份历史摆花表格 | 智能体验收 | 业务负责人 |
| 模型与语音服务的部署位置、数据外发范围 | PF-ASSISTANT | 产品负责人 |
| 员工使用的手机、方言地区、是否使用企业微信 | 手机外壳与语音 | 业务负责人 |
| 生产库只读访问或结构导出 | 13 张表无建表脚本，且需核对字段、索引与行数 | 运维 |
| 财务口径签字 | 金额类问数、租金计算、PF-FINANCE | 财务负责人 |
| 各 Feature 负责人与团队容量 | 无法排日期 | 产品负责人 |
| 旧系统冻结日期 | 范围无法稳定 | 产品与业务负责人 |
| 目标浏览器、部署环境与恢复目标 | 前端兼容、运行保障 | 客户 IT |
