# F17：费用、报销与付款（Feature / EPIC）

产品 Feature：PF-PAYABLE；层次：模块；计划波次：W6；负责人：待确认；状态：DRAFT

## 目标
员工预支、报销到付款全程清楚，不重复报销，不漏冲抵。

## 范围
预支、日常报销、采购报销与采购发票、付款与出纳确认。

不包含：银企直连付款。

## 全局规则
- 可报销金额必须扣除在途与已报销
- 付款由出纳执行，制单人不得付款
- 提交后的单据不可物理删除

共享设计：[架构](../../design/architecture.md) · [模块关系](../../design/module-map.md) · [界面设计](../../design/ui-design.md)

## Story
| ID | 场景 | Task | 估算（点） | 前置 | 状态 |
|---|---|---|---|---|---|
| [S1](stories/S1-预支与冲抵/README.md) | 预支与冲抵 | 3 | 8 | [F6/S2](../F6-统一审批中心/stories/S2-处理待办-驳回与重新提交/README.md) | DRAFT |
| [S2](stories/S2-日常报销/README.md) | 日常报销 | 2 | 7 | [F17/S1](stories/S1-预支与冲抵/README.md) | DRAFT |
| [S3](stories/S3-采购报销与采购发票/README.md) | 采购报销与采购发票 | 3 | 9 | [F17/S2](stories/S2-日常报销/README.md)、[F12/S2](../F12-备货-采购与配送/stories/S2-市场采购与录价/README.md) | DRAFT |
| [S4](stories/S4-付款与出纳确认/README.md) | 付款与出纳确认 | 2 | 6 | [F17/S2](stories/S2-日常报销/README.md)、[F3/S3](../F3-登录-组织与权限/stories/S3-角色与功能权限/README.md) | DRAFT |

合计 4 个 Story、10 个 Task、30 点。估算为规划假设，未经团队校准。

## 联合验收
任一采购行的已报销加在途加可报销等于采购金额。

## 完成标准
- 上述 Story 全部通过各自验收，联合验收有真实执行记录。
- 遗留缺陷有处理结论，未完成范围保留原编号。
