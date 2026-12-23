# F13/S2：入库、出库与提货

归属：[F13 仓储管理](../../README.md)；前置：[F13/S1](../S1-仓库与库存台账/README.md)；负责人：待确认；状态：DRAFT

## 场景
库管按待办确认出入库，提货人签收。

- **主流程**：业务动作生成待入或待出单；库管核对数量后确认；出库经待提货、待配送到完成。
- **异常与边界**：拒绝出库需写原因并通知来源；重复确认返回已处理。

## 规则
- 旧入库 7 类、出库 9 类统一为来源类型
- 同一来源动作只生成一张单

## 验收示例
Given APP 重复点击确认入库  
When 请求到达两次  
Then 库存只增加一次。

## 覆盖的旧功能
- 接口 21 个：`AppExWarehousingController`（7）、`AppWarehousingController`（4）、`ExWarehouseInfoController`（4）、`WarehousingInfoController`（6）。逐条见 [endpoints.csv](../../../../design/endpoints.csv)，按“去向 = F13/S2”筛选。
- 旧表：`t_ex_warehouse_info`、`t_ex_warehouse_item`、`t_warehousing_info`、`t_warehousing_item`。
- 旧接口仅用于核对覆盖，新接口按下方契约设计，不逐个复刻。

## 界面
按来源与项目分组的待办；扫码核对；批量确认与随货单打印。

## 契约
/api/v1/stock-ins、/stock-outs；POST /{id}/confirm、/reject、/pick-up。

## Task
| ID | 类型 | 产出 | 估算（点） | 前置 | 状态 |
|---|---|---|---|---|---|
| [T01](T01-出入库服务与事件.md) | 开发 | 出入库服务与事件 | 4 | [F13/S1/T02](../S1-仓库与库存台账/T02-库存核心服务.md) | DRAFT |
| [T02](T02-PC-与移动出入库页面.md) | 开发 | PC 与移动出入库页面 | 3 | [F13/S2/T01](./T01-出入库服务与事件.md)、[F4/S5](../../../F4-界面框架与设计系统/stories/S5-移动端外壳与现场组件/README.md) | DRAFT |

## 完成标准
验收示例与异常场景在集成环境通过，权限与数据范围已验证，涉及界面时五类页面状态齐全。Task 全部完成不等于 Story 通过验收。
