# F14：养护、监管与盘点（Feature / EPIC）

产品 Feature：PF-CARE；层次：模块；计划波次：W5；负责人：待确认；状态：DRAFT

## 目标
养护有记录、监管有闭环、盘点有结果，责任人清楚。

## 范围
养护与工作日报、监管检查与整改、监管周期与责任、现场与库房盘点。

不包含：自动病虫害图像诊断。

## 全局规则
- 监管产生的换花通过报花公开接口创建
- 提交后的检查事实不可覆盖，只能追加更正

共享设计：[架构](../../design/architecture.md) · [模块关系](../../design/module-map.md) · [界面设计](../../design/ui-design.md)

## Story
| ID | 场景 | Task | 估算（点） | 前置 | 状态 |
|---|---|---|---|---|---|
| [S1](stories/S1-养护与工作记录/README.md) | 养护与工作记录 | 2 | 6 | [F9/S5](../F9-客户-合同与项目点/stories/S5-楼号-楼层与摆位/README.md) | DRAFT |
| [S2](stories/S2-监管检查与整改/README.md) | 监管检查与整改 | 2 | 8 | [F14/S1](stories/S1-养护与工作记录/README.md) | DRAFT |
| [S3](stories/S3-监管周期与责任归属/README.md) | 监管周期与责任归属 | 3 | 7 | [F14/S2](stories/S2-监管检查与整改/README.md) | DRAFT |
| [S4](stories/S4-现场与库房盘点/README.md) | 现场与库房盘点 | 3 | 9 | [F13/S1](../F13-仓储管理/stories/S1-仓库与库存台账/README.md)、[F10/S1](../F10-实摆与租金基线/stories/S1-实摆台账与汇总查询/README.md) | DRAFT |

合计 4 个 Story、10 个 Task、30 点。估算为规划假设，未经团队校准。

## 联合验收
每个项目每月监管是否完成、问题是否整改、责任人是谁均可查询。

## 完成标准
- 上述 Story 全部通过各自验收，联合验收有真实执行记录。
- 遗留缺陷有处理结论，未完成范围保留原编号。
