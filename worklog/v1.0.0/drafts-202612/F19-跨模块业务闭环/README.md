# F19：跨模块业务闭环（Feature / EPIC）

产品 Feature：PF-FLOW；层次：跨模块；计划波次：W5；负责人：待确认；状态：DRAFT

## 目标
业务从发起到财务结果全程贯通，任一环节变更或作废，上下游数量、金额、状态保持一致。

## 范围
模块契约与事件，报花、回收、监管、任务、财务五条主链，作废与驳回补偿。

不包含：各模块内部规则。

## 全局规则
- 强一致的数量与金额在同一本地事务完成
- 通知、统计用提交后事件
- 只调用公开接口，不读写他模块的表
- 依赖方向见 design/module-map.md

共享设计：[架构](../../design/architecture.md) · [模块关系](../../design/module-map.md) · [界面设计](../../design/ui-design.md)

## Story
| ID | 场景 | Task | 估算（点） | 前置 | 状态 |
|---|---|---|---|---|---|
| [S1](stories/S1-模块契约与事件规范/README.md) | 模块契约与事件规范 | 2 | 6 | [F1/S1](../../sprint-2-202612/features/F1-可靠的模块化单体底座/stories/S1-底座收敛为模块化单体并修复隔离/README.md) | DRAFT |
| [S2](stories/S2-报花到实摆的主链/README.md) | 报花到实摆的主链 | 3 | 10 | [F11/S3](../F11-报花单据/stories/S3-加花-加盆架与起租确认/README.md)、[F12/S3](../F12-备货-采购与配送/stories/S3-配送与现场接收/README.md)、[F13/S2](../F13-仓储管理/stories/S2-入库-出库与提货/README.md) | DRAFT |
| [S3](stories/S3-减花回收与监管整改链/README.md) | 减花回收与监管整改链 | 2 | 5 | [F13/S5](../F13-仓储管理/stories/S5-减花与换花回收/README.md)、[F14/S2](../F14-养护-监管与盘点/stories/S2-监管检查与整改/README.md) | DRAFT |
| [S4](stories/S4-任务与初摆链/README.md) | 任务与初摆链 | 2 | 6 | [F15/S3](../F15-任务与初摆/stories/S3-绿植方案与生成业务单/README.md)、[F15/S4](../F15-任务与初摆/stories/S4-初摆/README.md) | DRAFT |
| [S5](stories/S5-驳回-退回与作废补偿/README.md) | 驳回、退回与作废补偿 | 3 | 12 | [F19/S2](stories/S2-报花到实摆的主链/README.md) | DRAFT |
| [S6](stories/S6-业务到财务主链/README.md) | 业务到财务主链 | 3 | 11 | [F16/S5](../F16-应收-开票与回款/stories/S5-回款核销与欠款跟踪/README.md)、[F17/S4](../F17-费用-报销与付款/stories/S4-付款与出纳确认/README.md)、[F18/S5](../F18-结算-凭证与资金/stories/S5-银行流水与资金日报/README.md) | DRAFT |

合计 6 个 Story、15 个 Task、50 点。估算为规划假设，未经团队校准。

## 联合验收
五条主链的正常、部分、驳回、作废场景全部通过联合验证，守恒检查为零差异。

## 完成标准
- 上述 Story 全部通过各自验收，联合验收有真实执行记录。
- 遗留缺陷有处理结论，未完成范围保留原编号。
