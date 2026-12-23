# F17/S3：采购报销与采购发票

归属：[F17 费用、报销与付款](../../README.md)；前置：[F17/S2](../S2-日常报销/README.md)、[F12/S2](../../../F12-备货-采购与配送/stories/S2-市场采购与录价/README.md)；负责人：待确认；状态：DRAFT

## 场景
采购员按采购记录报销并补齐发票。

- **主流程**：选取可报销采购行、关联发票、审批、付款；差额票对冲。
- **异常与边界**：采购行被其他在途单占用时不可选，并显示单号。

## 规则
- 12 月新规则：额度扣在途
- 对冲额度取实收减立项且不为负
- 对冲只冲减不加额
- 默认账期随结算单，缺失取自然月

## 验收示例
Given 采购 1000 元、在途 300 元、已报 200 元  
When 新建报销  
Then 最多可报 500 元。

## 覆盖的旧功能
- 接口 11 个：`AppExpenseController`（1）、`AppPurchaseInvoiceController`（2）、`ExpenseController`（1）、`SettlementPurchaseInvoiceController`（7）。逐条见 [endpoints.csv](../../../../design/endpoints.csv)，按“去向 = F17/S3”筛选。
- 旧表：`f_expense_purchase_item`、`f_settlement_purchase_invoice`。
- 旧接口仅用于核对覆盖，新接口按下方契约设计，不逐个复刻。

## 界面
可报销清单分可用、在途、已报；H5 我的发票含账期筛选与欠票提醒。

## 契约
/api/v1/purchase-claims、/purchase-invoices；GET /purchase-claims/available。

## Task
| ID | 类型 | 产出 | 估算（点） | 前置 | 状态 |
|---|---|---|---|---|---|
| [T01](T01-可报销与对冲规则样例.md) | 设计 | 可报销与对冲规则样例 | 2 | [F2/S2](../../../../sprint-2-202612/features/F2-迁移清单与业务口径确认/stories/S2-财务口径与历史问题签字/README.md) | DRAFT |
| [T02](T02-采购报销与发票服务.md) | 开发 | 采购报销与发票服务 | 4 | [F17/S3/T01](./T01-可报销与对冲规则样例.md) | DRAFT |
| [T03](T03-采购报销与发票页面.md) | 开发 | 采购报销与发票页面 | 3 | [F17/S3/T02](./T02-采购报销与发票服务.md) | DRAFT |

## 完成标准
验收示例与异常场景在集成环境通过，权限与数据范围已验证，涉及界面时五类页面状态齐全。Task 全部完成不等于 Story 通过验收。
