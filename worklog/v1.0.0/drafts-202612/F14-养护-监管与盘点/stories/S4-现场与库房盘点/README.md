# F14/S4：现场与库房盘点

归属：[F14 养护、监管与盘点](../../README.md)；前置：[F13/S1](../../../F13-仓储管理/stories/S1-仓库与库存台账/README.md)、[F10/S1](../../../F10-实摆与租金基线/stories/S1-实摆台账与汇总查询/README.md)；负责人：待确认；状态：DRAFT

## 场景
管理者发起盘点，人员按位置或货位清点并处理差异。

- **主流程**：生成盘点范围与快照、分配、清点、汇总差异、审核后调整。
- **异常与边界**：盘点期间发生的业务变动在差异中单独列出。

## 规则
- 合并旧盘点任务与监管盘点批次两套实现
- 差异审核后才影响实摆或库存

## 验收示例
Given 账面 10 盆、实盘 9 盆  
When 审核差异  
Then 生成一条减少 1 盆的调整流水。

## 覆盖的旧功能
- 接口 55 个：`AppInventoryController`（16）、`AppInventoryRoomController`（7）、`AppSuperviseCheckPositionController`（13）、`InventoryGreenController`（6）、`InventoryRoomController`（5）、`SuperviseCheckController`（8）。逐条见 [endpoints.csv](../../../../design/endpoints.csv)，按“去向 = F14/S4”筛选。
- 旧表：`t_inventory_green`、`t_inventory_info`、`t_inventory_item`、`t_inventory_room_info`、`t_inventory_room_item`、`t_supervise_check_batch`、`t_supervise_check_green`、`t_supervise_check_position`。
- 旧接口仅用于核对覆盖，新接口按下方契约设计，不逐个复刻。

## 界面
盲盘可选；平板双栏显示位置与清单；差异红绿标识并有文字。

## 契约
/api/v1/stocktakes；POST /{id}/assign、/count、/approve。

## Task
| ID | 类型 | 产出 | 估算（点） | 前置 | 状态 |
|---|---|---|---|---|---|
| [T01](T01-盘点统一模型.md) | 设计 | 盘点统一模型 | 2 | [F2/S3](../../../../sprint-2-202612/features/F2-迁移清单与业务口径确认/stories/S3-待决业务事项与旧系统冻结/README.md) | DRAFT |
| [T02](T02-盘点服务.md) | 开发 | 盘点服务 | 4 | [F14/S4/T01](./T01-盘点统一模型.md) | DRAFT |
| [T03](T03-盘点页面.md) | 开发 | 盘点页面 | 3 | [F14/S4/T02](./T02-盘点服务.md)、[F4/S5](../../../F4-界面框架与设计系统/stories/S5-移动端外壳与现场组件/README.md) | DRAFT |

## 完成标准
验收示例与异常场景在集成环境通过，权限与数据范围已验证，涉及界面时五类页面状态齐全。Task 全部完成不等于 Story 通过验收。
