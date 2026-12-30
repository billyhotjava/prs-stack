# F10/S3：摆位调整

归属：[F10 实摆与租金基线](../../README.md)；前置：[F10/S1](../S1-实摆台账与汇总查询/README.md)；负责人：待确认；状态：DRAFT

## 场景
养护员在项目内移动绿植、对调植物或盆架。

- **主流程**：发起调整、选择来源与目标、养护确认后生效。
- **异常与边界**：被其他单据锁定的绿植不可选，并显示占用单据。

## 规则
- 类型：摆位调整、植物对调、盆架对调
- 不改变租金总额
- 沿用新版调整口径，旧口径不迁

## 验收示例
Given 两处绿植对调  
When 确认  
Then 位置互换、数量与总租金不变。

## 覆盖的旧功能
- 接口 11 个：`AppPositionAdjustmentController`（5）、`PositionAdjustmentController`（6）。逐条见 [endpoints.csv](../../../../design/endpoints.csv)，按“去向 = F10/S3”筛选。
- 旧表：`p_position_adjustment`、`p_position_adjustment_item`。
- 旧接口仅用于核对覆盖，新接口按下方契约设计，不逐个复刻。

## 界面
并排显示调整前后；手机端两步选择。

## 契约
/api/v1/position-adjustments；POST /{id}/confirm、/cancel。

## Task
| ID | 类型 | 产出 | 估算（点） | 前置 | 状态 |
|---|---|---|---|---|---|
| [T01](T01-调整服务.md) | 开发 | 调整服务 | 3 | [F10/S1/T01](../S1-实摆台账与汇总查询/T01-实摆台账与变动流水模型.md) | DRAFT |
| [T02](T02-调整页面.md) | 开发 | 调整页面 | 2 | [F10/S3/T01](./T01-调整服务.md)、[F4/S5](../../../F4-界面框架与设计系统/stories/S5-移动端外壳与现场组件/README.md) | DRAFT |

## 完成标准
验收示例与异常场景在集成环境通过，权限与数据范围已验证，涉及界面时五类页面状态齐全。Task 全部完成不等于 Story 通过验收。
