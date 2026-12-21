-- 常见问题 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS doc_faq (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  skill_id bigint DEFAULT NULL COMMENT '关联技能',
  question varchar(256) DEFAULT NULL COMMENT '问题',
  answer text DEFAULT NULL COMMENT '回答',
  sort_no int DEFAULT NULL COMMENT '排序',
  helpful_count int DEFAULT NULL COMMENT '有用次数',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
