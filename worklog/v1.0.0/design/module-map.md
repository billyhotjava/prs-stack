# 模块关系与契约

`prs-app` 中每个业务模块是 `com.yuzhi.prs.app` 的一个直接子包。模块只能使用对方公开类型，禁止访问对方的表。`ModularityTest` 强制无循环依赖。

## 模块

| 模块包 | 职责 | Feature | 可以依赖 |
|---|---|---|---|
| tenancy | 租户声明 | F1 | — |
| identity | 用户、组织、角色、数据范围 | F3 | — |
| common（单号、字典、附件、消息、打印、导入导出、审计） | 公共能力，可拆为多个小模块 | F5 | identity |
| approval | 审批发起、处理、结果 | F6 | identity、common |
| hr | 员工、请假、薪资 | F7 | approval |
| catalog | 物品、规格、价格、组合 | F8 | common |
| project | 客户、合同、项目、团队、位置 | F9 | catalog、approval |
| placement | 实摆台账、流水、租金计算 | F10 | project、catalog |
| warehouse | 库存、出入库、调拨、报损、退货、回收 | F13 | project、catalog |
| supply | 备货需求、采购、配送、自采 | F12 | warehouse、project、catalog |
| flowerbiz | 报花单据、变更、作废协调 | F11 | placement、warehouse、supply、approval |
| care | 养护、监管、盘点 | F14 | flowerbiz、placement、warehouse |
| task | 任务、初摆、决算 | F15 | flowerbiz、supply、warehouse、placement |
| receivable | 账单、开票、回款 | F16 | placement、flowerbiz、project |
| payable | 预支、报销、付款 | F17 | supply、task、approval |
| ledger | 账期、结算、凭证、流水 | F18 | receivable、payable、flowerbiz、task |
| workspace | 工作台、客户自助 | F20 | 各模块的公开查询 |
| assistant | AI 业务工具、报花草稿与人工确认 | F24 | project；F11 完成后加 flowerbiz |

表中省略对 tenancy、identity、common 的依赖。所有模块都不得依赖 workspace 与 assistant。

```mermaid
flowchart BT
  project --> catalog
  placement --> project
  warehouse --> project
  supply --> warehouse
  flowerbiz --> placement
  flowerbiz --> supply
  care --> flowerbiz
  task --> flowerbiz
  receivable --> flowerbiz
  payable --> supply
  payable --> task
  ledger --> receivable
  ledger --> payable
```

## 两种协作方式

| 方式 | 用于 | 失败时 |
|---|---|---|
| 调用公开服务 | 上层模块要求下层立即完成，如报花占用实摆 | 整个事务回滚 |
| 同事务事件 | 下层通知上层更新状态、数量、金额，如出库完成 | 整个事务回滚 |
| 提交后事件 | 消息、待办推送、统计 | 重试，不影响业务 |

仓储与供应只记录 `sourceType + sourceId`，不知道来源是报花还是任务，因此不会反向依赖。

## 主要事件（F19/S1/T01 细化字段）

| 事件 | 发布方 | 监听方与结果 | 时点 |
|---|---|---|---|
| ApprovalCompleted | approval | 单据所属模块更新状态 | 同事务 |
| StockOutCompleted | warehouse | supply 更新备货；flowerbiz、task 更新进度 | 同事务 |
| DeliveryReceived | supply | flowerbiz 更新实摆；warehouse 处理入库；task 归集成本 | 同事务 |
| RecoveryCompleted | warehouse | flowerbiz 完成减花或换花 | 同事务 |
| FlowerOrderCompleted | flowerbiz | care 回写整改；task 归集；ledger 生成待结算；receivable 生成销售应收 | 同事务 |
| FlowerOrderVoided | flowerbiz | care、task、ledger、receivable 恢复或撤销 | 同事务 |
| PlacementChanged | placement | 更新统计 | 提交后 |
| ContractRentChanged | project | receivable、ledger 重算差额 | 同事务 |
| RentBillConfirmed | receivable | ledger 生成待结算 | 同事务 |
| PaymentConfirmed | payable | ledger 生成凭证来源 | 同事务 |
| ReceiptAllocated | receivable | ledger 生成凭证来源 | 同事务 |
| PeriodClosed | ledger | 其他模块查询账期状态决定能否写入 | 提交后 |

账期状态需要被下层模块判断，但下层不能依赖 ledger。做法：账期查询接口定义在 common，由 ledger 实现。

## 主链

```mermaid
sequenceDiagram
  participant F as 报花
  participant A as 审批
  participant S as 供应
  participant W as 仓储
  participant P as 实摆
  participant L as 结算
  F->>P: 占用绿植
  F->>A: 发起审批
  A-->>F: 审批通过
  F->>S: 创建备货需求
  S->>W: 锁定库存或转采购
  W-->>S: 出库完成
  S-->>F: 现场接收
  F->>P: 更新实摆与起租
  F-->>L: 业务完成，生成待结算
```

## 守恒检查
联合验证与切换核对都使用同一组检查：

1. 需求数量 = 已接收 + 在途 + 待备 + 取消。
2. 库存 = 期初 + 入库 − 出库 ± 调整。
3. 实摆 = 期初 + 加 − 减 ± 调整，且等于流水还原结果。
4. 应回收 = 回库 + 留用 + 报损。
5. 账单期末 = 期初 + 加 − 减 ± 调整。
6. 采购金额 = 已报销 + 在途 + 可报销。
7. 每张凭证借方 = 贷方。
