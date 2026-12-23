# F12/S1：需求池与分派

归属：[F12 备货、采购与配送](../../README.md)；前置：[F13/S1](../../../F13-仓储管理/stories/S1-仓库与库存台账/README.md)；负责人：待确认；状态：DRAFT

## 场景
调度每天汇总待备货需求，决定从库存出还是去采购。

- **主流程**：单据通过后生成需求；按日期、项目、物品汇总；分配给仓库或采购员；可撤销重派。
- **异常与边界**：库存不足时提示可用量，允许拆分；已开始执行的不能直接撤销。

## 规则
- 同一需求不能重复分配
- 提供未来 7 天视图

## 验收示例
Given 需求 10 盆、库存 6 盆  
When 分派  
Then 6 盆锁库、4 盆转采购，合计 10。

## 覆盖的旧功能
- 接口 35 个：`AppPlantItemController`（2）、`AppPlantPickingGoodController`（6）、`DistributeInfoController`（4）、`DistributionController`（13）、`PlanPurchaseInfoController`（2）、`PlantItemController`（8）。逐条见 [endpoints.csv](../../../../design/endpoints.csv)，按“去向 = F12/S1”筛选。
- 旧表：`t_plan_purchase_info`、`t_plan_purchase_item`、`t_plant_picking_good`。
- 旧接口仅用于核对覆盖，新接口按下方契约设计，不逐个复刻。

## 界面
看板式备货池：按日期与项目分组，显示库存可用量，可拖选批量分派。

## 契约
/api/v1/supply/demands；POST /demands/assign、/revoke。

## Task
| ID | 类型 | 产出 | 估算（点） | 前置 | 状态 |
|---|---|---|---|---|---|
| [T01](T01-需求-分配与来源契约.md) | 设计 | 需求、分配与来源契约 | 3 | [F19/S1](../../../F19-跨模块业务闭环/stories/S1-模块契约与事件规范/README.md) | DRAFT |
| [T02](T02-需求与分派服务.md) | 开发 | 需求与分派服务 | 4 | [F12/S1/T01](./T01-需求-分配与来源契约.md) | DRAFT |
| [T03](T03-备货池页面.md) | 开发 | 备货池页面 | 4 | [F12/S1/T02](./T02-需求与分派服务.md)、[F4/S3](../../../F4-界面框架与设计系统/stories/S3-高效的列表-查询与表格/README.md) | DRAFT |

## 完成标准
验收示例与异常场景在集成环境通过，权限与数据范围已验证，涉及界面时五类页面状态齐全。Task 全部完成不等于 Story 通过验收。
