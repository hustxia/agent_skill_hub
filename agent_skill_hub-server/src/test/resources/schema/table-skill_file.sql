-- 技能文件 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS skill_file (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  skill_id bigint DEFAULT NULL COMMENT '技能ID',
  version_id bigint DEFAULT NULL COMMENT '版本ID',
  file_name varchar(128) DEFAULT NULL COMMENT '文件名',
  file_path varchar(256) DEFAULT NULL COMMENT '文件路径',
  file_type varchar(32) DEFAULT NULL COMMENT '文件类型',
  file_size int DEFAULT NULL COMMENT '文件大小',
  content_hash varchar(128) DEFAULT NULL COMMENT '内容哈希',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
