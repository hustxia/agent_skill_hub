-- 评测集 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS eval_dataset (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  dataset_name varchar(128) DEFAULT NULL COMMENT '评测集名称',
  skill_id bigint DEFAULT NULL COMMENT '关联技能',
  description varchar(512) DEFAULT NULL COMMENT '评测集说明',
  case_count int DEFAULT NULL COMMENT '用例数量',
  status tinyint DEFAULT NULL COMMENT '状态',
  owner varchar(64) DEFAULT NULL COMMENT '负责人',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
