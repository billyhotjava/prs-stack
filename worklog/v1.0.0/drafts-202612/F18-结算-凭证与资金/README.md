# F18：结算、凭证与资金（Feature / EPIC）

产品 Feature：PF-LEDGER；层次：模块；计划波次：W6；负责人：待确认；状态：DRAFT

## 目标
业务单据按规则变成结算与凭证，借贷平衡、账期受控、资金可核对。

## 范围
账期科目、结算单、结算规则、凭证、银行流水与资金日报、手工与租金变动结算。

不包含：完整总账、三大财务报表、税务申报。

## 全局规则
- 借贷必须平衡
- 已过账或已关账数据只能冲销
- 同一业务来源不得重复生成
- 旧系统凭证审核与记账状态未真正使用，启用与否需签字

共享设计：[架构](../../design/architecture.md) · [模块关系](../../design/module-map.md) · [界面设计](../../design/ui-design.md)

## Story
| ID | 场景 | Task | 估算（点） | 前置 | 状态 |
|---|---|---|---|---|---|
| [S1](stories/S1-账期与会计科目/README.md) | 账期与会计科目 | 3 | 7 | [F2/S2](../../sprint-2-202612/features/F2-迁移清单与业务口径确认/stories/S2-财务口径与历史问题签字/README.md) | DRAFT |
| [S2](stories/S2-业务结算单/README.md) | 业务结算单 | 3 | 13 | [F18/S1](stories/S1-账期与会计科目/README.md)、[F19/S1](../F19-跨模块业务闭环/stories/S1-模块契约与事件规范/README.md) | DRAFT |
| [S3](stories/S3-结算规则配置/README.md) | 结算规则配置 | 3 | 10 | [F18/S2](stories/S2-业务结算单/README.md) | DRAFT |
| [S4](stories/S4-凭证/README.md) | 凭证 | 3 | 11 | [F18/S2](stories/S2-业务结算单/README.md)、[F18/S3](stories/S3-结算规则配置/README.md) | DRAFT |
| [S5](stories/S5-银行流水与资金日报/README.md) | 银行流水与资金日报 | 3 | 9 | [F18/S4](stories/S4-凭证/README.md) | DRAFT |
| [S6](stories/S6-手工结算与租金变动结算/README.md) | 手工结算与租金变动结算 | 2 | 5 | [F18/S2](stories/S2-业务结算单/README.md)、[F9/S3](../F9-客户-合同与项目点/stories/S3-合同租金变动/README.md) | DRAFT |

合计 6 个 Story、17 个 Task、55 点。估算为规划假设，未经团队校准。

## 联合验收
一个账期的结算、凭证、流水、科目汇总四者勾稽一致。

## 完成标准
- 上述 Story 全部通过各自验收，联合验收有真实执行记录。
- 遗留缺陷有处理结论，未完成范围保留原编号。
