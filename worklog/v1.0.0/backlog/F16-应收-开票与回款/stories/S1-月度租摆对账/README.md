# F16/S1：月度租摆对账

归属：[F16 应收、开票与回款](../../README.md)；前置：[F10/S5](../../../F10-实摆与租金基线/stories/S5-统一租金计算/README.md)、[F9/S3](../../../F9-客户-合同与项目点/stories/S3-合同租金变动/README.md)；负责人：待确认；状态：DRAFT

## 场景
财务每月按项目生成应收账单并与客户核对。

- **主流程**：选择月份批量试算、查看加减花与变动明细、调整、确认；确认后生成次月基线。
- **异常与边界**：存在未确认起止租或缺少合同的项目列入异常清单，不静默跳过。

## 规则
- 确认账单与更新基线在同一事务
- 旧系统会先更新账单再吞掉快照异常，新系统不得沿用

## 验收示例
Given 月内加花、减花各一次  
When 生成账单  
Then 期初加增加减减少等于期末，金额与签字样例一致。

## 覆盖的旧功能
- 接口 18 个：`MonthAccountController`（14）、`ProjectMonthRentController`（3）、`ProjectSettlementRecordController`（1）。逐条见 [endpoints.csv](../../../../design/endpoints.csv)，按“去向 = F16/S1”筛选。
- 旧表：`a_flower_biz_accounting`、`a_green_accounting`、`a_green_accounting_temp`、`a_month_accounting`、`a_month_rent_snapshot`、`f_project_month_rent`、`p_project_settlement_record`、`p_project_user_settlement_record`。
- 旧接口仅用于核对覆盖，新接口按下方契约设计，不逐个复刻。

## 界面
批量试算进度；账单分期初、加、减、调、期末五段，可下钻单据与计算过程。

## 契约
/api/v1/rent-bills；POST /rent-bills/calculate、/{id}/confirm。

## Task
| ID | 类型 | 产出 | 估算（点） | 前置 | 状态 |
|---|---|---|---|---|---|
| [T01](T01-账单模型与结算周期规则.md) | 设计 | 账单模型与结算周期规则 | 3 | [F2/S2](../../../../sprint-2-202612/features/F2-迁移清单与业务口径确认/stories/S2-财务口径与历史问题签字/README.md) | DRAFT |
| [T02](T02-账单试算与确认服务.md) | 开发 | 账单试算与确认服务 | 5 | [F16/S1/T01](./T01-账单模型与结算周期规则.md)、[F10/S5/T02](../../../F10-实摆与租金基线/stories/S5-统一租金计算/T02-租金计算组件.md) | DRAFT |
| [T03](T03-月结工作台与账单页面.md) | 开发 | 月结工作台与账单页面 | 4 | [F16/S1/T02](./T02-账单试算与确认服务.md)、[F4/S4](../../../F4-界面框架与设计系统/stories/S4-单据填写与详情体验/README.md) | DRAFT |
| [T04](T04-月结新旧对比.md) | 测试执行 | 月结新旧对比 | 3 | [F16/S1/T02](./T02-账单试算与确认服务.md)、[F21/S1](../../../F21-数据迁移与一次性切换/stories/S1-源库画像与映射规则/README.md) | DRAFT |

## 完成标准
验收示例与异常场景在集成环境通过，权限与数据范围已验证，涉及界面时五类页面状态齐全。Task 全部完成不等于 Story 通过验收。
