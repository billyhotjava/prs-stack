# F20：工作台与多端体验（Feature / EPIC）

产品 Feature：PF-WORKSPACE；层次：界面；计划波次：W5；负责人：待确认；状态：DRAFT

## 目标
每个岗位打开系统就知道先做什么，现场人员在手机上能顺畅完成工作，客户能自助查看与反馈。

## 范围
PC 岗位工作台、移动首页、客户自助、企业微信与弱网、平板。

不包含：原生 App；经营大屏。

## 全局规则
- 工作台只展示可行动的信息
- 数字与点进去的列表必须一致

共享设计：[架构](../../design/architecture.md) · [模块关系](../../design/module-map.md) · [界面设计](../../design/ui-design.md)

## Story
| ID | 场景 | Task | 估算（点） | 前置 | 状态 |
|---|---|---|---|---|---|
| [S1](stories/S1-PC-岗位工作台/README.md) | PC 岗位工作台 | 3 | 9 | [F5/S3](../F5-公共业务能力/stories/S3-消息与待办中心/README.md)、[F4/S1](../F4-界面框架与设计系统/stories/S1-前端工程与应用外壳/README.md) | DRAFT |
| [S2](stories/S2-移动首页与现场作业/README.md) | 移动首页与现场作业 | 2 | 6 | [F4/S5](../F4-界面框架与设计系统/stories/S5-移动端外壳与现场组件/README.md)、[F5/S3](../F5-公共业务能力/stories/S3-消息与待办中心/README.md) | DRAFT |
| [S3](stories/S3-客户自助服务/README.md) | 客户自助服务 | 3 | 8 | [F9/S1](../F9-客户-合同与项目点/stories/S1-客户与客户账号/README.md)、[F11/S2](../F11-报花单据/stories/S2-换花/README.md) | DRAFT |
| [S4](stories/S4-企业微信-弱网与平板适配/README.md) | 企业微信、弱网与平板适配 | 3 | 7 | [F4/S5](../F4-界面框架与设计系统/stories/S5-移动端外壳与现场组件/README.md) | DRAFT |

合计 4 个 Story、11 个 Task、30 点。估算为规划假设，未经团队校准。

## 联合验收
各岗位从首页一次点击进入最高频任务。

## 完成标准
- 上述 Story 全部通过各自验收，联合验收有真实执行记录。
- 遗留缺陷有处理结论，未完成范围保留原编号。
