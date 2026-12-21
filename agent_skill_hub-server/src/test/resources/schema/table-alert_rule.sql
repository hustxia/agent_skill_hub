-- 告警规则 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS alert_rule (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  rule_name varchar(128) DEFAULT NULL COMMENT '规则名称',
  metric varchar(64) DEFAULT NULL COMMENT '监控指标',
  threshold decimal(12,2) DEFAULT NULL COMMENT '阈值',
  compare_op varchar(8) DEFAULT NULL COMMENT '比较符',
  alert_level varchar(16) DEFAULT NULL COMMENT '告警级别',
  notify_channel varchar(64) DEFAULT NULL COMMENT '通知渠道',
  is_enabled tinyint DEFAULT NULL COMMENT '是否启用',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
