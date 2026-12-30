-- 挡板模拟睡眠时间（单位：毫秒）
INSERT INTO `sys_config`
(`config_id`, `tenant_id`, `config_name`, `config_key`, `config_value`,
 `config_type`, `create_dept`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`)
VALUES
    (2118173392017911810, '000000', '挡板模拟睡眠时间(毫秒)',
     'mock.sleep', '200', 'N',
     103, 1, now(), 1, now(),
     '挡板模式下接口模拟耗时，单位毫秒；0或不配置表示不睡眠');
