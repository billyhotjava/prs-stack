# F16：应收、开票与回款（Feature / EPIC）

产品 Feature：PF-RECEIVABLE；层次：模块；计划波次：W6；负责人：待确认；状态：DRAFT

## 目标
每月准确出具租摆、销售、绿化账单，开票与回款逐笔对应，欠款随时可查。

## 范围
月结、对账单、月租快照、销售与绿化对账、开票、回款核销。

不包含：税控平台直连（预留接口）；总账。

## 全局规则
- 账单确认后不可改，差错用调整单或冲销
- 开票额与回款额取实际单据，不由状态推断
- 金额按约定舍入

共享设计：[架构](../../design/architecture.md) · [模块关系](../../design/module-map.md) · [界面设计](../../design/ui-design.md)

## Story
| ID | 场景 | Task | 估算（点） | 前置 | 状态 |
|---|---|---|---|---|---|
| [S1](stories/S1-月度租摆对账/README.md) | 月度租摆对账 | 4 | 15 | [F10/S5](../F10-实摆与租金基线/stories/S5-统一租金计算/README.md)、[F9/S3](../F9-客户-合同与项目点/stories/S3-合同租金变动/README.md) | DRAFT |
| [S2](stories/S2-对账单输出与项目配置/README.md) | 对账单输出与项目配置 | 2 | 5 | [F16/S1](stories/S1-月度租摆对账/README.md)、[F5/S4](../F5-公共业务能力/stories/S4-单据打印/README.md) | DRAFT |
| [S3](stories/S3-销售与绿化对账/README.md) | 销售与绿化对账 | 2 | 5 | [F11/S5](../F11-报花单据/stories/S5-售花-内购与坏账/README.md) | DRAFT |
| [S4](stories/S4-开票/README.md) | 开票 | 2 | 7 | [F16/S1](stories/S1-月度租摆对账/README.md)、[F6/S2](../F6-统一审批中心/stories/S2-处理待办-驳回与重新提交/README.md) | DRAFT |
| [S5](stories/S5-回款核销与欠款跟踪/README.md) | 回款核销与欠款跟踪 | 2 | 7 | [F16/S4](stories/S4-开票/README.md)、[F18/S5](../F18-结算-凭证与资金/stories/S5-银行流水与资金日报/README.md) | DRAFT |

合计 5 个 Story、12 个 Task、39 点。估算为规划假设，未经团队校准。

## 联合验收
一个完整账期内新旧系统逐项目应收一致，差异全部有解释。

## 完成标准
- 上述 Story 全部通过各自验收，联合验收有真实执行记录。
- 遗留缺陷有处理结论，未完成范围保留原编号。
