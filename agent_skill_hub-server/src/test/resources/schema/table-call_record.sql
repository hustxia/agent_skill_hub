-- 调用记录 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS call_record (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  skill_id bigint DEFAULT NULL COMMENT '技能ID',
  agent_id bigint DEFAULT NULL COMMENT '智能体ID',
  request_no varchar(64) DEFAULT NULL COMMENT '请求编号',
  input_text text DEFAULT NULL COMMENT '输入内容',
  output_text text DEFAULT NULL COMMENT '输出内容',
  status tinyint DEFAULT NULL COMMENT '调用状态',
  latency_ms int DEFAULT NULL COMMENT '耗时毫秒',
  token_usage int DEFAULT NULL COMMENT '令牌用量',
  called_at datetime DEFAULT NULL COMMENT '调用时间',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
