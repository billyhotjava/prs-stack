CREATE TABLE prs.project (
  id            bigint PRIMARY KEY,
  tenant_id     bigint       NOT NULL REFERENCES platform.tenant (id),
  code          varchar(64),
  name          varchar(128) NOT NULL,
  abbreviation  varchar(128),
  status        varchar(16)  NOT NULL,
  type          varchar(16)  NOT NULL,
  customer_type varchar(32),
  contract_id   bigint,
  manager_id    bigint,
  start_time    timestamptz,
  end_time      timestamptz,
  del_flag      char(1)      NOT NULL DEFAULT '0',
  created_at    timestamptz  NOT NULL DEFAULT now(),
  updated_at    timestamptz  NOT NULL DEFAULT now()
);
CREATE INDEX idx_project_tenant ON prs.project (tenant_id, status, type);

ALTER TABLE prs.project ENABLE ROW LEVEL SECURITY;
ALTER TABLE prs.project FORCE ROW LEVEL SECURITY;
CREATE POLICY tenant_isolation ON prs.project
  USING (tenant_id = platform.current_tenant_id())
  WITH CHECK (tenant_id = platform.current_tenant_id());
