# F11/S4：减花与调花

归属：[F11 报花单据](../../README.md)；前置：[F11/S1](../S1-统一单据模型与状态机/README.md)、[F10/S5](../../../F10-实摆与租金基线/stories/S5-统一租金计算/README.md)；负责人：待确认；状态：DRAFT

## 场景
客户减少绿植，或调整品种、数量、盆架。

- **主流程**：减花选定数量与止租日、项目确认、安排回收；调花生成一减一加并计算差价。
- **异常与边界**：数量大于在摆数时拒绝；数量为零的明细允许删除。

## 规则
- 减花当日止租，减少额与回收分开处理
- 调花两侧必须同时成功

## 验收示例
Given 调花由 A 换为 B  
When 确认  
Then A 止租、B 起租且差额正确。

## 覆盖的旧功能
- 接口 31 个：`AppFlowerCutController`（9）、`AppFlowerTransferController`（8）、`FlowerBizInfoCutController`（7）、`FlowerTransferController`（7）。逐条见 [endpoints.csv](../../../../design/endpoints.csv)，按“去向 = F11/S4”筛选。
- 旧接口仅用于核对覆盖，新接口按下方契约设计，不逐个复刻。

## 界面
调花左右对照，显示月租差额。

## 契约
类型 CUT、TRANSFER、REMOVE_BASKET；动作 confirm-project、change-rent-end。

## Task
| ID | 类型 | 产出 | 估算（点） | 前置 | 状态 |
|---|---|---|---|---|---|
| [T01](T01-减花与调花规则.md) | 开发 | 减花与调花规则 | 4 | [F11/S1/T03](../S1-统一单据模型与状态机/T03-单据核心与状态机.md) | DRAFT |
| [T02](T02-减花与调花页面.md) | 开发 | 减花与调花页面 | 3 | [F11/S4/T01](./T01-减花与调花规则.md) | DRAFT |

## 完成标准
验收示例与异常场景在集成环境通过，权限与数据范围已验证，涉及界面时五类页面状态齐全。Task 全部完成不等于 Story 通过验收。
