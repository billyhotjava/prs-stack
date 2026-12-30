# F10/S4：每日留存与历史还原

归属：[F10 实摆与租金基线](../../README.md)；前置：[F10/S1](../S1-实摆台账与汇总查询/README.md)；负责人：待确认；状态：DRAFT

## 场景
财务或项目经理查询过去某天的实摆与租金。

- **主流程**：由变动流水还原任意日期；每日生成汇总快照用于核对与报表。
- **异常与边界**：快照与流水不一致时告警并列出差异，不自动改数。

## 规则
- 旧系统每日 03:00 备份全量数据，新系统以流水还原为准
- 按天归属

## 验收示例
Given 1 月 5 日减花  
When 查询 1 月 4 日  
Then 仍包含该绿植。

## 覆盖的旧功能
- 接口 13 个：`DayBackGreenController`（4）、`ProjectGreenBackController`（4）、`ProjectPutPlaceController`（5）。逐条见 [endpoints.csv](../../../../design/endpoints.csv)，按“去向 = F10/S4”筛选。
- 旧表：`a_back_green`、`back_project_green`、`back_project_put_place`、`back_project_put_place_item`、`back_settle_month`。
- 旧接口仅用于核对覆盖，新接口按下方契约设计，不逐个复刻。

## 界面
台账顶部日期选择，历史状态有明显标识且只读。

## 契约
GET /api/v1/placements?asOf=。

## Task
| ID | 类型 | 产出 | 估算（点） | 前置 | 状态 |
|---|---|---|---|---|---|
| [T01](T01-按日期还原与每日汇总.md) | 开发 | 按日期还原与每日汇总 | 3 | [F10/S1/T01](../S1-实摆台账与汇总查询/T01-实摆台账与变动流水模型.md) | DRAFT |
| [T02](T02-历史查看与差异页面.md) | 开发 | 历史查看与差异页面 | 2 | [F10/S4/T01](./T01-按日期还原与每日汇总.md) | DRAFT |

## 完成标准
验收示例与异常场景在集成环境通过，权限与数据范围已验证，涉及界面时五类页面状态齐全。Task 全部完成不等于 Story 通过验收。
