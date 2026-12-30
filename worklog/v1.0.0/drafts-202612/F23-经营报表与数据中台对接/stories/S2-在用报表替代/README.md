# F23/S2：在用报表替代

归属：[F23 经营报表与数据中台对接](../../README.md)；前置：[F23/S1](../S1-数据契约与历史衔接/README.md)；负责人：待确认；状态：DRAFT

## 场景
管理者与财务仍需查看固定报表。

- **主流程**：确认在用报表、归类为业务页、中台报表或停用、逐个替代。
- **异常与边界**：无人认领的报表默认停用并保留查询说明。

## 规则
- 覆盖帆软、积木、统计页与租摆、销售、绿化月报
- 指标口径取 F2/S2 签字结果

## 验收示例
Given 在用报表清单  
When 切换完成  
Then 每张都有替代入口或停用确认。

## 覆盖的旧功能
- 接口 34 个：`GreenMonthlyReportController`（6）、`MonthReportInfoController`（5）、`RegisterCostController`（2）、`RentalMonthlyReportController`（7）、`ReportConfigInfoController`（8）、`SaleMonthlyReportController`（6）。逐条见 [endpoints.csv](../../../../design/endpoints.csv)，按“去向 = F23/S2”筛选。
- 旧表：`r_config_info`、`r_month_register_cost`、`r_month_reprot_info`、`r_month_reprot_item`。
- 旧接口仅用于核对覆盖，新接口按下方契约设计，不逐个复刻。

## 界面
系统内提供报表入口，权限一致，支持带条件跳转。

## 契约
报表嵌入或跳转地址，由后端签发。

## Task
| ID | 类型 | 产出 | 估算（点） | 前置 | 状态 |
|---|---|---|---|---|---|
| [T01](T01-报表使用盘点与去向.md) | 设计 | 报表使用盘点与去向 | 2 | [F2/S1/T04](../../../../sprint-2-202612/features/F2-迁移清单与业务口径确认/stories/S1-补齐接口-表-页面清单与增量/T04-用网关日志核对接口真实使用量.md) | DRAFT |
| [T02](T02-中台报表与入口.md) | 开发 | 中台报表与入口 | 5 | [F23/S2/T01](./T01-报表使用盘点与去向.md)、[F23/S1](../S1-数据契约与历史衔接/README.md) | DRAFT |

## 完成标准
验收示例与异常场景在集成环境通过，权限与数据范围已验证，涉及界面时五类页面状态齐全。Task 全部完成不等于 Story 通过验收。
