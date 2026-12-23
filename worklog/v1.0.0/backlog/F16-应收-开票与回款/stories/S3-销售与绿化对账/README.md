# F16/S3：销售与绿化对账

归属：[F16 应收、开票与回款](../../README.md)；前置：[F11/S5](../../../F11-报花单据/stories/S5-售花-内购与坏账/README.md)；负责人：待确认；状态：DRAFT

## 场景
财务处理售花应收与绿化工程应收。

- **主流程**：售花结束生成应收；选择个人收、单独收或摊入租金；绿化账单手工登记。
- **异常与边界**：已开票或已摊入的不能改结算方式。

## 规则
- 删除摊入后销售状态应回到待开票，旧系统误写为已开票，按签字结论修正

## 验收示例
Given 售花摊入 1 月租金  
When 删除该摊入  
Then 售花恢复待开票。

## 覆盖的旧功能
- 接口 10 个：`AfforestAccountController`（5）、`AppSaleAccountController`（1）、`SaleAccountController`（4）。逐条见 [endpoints.csv](../../../../design/endpoints.csv)，按“去向 = F16/S3”筛选。
- 旧表：`a_afforest_account`、`a_sale_account`、`a_sale_account_rent_item`。
- 旧接口仅用于核对覆盖，新接口按下方契约设计，不逐个复刻。

## 界面
销售、绿化两个页签，状态与金额汇总同屏。

## 契约
/api/v1/sales-receivables、/landscape-receivables。

## Task
| ID | 类型 | 产出 | 估算（点） | 前置 | 状态 |
|---|---|---|---|---|---|
| [T01](T01-销售与绿化应收服务.md) | 开发 | 销售与绿化应收服务 | 3 | [F16/S1/T01](../S1-月度租摆对账/T01-账单模型与结算周期规则.md) | DRAFT |
| [T02](T02-对账页面.md) | 开发 | 对账页面 | 2 | [F16/S3/T01](./T01-销售与绿化应收服务.md) | DRAFT |

## 完成标准
验收示例与异常场景在集成环境通过，权限与数据范围已验证，涉及界面时五类页面状态齐全。Task 全部完成不等于 Story 通过验收。
