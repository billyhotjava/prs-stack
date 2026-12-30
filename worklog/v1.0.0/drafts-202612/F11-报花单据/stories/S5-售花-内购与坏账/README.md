# F11/S5：售花、内购与坏账

归属：[F11 报花单据](../../README.md)；前置：[F11/S1](../S1-统一单据模型与状态机/README.md)、[F6/S2](../../../F6-统一审批中心/stories/S2-处理待办-驳回与重新提交/README.md)；负责人：待确认；状态：DRAFT

## 场景
销售、内部人员或项目经理处理不进入租摆的绿植业务。

- **主流程**：售花与内购录价审批后出库交付；坏账选实摆、说明责任方、签收确认。
- **异常与边界**：改总金额需权限与原因；坏账未签收不能结束。

## 规则
- 售花付款方式：个人收、单独收、摊入租金
- 坏账由公司或客户付费决定后续结算

## 验收示例
Given 坏账由客户付费  
When 签收完成  
Then 结算模块收到一条客户应收依据。

## 覆盖的旧功能
- 接口 40 个：`AppFlowerBizGiveController`（6）、`AppFlowerBizInfoBadDebtController`（8）、`AppFlowerBizSaleController`（6）、`FlowerBizGiveController`（7）、`FlowerBizInfoBadDebtController`（6）、`FlowerBizSaleController`（7）。逐条见 [endpoints.csv](../../../../design/endpoints.csv)，按“去向 = F11/S5”筛选。
- 旧接口仅用于核对覆盖，新接口按下方契约设计，不逐个复刻。

## 界面
售花显示毛利（授权）；坏账支持手机签名与照片。

## 契约
类型 SALE、GIFT、BAD_DEBT；动作 sign、change-amount。

## Task
| ID | 类型 | 产出 | 估算（点） | 前置 | 状态 |
|---|---|---|---|---|---|
| [T01](T01-售花与内购规则.md) | 开发 | 售花与内购规则 | 3 | [F11/S1/T03](../S1-统一单据模型与状态机/T03-单据核心与状态机.md) | DRAFT |
| [T02](T02-坏账规则与签收.md) | 开发 | 坏账规则与签收 | 2 | [F11/S1/T03](../S1-统一单据模型与状态机/T03-单据核心与状态机.md)、[F5/S2](../../../F5-公共业务能力/stories/S2-附件上传与访问/README.md) | DRAFT |
| [T03](T03-三类单据页面.md) | 开发 | 三类单据页面 | 3 | [F11/S5/T01](./T01-售花与内购规则.md)、[F11/S5/T02](./T02-坏账规则与签收.md) | DRAFT |

## 完成标准
验收示例与异常场景在集成环境通过，权限与数据范围已验证，涉及界面时五类页面状态齐全。Task 全部完成不等于 Story 通过验收。
