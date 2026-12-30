# F4：界面框架与设计系统（Feature / EPIC）

产品 Feature：PF-UI；层次：界面；计划波次：W1；负责人：待确认；状态：DRAFT

## 目标
用户在所有模块看到一致的导航、表格、单据和反馈，常用操作更少点击；开发者用同一套模板交付页面。

## 范围
PC 与 H5 前端工程、导航、主题、页面模板、业务组件、可用性与兼容标准。

不包含：逐页照搬旧界面；原生 App。

## 全局规则
- 接口类型由 OpenAPI 生成
- 页面必须覆盖加载、空、错误、无权限、成功五类状态
- 详见 design/ui-design.md

共享设计：[架构](../../design/architecture.md) · [模块关系](../../design/module-map.md) · [界面设计](../../design/ui-design.md)

## Story
| ID | 场景 | Task | 估算（点） | 前置 | 状态 |
|---|---|---|---|---|---|
| [S1](stories/S1-前端工程与应用外壳/README.md) | 前端工程与应用外壳 | 3 | 8 | [F1/S1](../../sprint-2-202612/features/F1-可靠的模块化单体底座/stories/S1-底座收敛为模块化单体并修复隔离/README.md) | DRAFT |
| [S2](stories/S2-视觉规范与页面模板/README.md) | 视觉规范与页面模板 | 3 | 10 | [F4/S1](stories/S1-前端工程与应用外壳/README.md) | DRAFT |
| [S3](stories/S3-高效的列表-查询与表格/README.md) | 高效的列表、查询与表格 | 3 | 7 | [F4/S2](stories/S2-视觉规范与页面模板/README.md) | DRAFT |
| [S4](stories/S4-单据填写与详情体验/README.md) | 单据填写与详情体验 | 3 | 7 | [F4/S2](stories/S2-视觉规范与页面模板/README.md) | DRAFT |
| [S5](stories/S5-移动端外壳与现场组件/README.md) | 移动端外壳与现场组件 | 3 | 8 | [F4/S1](stories/S1-前端工程与应用外壳/README.md) | DRAFT |
| [S6](stories/S6-可用性-兼容与无障碍验收/README.md) | 可用性、兼容与无障碍验收 | 3 | 6 | [F4/S3](stories/S3-高效的列表-查询与表格/README.md)、[F4/S4](stories/S4-单据填写与详情体验/README.md)、[F4/S5](stories/S5-移动端外壳与现场组件/README.md) | DRAFT |

合计 6 个 Story、18 个 Task、46 点。估算为规划假设，未经团队校准。

## 联合验收
用模板交付的列表与单据页通过统一检查表；真实用户能独立完成给定任务。

## 完成标准
- 上述 Story 全部通过各自验收，联合验收有真实执行记录。
- 遗留缺陷有处理结论，未完成范围保留原编号。
