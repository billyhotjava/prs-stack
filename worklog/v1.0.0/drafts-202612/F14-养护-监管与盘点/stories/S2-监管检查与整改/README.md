# F14/S2：监管检查与整改

归属：[F14 养护、监管与盘点](../../README.md)；前置：[F14/S1](../S1-养护与工作记录/README.md)；负责人：待确认；状态：DRAFT

## 场景
监管人员现场检查，养护员整改并反馈。

- **主流程**：选择项目与养护人、逐项记录问题与定位照片、形成建议或强制换花、整改、复核。
- **异常与边界**：定位失败可提交但标记；整改被退回时重新计时。

## 规则
- 整改类型：暂无、建议换花、强制换花、投诉
- 12 月新增经纬度与地址文本
- 坐标供应商密钥由配置提供

## 验收示例
Given 强制换花整改项  
When 监管提交  
Then 自动生成换花草稿且只生成一张。

## 覆盖的旧功能
- 接口 21 个：`AppSuperviseInfoController`（16）、`SuperviseInfoController`（5）。逐条见 [endpoints.csv](../../../../design/endpoints.csv)，按“去向 = F14/S2”筛选。
- 旧表：`t_supervise_info`、`t_supervise_item`、`t_supervise_problem_item`。
- 旧接口仅用于核对覆盖，新接口按下方契约设计，不逐个复刻。

## 界面
检查项分步填写；问题照片标注；整改前后对比图。

## 契约
/api/v1/inspections；POST /inspections/{id}/submit；/rectifications/{id}/complete、/verify。

## Task
| ID | 类型 | 产出 | 估算（点） | 前置 | 状态 |
|---|---|---|---|---|---|
| [T01](T01-检查与整改服务.md) | 开发 | 检查与整改服务 | 4 | [F5/S2](../../../F5-公共业务能力/stories/S2-附件上传与访问/README.md) | DRAFT |
| [T02](T02-监管与整改页面.md) | 开发 | 监管与整改页面 | 4 | [F14/S2/T01](./T01-检查与整改服务.md)、[F4/S5](../../../F4-界面框架与设计系统/stories/S5-移动端外壳与现场组件/README.md) | DRAFT |

## 完成标准
验收示例与异常场景在集成环境通过，权限与数据范围已验证，涉及界面时五类页面状态齐全。Task 全部完成不等于 Story 通过验收。
