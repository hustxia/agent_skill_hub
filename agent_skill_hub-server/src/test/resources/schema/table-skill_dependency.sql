-- 技能依赖 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS skill_dependency (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  skill_id bigint DEFAULT NULL COMMENT '技能ID',
  dep_name varchar(128) DEFAULT NULL COMMENT '依赖名称',
  dep_version varchar(32) DEFAULT NULL COMMENT '依赖版本',
  dep_type varchar(32) DEFAULT NULL COMMENT '依赖类型',
  is_required tinyint DEFAULT NULL COMMENT '是否必需',
  remark varchar(256) DEFAULT NULL COMMENT '备注',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
