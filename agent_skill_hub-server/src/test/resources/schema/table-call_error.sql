-- 调用异常 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS call_error (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  call_id bigint DEFAULT NULL COMMENT '调用记录ID',
  error_code varchar(32) DEFAULT NULL COMMENT '错误码',
  error_msg varchar(512) DEFAULT NULL COMMENT '错误信息',
  stack_trace text DEFAULT NULL COMMENT '异常堆栈',
  occurred_at datetime DEFAULT NULL COMMENT '发生时间',
  is_handled tinyint DEFAULT NULL COMMENT '是否已处理',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
