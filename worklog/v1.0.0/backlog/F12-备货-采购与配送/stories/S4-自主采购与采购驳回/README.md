# F12/S4：自主采购与采购驳回

归属：[F12 备货、采购与配送](../../README.md)；前置：[F12/S3](../S3-配送与现场接收/README.md)；负责人：待确认；状态：DRAFT

## 场景
项目或仓库人员自行采购；现场发现质量问题驳回。

- **主流程**：自采录入、确认、入库、报销；驳回记录责任与处理方式。
- **异常与边界**：已报销的自采不能直接作废，需先处理报销。

## 规则
- 自采状态：待确认、待入库、待报销、报销中、结束
- 重存时先冲销原出入库再重建且幂等

## 验收示例
Given 自采已入库未报销  
When 作废  
Then 库存冲回且可报销金额清除。

## 覆盖的旧功能
- 接口 17 个：`AppPurchaseRejectController`（1）、`AppSelfMiningIinfoController`（6）、`PurchaseRejectController`（1）、`RejectRecordController`（1）、`SelfMiningIinfoController`（8）。逐条见 [endpoints.csv](../../../../design/endpoints.csv)，按“去向 = F12/S4”筛选。
- 旧表：`t_purchase_reject`、`t_reject_record`、`t_self_mining_info`、`t_self_mining_item`。
- 旧接口仅用于核对覆盖，新接口按下方契约设计，不逐个复刻。

## 界面
自采单含照片与票据；驳回可直接从接收页发起。

## 契约
/api/v1/self-purchases；/api/v1/purchase-rejections。

## Task
| ID | 类型 | 产出 | 估算（点） | 前置 | 状态 |
|---|---|---|---|---|---|
| [T01](T01-自采与驳回服务.md) | 开发 | 自采与驳回服务 | 3 | [F13/S2](../../../F13-仓储管理/stories/S2-入库-出库与提货/README.md) | DRAFT |
| [T02](T02-自采与驳回页面.md) | 开发 | 自采与驳回页面 | 2 | [F12/S4/T01](./T01-自采与驳回服务.md) | DRAFT |

## 完成标准
验收示例与异常场景在集成环境通过，权限与数据范围已验证，涉及界面时五类页面状态齐全。Task 全部完成不等于 Story 通过验收。
