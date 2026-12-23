# F1/S3/T01：修正 CI 分支并增加新底座作业

归属：[F1/S3 三月原型处置与持续集成](README.md)；类型：开发；估算：1 点（假设）；负责人：待确认；状态：DONE

前置：无

## 工作内容
- push 分支改为 main
- 新增 JDK 25 的 app 作业
- 修正 pnpm 与 setup-node 顺序

规则、异常、界面与契约以 [Story](README.md) 为准，本文件不重复。

## 可以开始的条件
前置设计与契约已评审，规则样例可用，依赖任务完成。

## 完成标准
- 本地执行同样命令通过；远端首次运行结果补记
- 单元或组件测试随本任务交付

## 实际结果
2026-12-23 完成本地验证：mvn -f sources/pom.xml verify 与 compose config 通过。三月原型作业的既有失败见本 Story 的 T03。远端运行结果见 it/baseline.md。
