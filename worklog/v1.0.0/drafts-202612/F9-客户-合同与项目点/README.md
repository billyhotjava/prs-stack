# F9：客户、合同与项目点（Feature / EPIC）

产品 Feature：PF-PROJECT；层次：模块；计划波次：W3；负责人：待确认；状态：DRAFT

## 目标
从客户到合同、项目点、楼层摆位和项目团队形成一条清晰主线，为实摆与应收提供准确依据。

## 范围
客户与客户用户、合同与合同部门、租金变动、项目点与团队、楼号楼层摆位、结算与打印配置。

不包含：销售线索与商机管理。

## 全局规则
- 项目团队是数据范围的来源
- 合同状态：草稿、履行中、已结束
- 项目状态：正常、停用

共享设计：[架构](../../design/architecture.md) · [模块关系](../../design/module-map.md) · [界面设计](../../design/ui-design.md)

## Story
| ID | 场景 | Task | 估算（点） | 前置 | 状态 |
|---|---|---|---|---|---|
| [S1](stories/S1-客户与客户账号/README.md) | 客户与客户账号 | 2 | 5 | [F3/S2](../F3-登录-组织与权限/stories/S2-组织-用户与岗位管理/README.md) | DRAFT |
| [S2](stories/S2-合同-合同部门与到期提醒/README.md) | 合同、合同部门与到期提醒 | 2 | 6 | [F9/S1](stories/S1-客户与客户账号/README.md) | DRAFT |
| [S3](stories/S3-合同租金变动/README.md) | 合同租金变动 | 3 | 7 | [F9/S2](stories/S2-合同-合同部门与到期提醒/README.md)、[F6/S2](../F6-统一审批中心/stories/S2-处理待办-驳回与重新提交/README.md) | DRAFT |
| [S4](stories/S4-项目点与项目团队/README.md) | 项目点与项目团队 | 2 | 6 | [F9/S2](stories/S2-合同-合同部门与到期提醒/README.md) | DRAFT |
| [S5](stories/S5-楼号-楼层与摆位/README.md) | 楼号、楼层与摆位 | 2 | 6 | [F9/S4](stories/S4-项目点与项目团队/README.md) | DRAFT |

合计 5 个 Story、11 个 Task、30 点。估算为规划假设，未经团队校准。

## 联合验收
任一摆位能追溯到项目、合同、客户；到期合同按期提醒。

## 完成标准
- 上述 Story 全部通过各自验收，联合验收有真实执行记录。
- 遗留缺陷有处理结论，未完成范围保留原编号。
