# F23：经营报表与数据中台对接（Feature / EPIC）

产品 Feature：PF-DATACONTRACT；层次：系统；计划波次：W7；负责人：待确认；状态：DRAFT

## 目标
管理者在新系统切换后仍能看到连续、可信的经营数据，智能问数使用同一口径。

## 范围
只读数据供给、在用固定报表替代、问数语义与权限。

不包含：在 PRS 内重建帆软、积木报表设计器和大屏。

## 全局规则
- 分析归数据中台，交易页面只保留业务必需的汇总
- 所有下游访问必须带租户隔离

共享设计：[架构](../../design/architecture.md) · [模块关系](../../design/module-map.md) · [界面设计](../../design/ui-design.md)

## Story
| ID | 场景 | Task | 估算（点） | 前置 | 状态 |
|---|---|---|---|---|---|
| [S1](stories/S1-数据契约与历史衔接/README.md) | 数据契约与历史衔接 | 3 | 9 | [F2/S1](../../sprint-2-202612/features/F2-迁移清单与业务口径确认/stories/S1-补齐接口-表-页面清单与增量/README.md)、[F21/S1](../F21-数据迁移与一次性切换/stories/S1-源库画像与映射规则/README.md) | DRAFT |
| [S2](stories/S2-在用报表替代/README.md) | 在用报表替代 | 2 | 7 | [F23/S1](stories/S1-数据契约与历史衔接/README.md) | DRAFT |
| [S3](stories/S3-智能问数衔接/README.md) | 智能问数衔接 | 2 | 5 | [F23/S1](stories/S1-数据契约与历史衔接/README.md) | DRAFT |

合计 3 个 Story、7 个 Task、21 点。估算为规划假设，未经团队校准。

## 联合验收
切换前后同一指标可对比，差异有说明。

## 完成标准
- 上述 Story 全部通过各自验收，联合验收有真实执行记录。
- 遗留缺陷有处理结论，未完成范围保留原编号。
