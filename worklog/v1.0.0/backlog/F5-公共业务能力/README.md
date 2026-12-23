# F5：公共业务能力（Feature / EPIC）

产品 Feature：PF-COMMON；层次：系统；计划波次：W1；负责人：待确认；状态：DRAFT

## 目标
单号、字典、附件、消息、打印、Excel、审计只做一次，各模块按同一方式使用。

## 范围
单号、字典参数、附件、消息待办、单据打印、导入导出、操作审计。

不包含：通用低代码、规则平台。

## 全局规则
- 公共能力不包含业务判断，不依赖任何业务模块

共享设计：[架构](../../design/architecture.md) · [模块关系](../../design/module-map.md) · [界面设计](../../design/ui-design.md)

## Story
| ID | 场景 | Task | 估算（点） | 前置 | 状态 |
|---|---|---|---|---|---|
| [S1](stories/S1-单号-字典与系统参数/README.md) | 单号、字典与系统参数 | 2 | 5 | [F1/S1](../../sprint-2-202612/features/F1-可靠的模块化单体底座/stories/S1-底座收敛为模块化单体并修复隔离/README.md) | DRAFT |
| [S2](stories/S2-附件上传与访问/README.md) | 附件上传与访问 | 3 | 6 | [F1/S1](../../sprint-2-202612/features/F1-可靠的模块化单体底座/stories/S1-底座收敛为模块化单体并修复隔离/README.md) | DRAFT |
| [S3](stories/S3-消息与待办中心/README.md) | 消息与待办中心 | 3 | 7 | [F1/S1](../../sprint-2-202612/features/F1-可靠的模块化单体底座/stories/S1-底座收敛为模块化单体并修复隔离/README.md) | DRAFT |
| [S4](stories/S4-单据打印/README.md) | 单据打印 | 3 | 10 | [F5/S2](stories/S2-附件上传与访问/README.md) | DRAFT |
| [S5](stories/S5-Excel-导入导出/README.md) | Excel 导入导出 | 2 | 5 | [F5/S2](stories/S2-附件上传与访问/README.md) | DRAFT |
| [S6](stories/S6-操作审计/README.md) | 操作审计 | 2 | 4 | [F3/S1](../F3-登录-组织与权限/stories/S1-统一登录与会话/README.md) | DRAFT |

合计 6 个 Story、15 个 Task、37 点。估算为规划假设，未经团队校准。

## 联合验收
报花、仓储、财务三类单据用同一套能力完成编号、附件、消息、打印与审计。

## 完成标准
- 上述 Story 全部通过各自验收，联合验收有真实执行记录。
- 遗留缺陷有处理结论，未完成范围保留原编号。
