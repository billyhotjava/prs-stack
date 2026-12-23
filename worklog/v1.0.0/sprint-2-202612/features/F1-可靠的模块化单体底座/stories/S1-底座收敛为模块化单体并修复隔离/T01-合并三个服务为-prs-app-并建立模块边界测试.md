# F1/S1/T01：合并三个服务为 prs-app 并建立模块边界测试

归属：[F1/S1 底座收敛为模块化单体并修复隔离](README.md)；类型：开发；估算：3 点（假设）；负责人：待确认；状态：DONE

前置：无

## 工作内容
- 新增 identity、tenancy、project 三个模块，删除 platform、project、shadow 服务
- 引入 Spring Modulith，ModularityTest 校验边界

规则、异常、界面与契约以 [Story](README.md) 为准，本文件不重复。

## 可以开始的条件
前置设计与契约已评审，规则样例可用，依赖任务完成。

## 完成标准
- ModularityTest 通过，工程只剩 common、auth、app
- 单元或组件测试随本任务交付

## 实际结果
2026-12-23 完成。mvn verify 通过；ModularityTest 1 条通过。
