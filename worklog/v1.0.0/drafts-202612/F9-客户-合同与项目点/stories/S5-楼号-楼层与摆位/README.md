# F9/S5：楼号、楼层与摆位

归属：[F9 客户、合同与项目点](../../README.md)；前置：[F9/S4](../S4-项目点与项目团队/README.md)；负责人：待确认；状态：DRAFT

## 场景
项目经理或养护员维护摆位，现场按位置查找。

- **主流程**：按楼号、楼层、摆位三级维护；批量生成；分配养护人；支持二维码。
- **异常与边界**：被实摆引用的摆位不能删除，只能停用。

## 规则
- 一个摆位同一时间只有一个责任养护人，变更保留区间

## 验收示例
Given 摆位 A 换养护人  
When 查上月责任  
Then 返回原养护人。

## 覆盖的旧功能
- 接口 29 个：`CuringPositionController`（5）、`FloorLayerController`（8）、`FloorNumberController`（7）、`PositionController`（9）。逐条见 [endpoints.csv](../../../../design/endpoints.csv)，按“去向 = F9/S5”筛选。
- 旧表：`p_curing_position`、`p_floor_layer`、`p_floor_number`、`p_position`。
- 旧接口仅用于核对覆盖，新接口按下方契约设计，不逐个复刻。

## 界面
三级树加平面列表；批量新增；手机扫码进入摆位。

## 契约
/api/v1/projects/{id}/locations；POST /positions/{id}/assign。

## Task
| ID | 类型 | 产出 | 估算（点） | 前置 | 状态 |
|---|---|---|---|---|---|
| [T01](T01-位置树与责任区间服务.md) | 开发 | 位置树与责任区间服务 | 3 | [F9/S4/T01](../S4-项目点与项目团队/T01-项目与团队服务.md) | DRAFT |
| [T02](T02-位置维护与二维码页面.md) | 开发 | 位置维护与二维码页面 | 3 | [F9/S5/T01](./T01-位置树与责任区间服务.md)、[F4/S5](../../../F4-界面框架与设计系统/stories/S5-移动端外壳与现场组件/README.md) | DRAFT |

## 完成标准
验收示例与异常场景在集成环境通过，权限与数据范围已验证，涉及界面时五类页面状态齐全。Task 全部完成不等于 Story 通过验收。
