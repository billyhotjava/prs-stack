# F13/S1：仓库与库存台账

归属：[F13 仓储管理](../../README.md)；前置：[F8/S1](../../../F8-物品与价格/stories/S1-物品-分类与规格/README.md)、[F9/S4](../../../F9-客户-合同与项目点/stories/S4-项目点与项目团队/README.md)；负责人：待确认；状态：DRAFT

## 场景
库管查看可用、锁定、在途数量与成本。

- **主流程**：按仓库与规格查询，下钻流水；盘点或授权调整产生调整单。
- **异常与边界**：并发出库时后者提示可用量不足。

## 规则
- 成本方法须先由财务确认
- 旧系统允许直接改库存数和价格，新系统改为调整单加原因

## 验收示例
Given 可用 5 盆  
When 两人同时各出 4 盆  
Then 只有一单成功。

## 覆盖的旧功能
- 接口 24 个：`AppStockInfoController`（5）、`StockInfoController`（13）、`StorehouseInfoController`（6）。逐条见 [endpoints.csv](../../../../design/endpoints.csv)，按“去向 = F13/S1”筛选。
- 旧表：`s_stock_info`、`s_stock_item`、`s_storehouse_info`。
- 旧接口仅用于核对覆盖，新接口按下方契约设计，不逐个复刻。

## 界面
图片列表，可用、锁定、在途分列；缓养与闲置有标识；低库存提醒。

## 契约
/api/v1/warehouses、/stocks、/stocks/{id}/movements；POST /stock-adjustments。

## Task
| ID | 类型 | 产出 | 估算（点） | 前置 | 状态 |
|---|---|---|---|---|---|
| [T01](T01-库存流水-锁定与成本模型.md) | 设计 | 库存流水、锁定与成本模型 | 4 | [F2/S2](../../../../sprint-2-202612/features/F2-迁移清单与业务口径确认/stories/S2-财务口径与历史问题签字/README.md) | DRAFT |
| [T02](T02-库存核心服务.md) | 开发 | 库存核心服务 | 4 | [F13/S1/T01](./T01-库存流水-锁定与成本模型.md) | DRAFT |
| [T03](T03-库存页面.md) | 开发 | 库存页面 | 2 | [F13/S1/T02](./T02-库存核心服务.md) | DRAFT |

## 完成标准
验收示例与异常场景在集成环境通过，权限与数据范围已验证，涉及界面时五类页面状态齐全。Task 全部完成不等于 Story 通过验收。
