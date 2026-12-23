# F13：仓储管理（Feature / EPIC）

产品 Feature：PF-WAREHOUSE；层次：模块；计划波次：W4；负责人：待确认；状态：DRAFT

## 目标
库存数量与价值准确，每一次增减都有单据来源。

## 范围
仓库与库存、出入库、调拨、报损、退货、回收入库。

不包含：自动化立体库、条码硬件管理。

## 全局规则
- 库存只由库存流水改变
- 可用量等于在库减锁定
- 不允许负库存
- 仓储模块只记录来源类型与编号，不依赖报花模块

共享设计：[架构](../../design/architecture.md) · [模块关系](../../design/module-map.md) · [界面设计](../../design/ui-design.md)

## Story
| ID | 场景 | Task | 估算（点） | 前置 | 状态 |
|---|---|---|---|---|---|
| [S1](stories/S1-仓库与库存台账/README.md) | 仓库与库存台账 | 3 | 10 | [F8/S1](../F8-物品与价格/stories/S1-物品-分类与规格/README.md)、[F9/S4](../F9-客户-合同与项目点/stories/S4-项目点与项目团队/README.md) | DRAFT |
| [S2](stories/S2-入库-出库与提货/README.md) | 入库、出库与提货 | 2 | 7 | [F13/S1](stories/S1-仓库与库存台账/README.md) | DRAFT |
| [S3](stories/S3-调拨/README.md) | 调拨 | 2 | 5 | [F13/S2](stories/S2-入库-出库与提货/README.md) | DRAFT |
| [S4](stories/S4-报损与退货/README.md) | 报损与退货 | 2 | 5 | [F13/S2](stories/S2-入库-出库与提货/README.md) | DRAFT |
| [S5](stories/S5-减花与换花回收/README.md) | 减花与换花回收 | 2 | 5 | [F13/S2](stories/S2-入库-出库与提货/README.md)、[F11/S4](../F11-报花单据/stories/S4-减花与调花/README.md) | DRAFT |

合计 5 个 Story、11 个 Task、32 点。估算为规划假设，未经团队校准。

## 联合验收
任一时点库存等于期初加流水合计；作废单据后数量与成本完整冲回。

## 完成标准
- 上述 Story 全部通过各自验收，联合验收有真实执行记录。
- 遗留缺陷有处理结论，未完成范围保留原编号。
