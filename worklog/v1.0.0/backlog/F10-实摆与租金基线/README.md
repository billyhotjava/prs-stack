# F10：实摆与租金基线（Feature / EPIC）

产品 Feature：PF-PLACEMENT；层次：模块；计划波次：W3；负责人：待确认；状态：DRAFT

## 目标
准确知道每个摆位现在摆着什么、从哪天开始、值多少租金，并能还原任意一天的状态。

## 范围
实摆台账、导入初始化、摆位调整、每日留存、租金计算。

不包含：报花单据流转（F11）；月结单（F16）。

## 全局规则
- 实摆只能由报花、调整、初摆转入、盘点差异四种业务动作改变，不允许直接改数
- 每次变动记录来源单据

共享设计：[架构](../../design/architecture.md) · [模块关系](../../design/module-map.md) · [界面设计](../../design/ui-design.md)

## Story
| ID | 场景 | Task | 估算（点） | 前置 | 状态 |
|---|---|---|---|---|---|
| [S1](stories/S1-实摆台账与汇总查询/README.md) | 实摆台账与汇总查询 | 3 | 9 | [F9/S5](../F9-客户-合同与项目点/stories/S5-楼号-楼层与摆位/README.md)、[F8/S3](../F8-物品与价格/stories/S3-组合设计与备品/README.md) | DRAFT |
| [S2](stories/S2-实摆导入与初始化/README.md) | 实摆导入与初始化 | 2 | 5 | [F10/S1](stories/S1-实摆台账与汇总查询/README.md)、[F5/S5](../F5-公共业务能力/stories/S5-Excel-导入导出/README.md) | DRAFT |
| [S3](stories/S3-摆位调整/README.md) | 摆位调整 | 2 | 5 | [F10/S1](stories/S1-实摆台账与汇总查询/README.md) | DRAFT |
| [S4](stories/S4-每日留存与历史还原/README.md) | 每日留存与历史还原 | 2 | 5 | [F10/S1](stories/S1-实摆台账与汇总查询/README.md) | DRAFT |
| [S5](stories/S5-统一租金计算/README.md) | 统一租金计算 | 4 | 10 | [F10/S4](stories/S4-每日留存与历史还原/README.md)、[F2/S2](../../sprint-2-202612/features/F2-迁移清单与业务口径确认/stories/S2-财务口径与历史问题签字/README.md) | DRAFT |

合计 5 个 Story、13 个 Task、34 点。估算为规划假设，未经团队校准。

## 联合验收
任意日期实摆可还原，且与当期应收计算一致。

## 完成标准
- 上述 Story 全部通过各自验收，联合验收有真实执行记录。
- 遗留缺陷有处理结论，未完成范围保留原编号。
