# F15/S2：任务费用与决算

归属：[F15 任务与初摆](../../README.md)；前置：[F15/S1](../S1-任务下发与执行/README.md)；负责人：待确认；状态：DRAFT

## 场景
负责人登记费用、加班、货源，结束时核对收支。

- **主流程**：录入支出与收入、关联单据成本、生成决算、确认退款。
- **异常与边界**：关联单据作废后决算自动扣除并提示重算。

## 规则
- 成本口径为任务费用加关联项成本
- 报损、退货、自采按单据去重
- 结束时落定金额

## 验收示例
Given 任务关联一张有两张入库单的自采  
When 计算成本  
Then 自采成本只计一次。

## 覆盖的旧功能
- 接口 27 个：`AppTaskFinalAccountsController`（4）、`AppTaskGoodSourceRecordController`（4）、`AppTaskSpendRecordController`（3）、`AppTaskWorkOvertimeRecordController`（2）、`TaskFinalAccountsController`（4）、`TaskGoodSourceRecordController`（4）、`TaskSpendRecordController`（4）、`TaskWorkOvertimeRecordController`（2）。逐条见 [endpoints.csv](../../../../design/endpoints.csv)，按“去向 = F15/S2”筛选。
- 旧表：`t_task_good_source_record`、`t_task_spend_record`、`t_task_workovertime_record`。
- 旧接口仅用于核对覆盖，新接口按下方契约设计，不逐个复刻。

## 界面
收支两栏、可下钻来源；毛利仅授权可见。

## 契约
/api/v1/tasks/{id}/costs、/settlement。

## Task
| ID | 类型 | 产出 | 估算（点） | 前置 | 状态 |
|---|---|---|---|---|---|
| [T01](T01-任务成本口径与样例.md) | 设计 | 任务成本口径与样例 | 2 | [F2/S2](../../../../sprint-2-202612/features/F2-迁移清单与业务口径确认/stories/S2-财务口径与历史问题签字/README.md) | DRAFT |
| [T02](T02-费用与决算服务.md) | 开发 | 费用与决算服务 | 3 | [F15/S2/T01](./T01-任务成本口径与样例.md) | DRAFT |
| [T03](T03-费用与决算页面.md) | 开发 | 费用与决算页面 | 2 | [F15/S2/T02](./T02-费用与决算服务.md) | DRAFT |

## 完成标准
验收示例与异常场景在集成环境通过，权限与数据范围已验证，涉及界面时五类页面状态齐全。Task 全部完成不等于 Story 通过验收。
