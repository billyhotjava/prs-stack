# F12：备货、采购与配送（Feature / EPIC）

产品 Feature：PF-SUPPLY；层次：模块；计划波次：W4；负责人：待确认；状态：DRAFT

## 目标
把待备货需求按时分给库存或采购，直到送达现场并确认，过程随时可查。

## 范围
需求池与分派、市场采购录价、自主采购、配送接收、采购驳回。

不包含：供应商门户；车辆轨迹。

## 全局规则
- 需求来源可为报花、任务、初摆、自采，供应模块只记录来源类型与编号，不依赖来源模块
- 数量满足：需求等于库存分配加采购加取消

共享设计：[架构](../../design/architecture.md) · [模块关系](../../design/module-map.md) · [界面设计](../../design/ui-design.md)

## Story
| ID | 场景 | Task | 估算（点） | 前置 | 状态 |
|---|---|---|---|---|---|
| [S1](stories/S1-需求池与分派/README.md) | 需求池与分派 | 3 | 11 | [F13/S1](../F13-仓储管理/stories/S1-仓库与库存台账/README.md) | DRAFT |
| [S2](stories/S2-市场采购与录价/README.md) | 市场采购与录价 | 3 | 8 | [F12/S1](stories/S1-需求池与分派/README.md) | DRAFT |
| [S3](stories/S3-配送与现场接收/README.md) | 配送与现场接收 | 2 | 7 | [F12/S2](stories/S2-市场采购与录价/README.md)、[F13/S2](../F13-仓储管理/stories/S2-入库-出库与提货/README.md) | DRAFT |
| [S4](stories/S4-自主采购与采购驳回/README.md) | 自主采购与采购驳回 | 2 | 5 | [F12/S3](stories/S3-配送与现场接收/README.md) | DRAFT |

合计 4 个 Story、10 个 Task、31 点。估算为规划假设，未经团队校准。

## 联合验收
任一需求能查到来自库存还是采购、谁负责、现在在哪一步。

## 完成标准
- 上述 Story 全部通过各自验收，联合验收有真实执行记录。
- 遗留缺陷有处理结论，未完成范围保留原编号。
