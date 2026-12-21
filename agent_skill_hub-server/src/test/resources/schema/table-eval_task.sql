-- 评测任务 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS eval_task (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  task_name varchar(128) DEFAULT NULL COMMENT '任务名称',
  dataset_id bigint DEFAULT NULL COMMENT '评测集ID',
  skill_version varchar(32) DEFAULT NULL COMMENT '技能版本',
  model_name varchar(64) DEFAULT NULL COMMENT '评测模型',
  status tinyint DEFAULT NULL COMMENT '任务状态',
  start_time datetime DEFAULT NULL COMMENT '开始时间',
  end_time datetime DEFAULT NULL COMMENT '结束时间',
  score decimal(5,2) DEFAULT NULL COMMENT '综合得分',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
