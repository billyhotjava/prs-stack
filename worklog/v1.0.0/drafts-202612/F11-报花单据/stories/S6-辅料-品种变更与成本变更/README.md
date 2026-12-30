# F11/S6：辅料、品种变更与成本变更

归属：[F11 报花单据](../../README.md)；前置：[F11/S1](../S1-统一单据模型与状态机/README.md)、[F13/S1](../../../F13-仓储管理/stories/S1-仓库与库存台账/README.md)；负责人：待确认；状态：DRAFT

## 场景
项目领用辅料；仓库或项目需要更正品种或成本。

- **主流程**：辅料按项目年度预算领用；变更单确认后同时生成出入库调整。
- **异常与边界**：超预算时提示剩余额度并要求审批。

## 规则
- 辅料额度按当年已通过单据统计
- 品种变更一出一入必须同事务

## 验收示例
Given 项目剩余预算 100 元  
When 领用 150 元  
Then 进入超额审批。

## 覆盖的旧功能
- 接口 25 个：`AppChangeInfoController`（5）、`AppFlowerBizInfoIngredientsController`（7）、`ChangeInfoController`（5）、`FlowerBizInfoIngredientsController`（8）。逐条见 [endpoints.csv](../../../../design/endpoints.csv)，按“去向 = F11/S6”筛选。
- 旧表：`t_change_info`。
- 旧接口仅用于核对覆盖，新接口按下方契约设计，不逐个复刻。

## 界面
顶部显示预算进度；变更前后对照。

## 契约
类型 INGREDIENT；/api/v1/change-requests。

## Task
| ID | 类型 | 产出 | 估算（点） | 前置 | 状态 |
|---|---|---|---|---|---|
| [T01](T01-辅料预算与领用.md) | 开发 | 辅料预算与领用 | 2 | [F11/S1/T03](../S1-统一单据模型与状态机/T03-单据核心与状态机.md) | DRAFT |
| [T02](T02-品种与成本变更.md) | 开发 | 品种与成本变更 | 2 | [F13/S2](../../../F13-仓储管理/stories/S2-入库-出库与提货/README.md) | DRAFT |
| [T03](T03-辅料与变更页面.md) | 开发 | 辅料与变更页面 | 2 | [F11/S6/T01](./T01-辅料预算与领用.md)、[F11/S6/T02](./T02-品种与成本变更.md) | DRAFT |

## 完成标准
验收示例与异常场景在集成环境通过，权限与数据范围已验证，涉及界面时五类页面状态齐全。Task 全部完成不等于 Story 通过验收。
