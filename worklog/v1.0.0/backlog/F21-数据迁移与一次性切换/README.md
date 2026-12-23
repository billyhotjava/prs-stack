# F21：数据迁移与一次性切换（Feature / EPIC）

产品 Feature：PF-CUTOVER；层次：系统；计划波次：W7；负责人：待确认；状态：DRAFT

## 目标
在约定窗口内把旧系统数据完整迁入并切换，结果可核对、失败可退回。

## 范围
源库画像、映射、迁移工具、财务并行核对、演练、切换与回退。

不包含：长期双向同步；双写。

## 全局规则
- 核心运营一次切换，不建双向同步
- 迁移工具离线运行、可重复、结果可核对
- 旧租户 20 映射到新租户编号须先确认
- 旧库只读留存

共享设计：[架构](../../design/architecture.md) · [模块关系](../../design/module-map.md) · [界面设计](../../design/ui-design.md)

## Story
| ID | 场景 | Task | 估算（点） | 前置 | 状态 |
|---|---|---|---|---|---|
| [S1](stories/S1-源库画像与映射规则/README.md) | 源库画像与映射规则 | 2 | 8 | [F2/S1/T03](../../sprint-2-202612/features/F2-迁移清单与业务口径确认/stories/S1-补齐接口-表-页面清单与增量/T03-导出生产库完整结构.md) | DRAFT |
| [S2](stories/S2-迁移工具与主数据迁移/README.md) | 迁移工具与主数据迁移 | 3 | 10 | [F21/S1](stories/S1-源库画像与映射规则/README.md)、[F9/S5](../F9-客户-合同与项目点/stories/S5-楼号-楼层与摆位/README.md) | DRAFT |
| [S3](stories/S3-业务单据与库存迁移/README.md) | 业务单据与库存迁移 | 3 | 12 | [F21/S2](stories/S2-迁移工具与主数据迁移/README.md)、[F19/S5](../F19-跨模块业务闭环/stories/S5-驳回-退回与作废补偿/README.md) | DRAFT |
| [S4](stories/S4-财务数据迁移与并行核对/README.md) | 财务数据迁移与并行核对 | 3 | 12 | [F21/S3](stories/S3-业务单据与库存迁移/README.md)、[F19/S6](../F19-跨模块业务闭环/stories/S6-业务到财务主链/README.md) | DRAFT |
| [S5](stories/S5-切换演练-正式切换与回退/README.md) | 切换演练、正式切换与回退 | 3 | 12 | [F21/S4](stories/S4-财务数据迁移与并行核对/README.md)、[F22/S4](../F22-质量-安全与运行保障/stories/S4-部署-备份与恢复/README.md) | DRAFT |

合计 5 个 Story、14 个 Task、54 点。估算为规划假设，未经团队校准。

## 联合验收
至少两次全量演练达标，正式切换在窗口内完成，核对项全部通过。

## 完成标准
- 上述 Story 全部通过各自验收，联合验收有真实执行记录。
- 遗留缺陷有处理结论，未完成范围保留原编号。
