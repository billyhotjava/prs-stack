# PRS 工作记录

2026-12-23 起，PRS 的规划、设计与执行记录放在本目录，按产品负责人指定维护。

- 从 [v1.0.0/sprint-queue.md](v1.0.0/sprint-queue.md) 开始：总览、执行波次、全部 9 个 Feature。
- [架构](v1.0.0/design/architecture.md) · [模块关系与契约](v1.0.0/design/module-map.md) · [界面设计](v1.0.0/design/ui-design.md) · [迁移清单](v1.0.0/design/migration-inventory.md)

## 组织方式
层级为 Sprint → Feature → Story → Task，引用写作 `F1/S3/T01`。Feature 在每个 Sprint 内从 F1 编号，跨 Sprint 用稳定标识（如 `PF-ASSISTANT`）对应。

- `sprint-N-YYYYMM/`：当月选定的工作，每个自然月一个。
- `backlog/`：9 个 Feature 的目标、范围和规则，每个一页。排入 Sprint 时再拆 Story 和 Task。
- `drafts-202612/`：2026-12 按旧模块拆分的草案，仅供查阅业务规则，不再作为任务来源。
- 状态以 Task 文件为准；状态变化时同步更新 Story、Feature 与队列中的状态。
- 状态取值：`DRAFT`、`READY`、`IN_PROGRESS`、`DONE`、`BLOCKED`。

2026-12-23 之前的记录在 [dts-rdc 归档](https://github.com/billyhotjava/dts-rdc/tree/main/dts-worklog/spaces/prs/archive/prs-stack-worklog)，只读。
