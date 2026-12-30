# F11/S7：报花查询与汇总

归属：[F11 报花单据](../../README.md)；前置：[F11/S2](../S2-换花/README.md)、[F11/S3](../S3-加花-加盆架与起租确认/README.md)、[F11/S4](../S4-减花与调花/README.md)；负责人：待确认；状态：DRAFT

## 场景
项目经理与客服查看报花明细、当月汇总与成本。

- **主流程**：统一查询，按项目、养护人、类型、时间汇总并下钻。
- **异常与边界**：口径未签字的指标不上线。

## 规则
- 旧系统多个页面口径不同（单数是否过滤状态、时间取申请或完成），统一后标注口径说明

## 验收示例
Given 同一项目同一月份  
When 从明细与汇总查看  
Then 数量与金额一致。

## 覆盖的旧功能
- 接口 30 个：`AppFlowerNewspaperController`（23）、`FinaceBizFlowerController`（1）、`FlowerNewSpaperController`（2）、`FlowerSumController`（4）。逐条见 [endpoints.csv](../../../../design/endpoints.csv)，按“去向 = F11/S7”筛选。
- 旧接口仅用于核对覆盖，新接口按下方契约设计，不逐个复刻。

## 界面
指标旁有口径说明；明细与汇总同页切换。

## 契约
GET /api/v1/flower-orders/items、/flower-orders/statistics。

## Task
| ID | 类型 | 产出 | 估算（点） | 前置 | 状态 |
|---|---|---|---|---|---|
| [T01](T01-统一统计口径.md) | 设计 | 统一统计口径 | 2 | [F2/S2](../../../../sprint-2-202612/features/F2-迁移清单与业务口径确认/stories/S2-财务口径与历史问题签字/README.md) | DRAFT |
| [T02](T02-查询汇总服务与页面.md) | 开发 | 查询汇总服务与页面 | 3 | [F11/S7/T01](./T01-统一统计口径.md) | DRAFT |

## 完成标准
验收示例与异常场景在集成环境通过，权限与数据范围已验证，涉及界面时五类页面状态齐全。Task 全部完成不等于 Story 通过验收。
