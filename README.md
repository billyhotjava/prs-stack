# PRS — 花卉租赁 App

新系统正在 `sources/` 重建；三月原型只作能力参考。

- **后端底座**：[sources/README.md](sources/README.md)。`prs-app` 是模块化单体，`prs-auth` 负责边缘鉴权，`prs-common` 放共用契约。
- **工作记录**：[worklog/README.md](worklog/README.md)，含架构、迁移清单、界面设计和全部 Feature、Story、Task。
- **历史归档**：2026-12-23 之前的规划在 [dts-rdc](https://github.com/billyhotjava/dts-rdc/tree/main/dts-worklog/spaces/prs/archive/prs-stack-worklog)，只读。其中旧状态与旧路径按历史快照理解。

## 3 月原型（历史参考）

Plants Rental Platform (`PRS`) is an independently developed and independently
deployed industry pack for plant-rental operations.

### Layout

- `backend`: Spring Boot service for business APIs and DTS RPC skill endpoints
- `frontend`: Vite + React remote application
- `pack`: DTS-compatible pack manifest, ontology, menus, and permissions
- `deploy`: standalone deployment assets
- `scripts`: pack build, validation, and smoke scripts

### Commands（仅针对 3 月原型）

- `make help`: show available commands
- `make backend-test`: run backend tests
- `make frontend-build`: build the remote frontend
- `make pack-validate`: validate pack structure
- `make smoke-local`: run local smoke checks

## Shared contracts and module independence

`sources/prs-common` contains PRS-specific framework configuration. It remains
inside PRS; sharing Spring/JPA configuration across all DTS products would couple
their runtimes. Shared Pack wire formats and offline tooling live in the versioned
`dts-common-pack` release. PRS produces its industry assets locally and invokes
that tool through `DTS_PACK_CLI`; no Studio implementation dependency is required.

```bash
DTS_PACK_CLI=/path/to/installed/pack-cli ./tools/build-studio-pack /tmp/new-prs.dtspack
```
