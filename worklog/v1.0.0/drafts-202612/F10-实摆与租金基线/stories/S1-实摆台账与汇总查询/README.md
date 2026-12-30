# F10/S1：实摆台账与汇总查询

归属：[F10 实摆与租金基线](../../README.md)；前置：[F9/S5](../../../F9-客户-合同与项目点/stories/S5-楼号-楼层与摆位/README.md)、[F8/S3](../../../F8-物品与价格/stories/S3-组合设计与备品/README.md)；负责人：待确认；状态：DRAFT

## 场景
项目经理、养护、客服查看项目当前摆放。

- **主流程**：按项目、物品、楼号、楼层、摆位五种维度汇总并下钻到明细与历史。
- **异常与边界**：无租金权限时租金列不返回。

## 规则
- 计数按父项
- 状态 1 摆放中、2 换花中、3 加花中、4 减花中、5 调花中、6 坏账中、7 已结束、8 已减花、22 监管锁

## 验收示例
Given 某摆位换花中  
When 查看台账  
Then 显示状态及对应单据链接。

## 覆盖的旧功能
- 接口 55 个：`AppProjectGreenController`（6）、`AppProjectSummaryController`（3）、`CustomGreenExportController`（1）、`ProjectExtraGreenController`（4）、`ProjectGreenController`（16）、`ProjectRealGoodController`（10）、`ProjectRealRentController`（10）、`ProjectSummaryController`（5）。逐条见 [endpoints.csv](../../../../design/endpoints.csv)，按“去向 = F10/S1”筛选。
- 旧表：`p_project_extra_green`、`p_project_green`、`p_project_green_item`、`p_project_green_sett`。
- 旧接口仅用于核对覆盖，新接口按下方契约设计，不逐个复刻。

## 界面
左侧位置树、右侧图片卡片或表格；维度一键切换；在途状态醒目。

## 契约
GET /api/v1/placements、/placements/summary?groupBy=。

## Task
| ID | 类型 | 产出 | 估算（点） | 前置 | 状态 |
|---|---|---|---|---|---|
| [T01](T01-实摆台账与变动流水模型.md) | 设计 | 实摆台账与变动流水模型 | 3 | [F2/S2](../../../../sprint-2-202612/features/F2-迁移清单与业务口径确认/stories/S2-财务口径与历史问题签字/README.md) | DRAFT |
| [T02](T02-台账与汇总查询.md) | 开发 | 台账与汇总查询 | 3 | [F10/S1/T01](./T01-实摆台账与变动流水模型.md) | DRAFT |
| [T03](T03-实摆总览页面.md) | 开发 | 实摆总览页面 | 3 | [F10/S1/T02](./T02-台账与汇总查询.md)、[F4/S3](../../../F4-界面框架与设计系统/stories/S3-高效的列表-查询与表格/README.md) | DRAFT |

## 完成标准
验收示例与异常场景在集成环境通过，权限与数据范围已验证，涉及界面时五类页面状态齐全。Task 全部完成不等于 Story 通过验收。
