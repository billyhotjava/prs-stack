# F11：报花单据（Feature / EPIC）

产品 Feature：PF-FLOWERBIZ；层次：模块；计划波次：W4；负责人：待确认；状态：DRAFT

## 目标
换、加、减、调、售、赠、坏账、辅料、盆架共用一套单据与状态规则，每种业务只保留必要差异。

## 范围
单据模型与状态、十类业务、变更管理、查询汇总。

不包含：采购、配送、库存操作本身（F12、F13）。

## 全局规则
- 旧类型编码：1 换花、2 加花、3 减花、4 调花、6 坏账、7 售花、8 内购赠送、10 辅料、11 加盆架、12 减盆架。状态：20 草稿、1 审核、2 备货、3 核算、4 待结算、5 已结束、21 驳回、-1 作废

共享设计：[架构](../../design/architecture.md) · [模块关系](../../design/module-map.md) · [界面设计](../../design/ui-design.md)

## Story
| ID | 场景 | Task | 估算（点） | 前置 | 状态 |
|---|---|---|---|---|---|
| [S1](stories/S1-统一单据模型与状态机/README.md) | 统一单据模型与状态机 | 4 | 15 | [F10/S1](../F10-实摆与租金基线/stories/S1-实摆台账与汇总查询/README.md)、[F5/S1](../F5-公共业务能力/stories/S1-单号-字典与系统参数/README.md) | DRAFT |
| [S2](stories/S2-换花/README.md) | 换花 | 3 | 8 | [F11/S1](stories/S1-统一单据模型与状态机/README.md) | DRAFT |
| [S3](stories/S3-加花-加盆架与起租确认/README.md) | 加花、加盆架与起租确认 | 3 | 10 | [F11/S1](stories/S1-统一单据模型与状态机/README.md)、[F10/S5](../F10-实摆与租金基线/stories/S5-统一租金计算/README.md) | DRAFT |
| [S4](stories/S4-减花与调花/README.md) | 减花与调花 | 2 | 7 | [F11/S1](stories/S1-统一单据模型与状态机/README.md)、[F10/S5](../F10-实摆与租金基线/stories/S5-统一租金计算/README.md) | DRAFT |
| [S5](stories/S5-售花-内购与坏账/README.md) | 售花、内购与坏账 | 3 | 8 | [F11/S1](stories/S1-统一单据模型与状态机/README.md)、[F6/S2](../F6-统一审批中心/stories/S2-处理待办-驳回与重新提交/README.md) | DRAFT |
| [S6](stories/S6-辅料-品种变更与成本变更/README.md) | 辅料、品种变更与成本变更 | 3 | 6 | [F11/S1](stories/S1-统一单据模型与状态机/README.md)、[F13/S1](../F13-仓储管理/stories/S1-仓库与库存台账/README.md) | DRAFT |
| [S7](stories/S7-报花查询与汇总/README.md) | 报花查询与汇总 | 2 | 5 | [F11/S2](stories/S2-换花/README.md)、[F11/S3](stories/S3-加花-加盆架与起租确认/README.md)、[F11/S4](stories/S4-减花与调花/README.md) | DRAFT |

合计 7 个 Story、20 个 Task、59 点。估算为规划假设，未经团队校准。

## 联合验收
十类单据全流程可用，非法状态跳转全部被拒绝。

## 完成标准
- 上述 Story 全部通过各自验收，联合验收有真实执行记录。
- 遗留缺陷有处理结论，未完成范围保留原编号。
