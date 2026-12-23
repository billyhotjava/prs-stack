-- platform：平台级表，不启用行级安全，运行账号只读。
-- prs：业务表，必须有 tenant_id，并 ENABLE + FORCE ROW LEVEL SECURITY。
CREATE SCHEMA IF NOT EXISTS platform;
CREATE SCHEMA prs;

GRANT USAGE ON SCHEMA platform, prs TO prs_app;
ALTER DEFAULT PRIVILEGES IN SCHEMA prs GRANT SELECT, INSERT, UPDATE, DELETE ON TABLES TO prs_app;
ALTER DEFAULT PRIVILEGES IN SCHEMA prs GRANT USAGE ON SEQUENCES TO prs_app;

CREATE TABLE platform.tenant (
  id         bigint PRIMARY KEY,
  code       varchar(64)  NOT NULL UNIQUE,
  name       varchar(128) NOT NULL,
  status     varchar(16)  NOT NULL DEFAULT 'ACTIVE',
  created_at timestamptz  NOT NULL DEFAULT now()
);
GRANT SELECT ON platform.tenant TO prs_app;

-- 未设置租户时返回 NULL。连接池复用连接后，未设置的自定义参数读出来是空串而不是 NULL，
-- 直接 ::bigint 会报错，因此统一经本函数取值。
CREATE FUNCTION platform.current_tenant_id() RETURNS bigint
  LANGUAGE sql STABLE
  RETURN nullif(current_setting('app.tenant_id', true), '')::bigint;
GRANT EXECUTE ON FUNCTION platform.current_tenant_id() TO prs_app;
