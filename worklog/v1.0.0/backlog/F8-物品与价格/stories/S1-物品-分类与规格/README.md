# F8/S1：物品、分类与规格

归属：[F8 物品与价格](../../README.md)；前置：[F1/S1](../../../../sprint-2-202612/features/F1-可靠的模块化单体底座/stories/S1-底座收敛为模块化单体并修复隔离/README.md)；负责人：待确认；状态：DRAFT

## 场景
基础资料员维护绿植、盆器、组合、备品。

- **主流程**：按分类建物品，选择属性生成规格；支持图片与批量导入。
- **异常与边界**：被单据或库存引用的物品只能停用，不能删除。

## 规则
- 物品类型旧值 1、2、3 等保持映射
- 物品名加规格在租户内唯一
- 迁移前列出疑似重复规格，如小绿萝的“规格:0.3m”与“描述:无#规格:0.3m”；是否合并由业务确认，不自动合并

## 验收示例
Given 规格已有库存  
When 删除  
Then 拒绝并列出引用位置。

Given 小绿萝有 0.3m 普通、水培、长藤三种规格  
When 在单据中搜索“小绿萝”  
Then 三种规格并排显示，差异属性突出，选中后单据显示完整规格。

## 覆盖的旧功能
- 接口 23 个：`AppGoodController`（2）、`GoodsAttributeController`（6）、`GoodsClassifyController`（6）、`GoodsController`（9）。逐条见 [endpoints.csv](../../../../design/endpoints.csv)，按“去向 = F8/S1”筛选。
- 旧表：`b_goods`、`b_goods_attribute`、`b_goods_attribute_item`、`b_goods_classify`、`b_goods_relation_attribute`。
- 旧接口仅用于核对覆盖，新接口按下方契约设计，不逐个复刻。

## 界面
左分类树右卡片或表格；规格以矩阵方式编辑；图片优先展示。

物品选择器供各单据共用：同名物品归为一组，并排显示图片、差异属性、价格与可用库存；选中后自动收起，按 Esc 只关闭选择器，不影响单据内容。

## 契约
/api/v1/goods、/goods-categories、/goods-attributes。

## Task
| ID | 类型 | 产出 | 估算（点） | 前置 | 状态 |
|---|---|---|---|---|---|
| [T01](T01-物品与规格模型.md) | 设计 | 物品与规格模型 | 2 | [F2/S1](../../../../sprint-2-202612/features/F2-迁移清单与业务口径确认/stories/S1-补齐接口-表-页面清单与增量/README.md) | DRAFT |
| [T02](T02-物品服务与导入.md) | 开发 | 物品服务与导入 | 3 | [F8/S1/T01](./T01-物品与规格模型.md)、[F5/S5](../../../F5-公共业务能力/stories/S5-Excel-导入导出/README.md) | DRAFT |
| [T03](T03-物品管理页面.md) | 开发 | 物品管理页面 | 3 | [F8/S1/T02](./T02-物品服务与导入.md) | DRAFT |

## 完成标准
验收示例与异常场景在集成环境通过，权限与数据范围已验证，涉及界面时五类页面状态齐全。Task 全部完成不等于 Story 通过验收。
