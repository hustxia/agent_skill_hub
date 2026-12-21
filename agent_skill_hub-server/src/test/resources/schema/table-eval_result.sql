-- 评测结果 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS eval_result (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  task_id bigint DEFAULT NULL COMMENT '任务ID',
  case_id bigint DEFAULT NULL COMMENT '用例ID',
  output_text text DEFAULT NULL COMMENT '实际输出',
  score decimal(5,2) DEFAULT NULL COMMENT '得分',
  passed tinyint DEFAULT NULL COMMENT '是否通过',
  latency_ms int DEFAULT NULL COMMENT '耗时毫秒',
  error_msg varchar(512) DEFAULT NULL COMMENT '错误信息',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
