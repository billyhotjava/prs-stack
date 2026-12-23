# F1/S1/T02：划分数据库账号并改用 Flyway 建基线

归属：[F1/S1 底座收敛为模块化单体并修复隔离](README.md)；类型：迁移；估算：2 点（假设）；负责人：待确认；状态：DONE

前置：[F1/S1/T01](./T01-合并三个服务为-prs-app-并建立模块边界测试.md)

## 工作内容
- 建库脚本创建 prs_owner、prs_app
- V1 建 platform 与 prs schema，V2 建项目表与隔离策略
- 开发种子单独放 db/seed

规则、异常、界面与契约以 [Story](README.md) 为准，本文件不重复。

## 可以开始的条件
目标结构或映射已评审，可用环境与数据就绪，失败恢复方式明确。

## 完成标准
- 以部署同款脚本起库，迁移由 prs_owner 完成

## 实际结果
2026-12-23 完成。TenantIsolationIT 用部署同款 01-roles.sh 在 postgres:18.7 上起库并完成迁移，表所有者为 prs_owner。
