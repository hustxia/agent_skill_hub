-- 工作流执行 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS flow_run (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  flow_id bigint DEFAULT NULL COMMENT '工作流ID',
  run_no varchar(64) DEFAULT NULL COMMENT '执行编号',
  input_json text DEFAULT NULL COMMENT '输入参数',
  output_json text DEFAULT NULL COMMENT '输出结果',
  status tinyint DEFAULT NULL COMMENT '执行状态',
  start_time datetime DEFAULT NULL COMMENT '开始时间',
  end_time datetime DEFAULT NULL COMMENT '结束时间',
  duration_ms int DEFAULT NULL COMMENT '耗时毫秒',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
