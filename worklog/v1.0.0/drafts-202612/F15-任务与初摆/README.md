# F15：任务与初摆（Feature / EPIC）

产品 Feature：PF-TASK；层次：模块；计划波次：W5；负责人：待确认；状态：DRAFT

## 目标
临时活动、销售布置、项目初摆等工作以任务组织，进度、人员、物料、收支清楚。

## 范围
任务下发与执行、费用与决算、绿植方案、初摆。

不包含：通用项目管理。

## 全局规则
- 旧 task 与 tasknew 两套实现合并，只保留新线能力
- 任务通过公开接口创建报花单与备货需求

共享设计：[架构](../../design/architecture.md) · [模块关系](../../design/module-map.md) · [界面设计](../../design/ui-design.md)

## Story
| ID | 场景 | Task | 估算（点） | 前置 | 状态 |
|---|---|---|---|---|---|
| [S1](stories/S1-任务下发与执行/README.md) | 任务下发与执行 | 3 | 11 | [F9/S4](../F9-客户-合同与项目点/stories/S4-项目点与项目团队/README.md)、[F5/S3](../F5-公共业务能力/stories/S3-消息与待办中心/README.md) | DRAFT |
| [S2](stories/S2-任务费用与决算/README.md) | 任务费用与决算 | 3 | 7 | [F15/S1](stories/S1-任务下发与执行/README.md) | DRAFT |
| [S3](stories/S3-绿植方案与生成业务单/README.md) | 绿植方案与生成业务单 | 2 | 5 | [F15/S1](stories/S1-任务下发与执行/README.md)、[F11/S1](../F11-报花单据/stories/S1-统一单据模型与状态机/README.md) | DRAFT |
| [S4](stories/S4-初摆/README.md) | 初摆 | 3 | 12 | [F15/S3](stories/S3-绿植方案与生成业务单/README.md)、[F12/S1](../F12-备货-采购与配送/stories/S1-需求池与分派/README.md)、[F6/S2](../F6-统一审批中心/stories/S2-处理待办-驳回与重新提交/README.md) | DRAFT |

合计 4 个 Story、11 个 Task、35 点。估算为规划假设，未经团队校准。

## 联合验收
一个初摆任务从预算到转入实摆全程可追踪，决算能对上每笔收支。

## 完成标准
- 上述 Story 全部通过各自验收，联合验收有真实执行记录。
- 遗留缺陷有处理结论，未完成范围保留原编号。
