# F14/S1：养护与工作记录

归属：[F14 养护、监管与盘点](../../README.md)；前置：[F9/S5](../../../F9-客户-合同与项目点/stories/S5-楼号-楼层与摆位/README.md)；负责人：待确认；状态：DRAFT

## 场景
养护员每日记录浇水、修剪、清洁与问题。

- **主流程**：扫码或选楼层批量登记，上传照片；异常转为问题记录并跟踪。
- **异常与边界**：离开现场补录需注明原因。

## 规则
- 覆盖率为已养护楼层除以有摆位楼层
- 记录类型：养护、日报

## 验收示例
Given 项目 10 层已记录 8 层  
When 查看覆盖率  
Then 显示 80% 并列出未完成楼层。

## 覆盖的旧功能
- 接口 15 个：`AppCuringRecordController`（4）、`CuringRecordController`（9）、`ProblemRecordController`（2）。逐条见 [endpoints.csv](../../../../design/endpoints.csv)，按“去向 = F14/S1”筛选。
- 旧表：`p_curing_green`、`p_problem_record`、`t_curing_record`、`t_curing_record_item`。
- 旧接口仅用于核对覆盖，新接口按下方契约设计，不逐个复刻。

## 界面
楼层方块图点选；连续拍照；一屏完成常规记录。

## 契约
/api/v1/care-records、/problem-records；GET /care-records/coverage。

## Task
| ID | 类型 | 产出 | 估算（点） | 前置 | 状态 |
|---|---|---|---|---|---|
| [T01](T01-养护与问题服务.md) | 开发 | 养护与问题服务 | 3 | 无 | DRAFT |
| [T02](T02-养护页面.md) | 开发 | 养护页面 | 3 | [F14/S1/T01](./T01-养护与问题服务.md)、[F4/S5](../../../F4-界面框架与设计系统/stories/S5-移动端外壳与现场组件/README.md) | DRAFT |

## 完成标准
验收示例与异常场景在集成环境通过，权限与数据范围已验证，涉及界面时五类页面状态齐全。Task 全部完成不等于 Story 通过验收。
