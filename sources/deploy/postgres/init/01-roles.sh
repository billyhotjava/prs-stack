#!/bin/bash
# 首次建库时执行。prs_owner 拥有库和表、只跑迁移；prs_app 是应用运行账号。
# 二者都不是超级用户：超级用户会绕过行级安全，FORCE 也不起作用。
set -euo pipefail
psql -v ON_ERROR_STOP=1 -U "$POSTGRES_USER" -d "$POSTGRES_DB" \
  -v owner_pw="$PRS_PG_OWNER_PASSWORD" -v app_pw="$PRS_PG_PASSWORD" -v db="$POSTGRES_DB" <<'SQL'
CREATE ROLE prs_owner LOGIN NOSUPERUSER NOBYPASSRLS PASSWORD :'owner_pw';
CREATE ROLE prs_app LOGIN NOSUPERUSER NOBYPASSRLS PASSWORD :'app_pw';
ALTER DATABASE :"db" OWNER TO prs_owner;
SQL
