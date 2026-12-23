# F22：质量、安全与运行保障（Feature / EPIC）

产品 Feature：PF-OPERATIONS；层次：系统；计划波次：W2；负责人：待确认；状态：DRAFT

## 目标
系统上线后稳定、可观测、可恢复，发布可控。

## 范围
测试体系、可观测、安全、部署与备份、性能。

不包含：多机房容灾；K8s（保留 Helm 骨架）。

## 全局规则
- 性能与恢复目标须由客户确认，未确认前以假设标注
- 生产密钥不入库

共享设计：[架构](../../design/architecture.md) · [模块关系](../../design/module-map.md) · [界面设计](../../design/ui-design.md)

## Story
| ID | 场景 | Task | 估算（点） | 前置 | 状态 |
|---|---|---|---|---|---|
| [S1](stories/S1-分层测试与质量门禁/README.md) | 分层测试与质量门禁 | 2 | 6 | [F1/S3](../../sprint-2-202612/features/F1-可靠的模块化单体底座/stories/S3-三月原型处置与持续集成/README.md) | DRAFT |
| [S2](stories/S2-可观测与告警/README.md) | 可观测与告警 | 2 | 5 | [F1/S1](../../sprint-2-202612/features/F1-可靠的模块化单体底座/stories/S1-底座收敛为模块化单体并修复隔离/README.md) | DRAFT |
| [S3](stories/S3-安全加固/README.md) | 安全加固 | 3 | 8 | [F3/S4](../F3-登录-组织与权限/stories/S4-数据范围与敏感字段/README.md) | DRAFT |
| [S4](stories/S4-部署-备份与恢复/README.md) | 部署、备份与恢复 | 3 | 10 | [F22/S2](stories/S2-可观测与告警/README.md) | DRAFT |
| [S5](stories/S5-性能与容量/README.md) | 性能与容量 | 2 | 8 | [F19/S2](../F19-跨模块业务闭环/stories/S2-报花到实摆的主链/README.md)、[F16/S1](../F16-应收-开票与回款/stories/S1-月度租摆对账/README.md) | DRAFT |

合计 5 个 Story、12 个 Task、37 点。估算为规划假设，未经团队校准。

## 联合验收
有一次真实恢复演练与一次压测报告，严重安全问题清零。

## 完成标准
- 上述 Story 全部通过各自验收，联合验收有真实执行记录。
- 遗留缺陷有处理结论，未完成范围保留原编号。
