# F11/S1：统一单据模型与状态机

归属：[F11 报花单据](../../README.md)；前置：[F10/S1](../../../F10-实摆与租金基线/stories/S1-实摆台账与汇总查询/README.md)、[F5/S1](../../../F5-公共业务能力/stories/S1-单号-字典与系统参数/README.md)；负责人：待确认；状态：DRAFT

## 场景
所有报花类型共享单头、明细、费用、日志与状态规则。

- **主流程**：用动作驱动状态变化；每个动作声明前置状态、权限、校验与产生的事件。
- **异常与边界**：非法动作返回 409 与当前状态；并发修改由版本号保护。

## 规则
- 旧主表 78 列、明细 62 列混放各类型字段，新模型按公共字段加类型扩展拆分
- 不提供直接改状态的接口

## 验收示例
Given 单据已结束  
When 执行驳回  
Then 返回 409 且数据不变。

## 覆盖的旧功能
- 接口 28 个：`AppFlowerInfoController`（3）、`AppFlowerLogController`（2）、`FlowerBizInfoController`（22）、`FlowerBizLogController`（1）。逐条见 [endpoints.csv](../../../../design/endpoints.csv)，按“去向 = F11/S1”筛选。
- 旧表：`t_flower_biz_info`、`t_flower_biz_item`、`t_flower_biz_item_detailed`、`t_flower_biz_log`、`t_flower_extra_cost`、`t_flower_rent_time_log`。
- 旧接口仅用于核对覆盖，新接口按下方契约设计，不逐个复刻。

## 界面
统一单据页，按类型显示差异字段；按钮来自 actions。

## 契约
/api/v1/flower-orders；POST /{id}/actions/{action}。

## Task
| ID | 类型 | 产出 | 估算（点） | 前置 | 状态 |
|---|---|---|---|---|---|
| [T01](T01-单据模型与动作矩阵.md) | 设计 | 单据模型与动作矩阵 | 5 | [F2/S2](../../../../sprint-2-202612/features/F2-迁移清单与业务口径确认/stories/S2-财务口径与历史问题签字/README.md) | DRAFT |
| [T02](T02-单头-明细-费用-日志表.md) | 迁移 | 单头、明细、费用、日志表 | 2 | [F11/S1/T01](./T01-单据模型与动作矩阵.md)、[F1/S2/T03](../../../../sprint-2-202612/features/F1-可靠的模块化单体底座/stories/S2-版本升级与关键框架兼容验证/T03-确定写模型持久化方式.md) | DRAFT |
| [T03](T03-单据核心与状态机.md) | 开发 | 单据核心与状态机 | 5 | [F11/S1/T02](./T02-单头-明细-费用-日志表.md) | DRAFT |
| [T04](T04-统一单据列表与详情页面.md) | 开发 | 统一单据列表与详情页面 | 3 | [F11/S1/T03](./T03-单据核心与状态机.md)、[F4/S4](../../../F4-界面框架与设计系统/stories/S4-单据填写与详情体验/README.md) | DRAFT |

## 完成标准
验收示例与异常场景在集成环境通过，权限与数据范围已验证，涉及界面时五类页面状态齐全。Task 全部完成不等于 Story 通过验收。
