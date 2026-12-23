# F7/S3：薪资与调休记录

归属：[F7 人事与请假](../../README.md)；前置：[F7/S1](../S1-员工档案与入离调转/README.md)；负责人：待确认；状态：DRAFT

## 场景
人事按模板登记薪资，员工查看自己的薪资与调休。

- **主流程**：模板定义项目；按月生成记录并录入；调休登记增减余额。
- **异常与边界**：已发布的薪资需撤回并留痕后才能修改。

## 规则
- 旧薪资初始化定时任务为空壳，不迁移
- 员工仅可见本人

## 验收示例
Given 员工甲  
When 以编号访问乙的薪资  
Then 返回 403。

## 覆盖的旧功能
- 接口 8 个：`SalaryTemplateController`（3）、`StaffSalaryRecordController`（2）、`StaffTakeRegisterController`（3）。逐条见 [endpoints.csv](../../../../design/endpoints.csv)，按“去向 = F7/S3”筛选。
- 旧表：`u_salary_template`、`u_staff_salary_record`、`u_staff_take_register`。
- 旧接口仅用于核对覆盖，新接口按下方契约设计，不逐个复刻。

## 界面
月度表格录入、差异高亮、发布确认；员工端为薪资条卡片。

## 契约
/api/v1/payroll-templates、/payroll-records、/compensatory-leaves。

## Task
| ID | 类型 | 产出 | 估算（点） | 前置 | 状态 |
|---|---|---|---|---|---|
| [T01](T01-薪资模板与记录服务.md) | 开发 | 薪资模板与记录服务 | 3 | [F7/S1](../S1-员工档案与入离调转/README.md) | DRAFT |
| [T02](T02-调休服务.md) | 开发 | 调休服务 | 1 | 无 | DRAFT |
| [T03](T03-薪资与调休页面.md) | 开发 | 薪资与调休页面 | 2 | [F7/S3/T01](./T01-薪资模板与记录服务.md)、[F7/S3/T02](./T02-调休服务.md) | DRAFT |

## 完成标准
验收示例与异常场景在集成环境通过，权限与数据范围已验证，涉及界面时五类页面状态齐全。Task 全部完成不等于 Story 通过验收。
