# F8：物品与价格（Feature / EPIC）

产品 Feature：PF-CATALOG；层次：模块；计划波次：W2；负责人：待确认；状态：DRAFT

## 目标
全系统使用同一份物品、规格、价格与组合设计，历史单据的价格不受后续调价影响。

## 范围
分类、属性、物品、规格价格、调价记录、组合设计、备品。

不包含：供应商比价与招采。

## 全局规则
- 单据保存成交时的名称、规格、单价快照
- 价格停用不影响历史单据

共享设计：[架构](../../design/architecture.md) · [模块关系](../../design/module-map.md) · [界面设计](../../design/ui-design.md)

## Story
| ID | 场景 | Task | 估算（点） | 前置 | 状态 |
|---|---|---|---|---|---|
| [S1](stories/S1-物品-分类与规格/README.md) | 物品、分类与规格 | 3 | 8 | [F1/S1](../../sprint-2-202612/features/F1-可靠的模块化单体底座/stories/S1-底座收敛为模块化单体并修复隔离/README.md) | DRAFT |
| [S2](stories/S2-价格与调价记录/README.md) | 价格与调价记录 | 2 | 5 | [F8/S1](stories/S1-物品-分类与规格/README.md) | DRAFT |
| [S3](stories/S3-组合设计与备品/README.md) | 组合设计与备品 | 2 | 4 | [F8/S1](stories/S1-物品-分类与规格/README.md) | DRAFT |

合计 3 个 Story、7 个 Task、17 点。估算为规划假设，未经团队校准。

## 联合验收
报花、采购、仓储都从物品模块取数，没有第二套物品定义。

## 完成标准
- 上述 Story 全部通过各自验收，联合验收有真实执行记录。
- 遗留缺陷有处理结论，未完成范围保留原编号。
