-- 评测用例 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS eval_case (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  dataset_id bigint DEFAULT NULL COMMENT '评测集ID',
  input_text text DEFAULT NULL COMMENT '输入内容',
  expected_output text DEFAULT NULL COMMENT '期望输出',
  scoring_rule varchar(256) DEFAULT NULL COMMENT '评分规则',
  difficulty varchar(32) DEFAULT NULL COMMENT '难度',
  tags varchar(256) DEFAULT NULL COMMENT '标签',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
