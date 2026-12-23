-- 仅开发和测试环境加载（PRS_FLYWAY_LOCATIONS 追加 classpath:db/seed）。
INSERT INTO platform.tenant (id, code, name) VALUES (1, 'T1', '测试租户一'), (2, 'T2', '测试租户二')
ON CONFLICT (id) DO NOTHING;

SELECT set_config('app.tenant_id', '1', true);
INSERT INTO prs.project (id, tenant_id, code, name, status, type)
VALUES (9001, 1, 'P-T1-001', '租户一种子项目', '1', '1') ON CONFLICT (id) DO NOTHING;

SELECT set_config('app.tenant_id', '2', true);
INSERT INTO prs.project (id, tenant_id, code, name, status, type)
VALUES (9002, 2, 'P-T2-001', '租户二种子项目', '1', '1') ON CONFLICT (id) DO NOTHING;
