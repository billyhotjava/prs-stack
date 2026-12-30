# F15/S1：任务下发与执行

归属：[F15 任务与初摆](../../README.md)；前置：[F9/S4](../../../F9-客户-合同与项目点/stories/S4-项目点与项目团队/README.md)、[F5/S3](../../../F5-公共业务能力/stories/S3-消息与待办中心/README.md)；负责人：待确认；状态：DRAFT

## 场景
负责人创建任务并拆分给执行人。

- **主流程**：创建、分配、接收或拒接、反馈、完成；支持子任务与日程。
- **异常与边界**：有未完成子任务时不能结束；请假人员派工时提示。

## 规则
- 任务：待发起、执行中、已结束、作废
- 子任务含拒接
- 日志仅创建人可删且不得破坏单据关联

## 验收示例
Given 子任务 3 个完成 2 个  
When 结束任务  
Then 拒绝并列出未完成项。

## 覆盖的旧功能
- 接口 74 个：`AppDailyTaskInfoController`（9）、`AppExecuteTaskController`（10）、`AppTaskInfoController`（9）、`DailTaskInfoController`（6）、`ExecuteTaskController`（16）、`TaskInfoController`（11）、`TaskLogController`（5）、`TaskMonitorController`（4）、`TaskTemplateController`（4）。逐条见 [endpoints.csv](../../../../design/endpoints.csv)，按“去向 = F15/S1”筛选。
- 旧表：`t_daily_task_info`、`t_daily_task_item`、`t_daily_task_log`、`t_task_info`、`t_task_item`、`t_task_log`、`t_task_puchase_plant`、`t_task_template`。
- 旧接口仅用于核对覆盖，新接口按下方契约设计，不逐个复刻。

## 界面
列表、看板、日历三视图；手机端我的任务按今天、逾期、即将到期分组。

## 契约
/api/v1/tasks、/tasks/{id}/items；POST /task-items/{id}/accept、/reject、/finish。

## Task
| ID | 类型 | 产出 | 估算（点） | 前置 | 状态 |
|---|---|---|---|---|---|
| [T01](T01-任务模型合并方案.md) | 设计 | 任务模型合并方案 | 3 | [F2/S1](../../../../sprint-2-202612/features/F2-迁移清单与业务口径确认/stories/S1-补齐接口-表-页面清单与增量/README.md) | DRAFT |
| [T02](T02-任务服务.md) | 开发 | 任务服务 | 4 | [F15/S1/T01](./T01-任务模型合并方案.md) | DRAFT |
| [T03](T03-任务页面.md) | 开发 | 任务页面 | 4 | [F15/S1/T02](./T02-任务服务.md)、[F4/S5](../../../F4-界面框架与设计系统/stories/S5-移动端外壳与现场组件/README.md) | DRAFT |

## 完成标准
验收示例与异常场景在集成环境通过，权限与数据范围已验证，涉及界面时五类页面状态齐全。Task 全部完成不等于 Story 通过验收。
