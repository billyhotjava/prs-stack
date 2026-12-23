# PRS 工作记录

2026-12-23 起，PRS 的规划、设计与执行记录放在本目录，按产品负责人指定维护。

- 从 [v1.0.0/sprint-queue.md](v1.0.0/sprint-queue.md) 开始：总览、执行波次、全部 Feature。
- [架构](v1.0.0/design/architecture.md) · [模块关系与契约](v1.0.0/design/module-map.md) · [界面设计](v1.0.0/design/ui-design.md) · [迁移清单](v1.0.0/design/migration-inventory.md)

## 组织方式
层级为 Sprint → Feature → Story → Task，引用写作 `F11/S3/T01`。

- `sprint-N-YYYYMM/`：当月选定的工作，每个自然月一个。
- `backlog/`：已细化、尚未排入 Sprint 的 Feature。选入时只在 Sprint 中引用，不移动目录、不改编号。
- 状态以 Task 文件为准；状态变化时同步更新 Story、Feature 与队列中的状态。
- 状态取值：`DRAFT`、`READY`、`IN_PROGRESS`、`DONE`、`BLOCKED`。

2026-12-23 之前的记录在 [dts-rdc 归档](https://github.com/billyhotjava/dts-rdc/tree/main/dts-worklog/spaces/prs/archive/prs-stack-worklog)，只读。
