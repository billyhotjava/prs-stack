# F18/S1：账期与会计科目

归属：[F18 结算、凭证与资金](../../README.md)；前置：[F2/S2](../../../../sprint-2-202612/features/F2-迁移清单与业务口径确认/stories/S2-财务口径与历史问题签字/README.md)；负责人：待确认；状态：DRAFT

## 场景
会计维护科目并按月开关账。

- **主流程**：科目树维护；关账前检查未完成事项；关账后拒绝写入；重开需授权。
- **异常与边界**：仍有未平衡凭证时不能关账。

## 规则
- 账期为 yyyyMM，与付款日期分开
- 业务日期落入已关账期时按顺延规则

## 验收示例
Given 1 月已关账  
When 新增 1 月凭证  
Then 被拒绝并提示可用账期。

## 覆盖的旧功能
- 接口 9 个：`AccountPeriodController`（4）、`SubjectController`（5）。逐条见 [endpoints.csv](../../../../design/endpoints.csv)，按“去向 = F18/S1”筛选。
- 旧表：`b_subject`、`f_account_period`。
- 旧接口仅用于核对覆盖，新接口按下方契约设计，不逐个复刻。

## 界面
关账检查清单逐项可跳转处理。

## 契约
/api/v1/accounting-periods、/accounts；POST /accounting-periods/{id}/close、/reopen。

## Task
| ID | 类型 | 产出 | 估算（点） | 前置 | 状态 |
|---|---|---|---|---|---|
| [T01](T01-账期-关账与顺延规则.md) | 设计 | 账期、关账与顺延规则 | 2 | [F2/S2](../../../../sprint-2-202612/features/F2-迁移清单与业务口径确认/stories/S2-财务口径与历史问题签字/README.md) | DRAFT |
| [T02](T02-账期与科目服务.md) | 开发 | 账期与科目服务 | 3 | [F18/S1/T01](./T01-账期-关账与顺延规则.md) | DRAFT |
| [T03](T03-账期与科目页面.md) | 开发 | 账期与科目页面 | 2 | [F18/S1/T02](./T02-账期与科目服务.md) | DRAFT |

## 完成标准
验收示例与异常场景在集成环境通过，权限与数据范围已验证，涉及界面时五类页面状态齐全。Task 全部完成不等于 Story 通过验收。
