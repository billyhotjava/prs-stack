# 底座、登录与公共能力

稳定标识：PF-BASE；计划波次：W0；负责人：待确认；状态：IN_PROGRESS

## 目标
各模块共用一套可靠的底座：登录、权限、单号、附件、消息、打印、审计、部署与恢复。

## 范围
模块化单体与租户隔离、业务口径确认、统一登录、组织与角色、数据范围、公共能力、测试与运行保障。

不包含：低代码平台、多机房容灾、K8s。

## 智能体与页面的分工
- **智能体可以代办**：查询本人权限、提醒待办、解释无权限原因。
- **仍需页面**：登录、组织与角色授权、字典参数、审计查询。

## 全局规则
- 后端默认拒绝，不依赖前端隐藏按钮
- 制单与审核分离，付款由出纳执行
- 公共能力不包含业务判断，不依赖业务模块

## Sprint
- [Sprint 2](../sprint-2-202612/README.md)：F1、F2，进行中
- [Sprint 3](../sprint-3-202701/README.md)：[F2 底座、登录与公共能力（本期：统一登录）](../sprint-3-202701/features/F2-底座-登录与公共能力/README.md)

## 场景参考
下列为已整理过的场景。旧草案只提供业务规则，拆分新 Story 时重新判断是否需要，不逐条照搬。

| 场景 | 来源 |
|---|---|
| 底座收敛为模块化单体并修复隔离 | [Sprint 2 的 F1/S1](../sprint-2-202612/features/F1-可靠的模块化单体底座/stories/S1-底座收敛为模块化单体并修复隔离/README.md) |
| 版本升级与关键框架兼容验证 | [Sprint 2 的 F1/S2](../sprint-2-202612/features/F1-可靠的模块化单体底座/stories/S2-版本升级与关键框架兼容验证/README.md) |
| 三月原型处置与持续集成 | [Sprint 2 的 F1/S3](../sprint-2-202612/features/F1-可靠的模块化单体底座/stories/S3-三月原型处置与持续集成/README.md) |
| 补齐接口、表、页面清单与增量 | [Sprint 2 的 F2/S1](../sprint-2-202612/features/F2-迁移清单与业务口径确认/stories/S1-补齐接口-表-页面清单与增量/README.md) |
| 财务口径与历史问题签字 | [Sprint 2 的 F2/S2](../sprint-2-202612/features/F2-迁移清单与业务口径确认/stories/S2-财务口径与历史问题签字/README.md) |
| 待决业务事项与旧系统冻结 | [Sprint 2 的 F2/S3](../sprint-2-202612/features/F2-迁移清单与业务口径确认/stories/S3-待决业务事项与旧系统冻结/README.md) |
| 统一登录与会话 | [旧 F3/S1](../drafts-202612/F3-登录-组织与权限/stories/S1-统一登录与会话/README.md) |
| 组织、用户与岗位管理 | [旧 F3/S2](../drafts-202612/F3-登录-组织与权限/stories/S2-组织-用户与岗位管理/README.md) |
| 角色与功能权限 | [旧 F3/S3](../drafts-202612/F3-登录-组织与权限/stories/S3-角色与功能权限/README.md) |
| 数据范围与敏感字段 | [旧 F3/S4](../drafts-202612/F3-登录-组织与权限/stories/S4-数据范围与敏感字段/README.md) |
| 单号、字典与系统参数 | [旧 F5/S1](../drafts-202612/F5-公共业务能力/stories/S1-单号-字典与系统参数/README.md) |
| 附件上传与访问 | [旧 F5/S2](../drafts-202612/F5-公共业务能力/stories/S2-附件上传与访问/README.md) |
| 消息与待办中心 | [旧 F5/S3](../drafts-202612/F5-公共业务能力/stories/S3-消息与待办中心/README.md) |
| 单据打印 | [旧 F5/S4](../drafts-202612/F5-公共业务能力/stories/S4-单据打印/README.md) |
| Excel 导入导出 | [旧 F5/S5](../drafts-202612/F5-公共业务能力/stories/S5-Excel-导入导出/README.md) |
| 操作审计 | [旧 F5/S6](../drafts-202612/F5-公共业务能力/stories/S6-操作审计/README.md) |
| 分层测试与质量门禁 | [旧 F22/S1](../drafts-202612/F22-质量-安全与运行保障/stories/S1-分层测试与质量门禁/README.md) |
| 可观测与告警 | [旧 F22/S2](../drafts-202612/F22-质量-安全与运行保障/stories/S2-可观测与告警/README.md) |
| 安全加固 | [旧 F22/S3](../drafts-202612/F22-质量-安全与运行保障/stories/S3-安全加固/README.md) |
| 部署、备份与恢复 | [旧 F22/S4](../drafts-202612/F22-质量-安全与运行保障/stories/S4-部署-备份与恢复/README.md) |
| 性能与容量 | [旧 F22/S5](../drafts-202612/F22-质量-安全与运行保障/stories/S5-性能与容量/README.md) |
