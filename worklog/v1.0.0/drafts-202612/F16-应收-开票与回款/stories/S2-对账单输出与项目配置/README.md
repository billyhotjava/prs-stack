# F16/S2：对账单输出与项目配置

归属：[F16 应收、开票与回款](../../README.md)；前置：[F16/S1](../S1-月度租摆对账/README.md)、[F5/S4](../../../F5-公共业务能力/stories/S4-单据打印/README.md)；负责人：待确认；状态：DRAFT

## 场景
财务或客服把账单发给客户核对盖章。

- **主流程**：按项目配置选择模板、显示楼号楼层、别名；批量生成 PDF 与 Excel；登记客户确认。
- **异常与边界**：模板缺失时使用默认模板并提示。

## 规则
- 旧配置中楼号打印 0 为打印、1 为不打印，迁移时转为明确枚举

## 验收示例
Given 项目设置不显示楼层  
When 打印  
Then 对账单不含楼层列。

## 覆盖的旧功能
- 接口 10 个：`AccountingExportController`（1）、`MonthAccountController`（2）、`ProjectCostConfigController`（2）、`ProjectGoodAliasController`（2）、`ProjectSettlementConfigController`（3）。逐条见 [endpoints.csv](../../../../design/endpoints.csv)，按“去向 = F16/S2”筛选。
- 旧表：`p_project_cost_config`、`p_project_good_alias`、`p_project_settlement_config`。
- 旧接口仅用于核对覆盖，新接口按下方契约设计，不逐个复刻。

## 界面
配置所见即所得预览；批量下载；客户确认状态。

## 契约
/api/v1/projects/{id}/billing-settings；POST /rent-bills/export。

## Task
| ID | 类型 | 产出 | 估算（点） | 前置 | 状态 |
|---|---|---|---|---|---|
| [T01](T01-对账配置与导出.md) | 开发 | 对账配置与导出 | 3 | [F16/S1/T02](../S1-月度租摆对账/T02-账单试算与确认服务.md) | DRAFT |
| [T02](T02-配置与预览页面.md) | 开发 | 配置与预览页面 | 2 | [F16/S2/T01](./T01-对账配置与导出.md) | DRAFT |

## 完成标准
验收示例与异常场景在集成环境通过，权限与数据范围已验证，涉及界面时五类页面状态齐全。Task 全部完成不等于 Story 通过验收。
