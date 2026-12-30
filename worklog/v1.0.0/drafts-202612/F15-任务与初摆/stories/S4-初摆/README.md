# F15/S4：初摆

归属：[F15 任务与初摆](../../README.md)；前置：[F15/S3](../S3-绿植方案与生成业务单/README.md)、[F12/S1](../../../F12-备货-采购与配送/stories/S1-需求池与分派/README.md)、[F6/S2](../../../F6-统一审批中心/stories/S2-处理待办-驳回与重新提交/README.md)；负责人：待确认；状态：DRAFT

## 场景
新项目进场，从预算、备用金、采购到摆放转实摆。

- **主流程**：编制预算审批、申请备用金、采购配送、分楼层摆放、转入实摆、决算。
- **异常与边界**：实际超预算时提示并要求补充审批；转实摆前必须核对数量。

## 规则
- 复用任务、备货、付款能力，不再单建一套采购配送
- 旧初摆与初摆任务两条线合并

## 验收示例
Given 初摆 100 盆全部摆放  
When 转实摆  
Then 实摆新增 100 盆且来源为该初摆。

## 覆盖的旧功能
- 接口 67 个：`AppPendulumController`（11）、`AppPendulumPurchaseController`（7）、`AppPendulumTaskController`（9）、`PendulumBudgetController`（6）、`PendulumGreenPlanController`（8）、`PendulumImprestController`（6）、`PendulumInfoController`（8）、`PendulumPurchaseController`（7）、`PendulumStockController`（1）、`PendulumWorkRecordConroller`（1）、`TaskPendulumController`（3）。逐条见 [endpoints.csv](../../../../design/endpoints.csv)，按“去向 = F15/S4”筛选。
- 旧表：`i_pendulum_budget`、`i_pendulum_budget_item`、`i_pendulum_delivery_info`、`i_pendulum_delivery_info_item`、`i_pendulum_final_account_green`、`i_pendulum_final_account_other`、`i_pendulum_final_accounts`、`i_pendulum_green_plan`、`i_pendulum_imprest`、`i_pendulum_info`、`i_pendulum_personnel`、`i_pendulum_purchase`、`i_pendulum_purchase_item`、`i_pendulum_stock`、`i_pendulum_work_record`、`i_purchase_info`、`i_purchase_item`、`t_task_pose_green_related`。
- 旧接口仅用于核对覆盖，新接口按下方契约设计，不逐个复刻。

## 界面
阶段进度条；预算与实际对比；平板按楼层查看进度。

## 契约
/api/v1/initial-placements；POST /{id}/budget/submit、/convert。

## Task
| ID | 类型 | 产出 | 估算（点） | 前置 | 状态 |
|---|---|---|---|---|---|
| [T01](T01-初摆流程合并设计.md) | 设计 | 初摆流程合并设计 | 3 | [F2/S3](../../../../sprint-2-202612/features/F2-迁移清单与业务口径确认/stories/S3-待决业务事项与旧系统冻结/README.md) | DRAFT |
| [T02](T02-初摆服务.md) | 开发 | 初摆服务 | 5 | [F15/S4/T01](./T01-初摆流程合并设计.md) | DRAFT |
| [T03](T03-初摆页面.md) | 开发 | 初摆页面 | 4 | [F15/S4/T02](./T02-初摆服务.md) | DRAFT |

## 完成标准
验收示例与异常场景在集成环境通过，权限与数据范围已验证，涉及界面时五类页面状态齐全。Task 全部完成不等于 Story 通过验收。
