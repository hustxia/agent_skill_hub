-- 技能分类 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS skill_category (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  parent_id bigint DEFAULT NULL COMMENT '上级分类',
  category_name varchar(128) DEFAULT NULL COMMENT '分类名称',
  category_code varchar(64) DEFAULT NULL COMMENT '分类编码',
  icon varchar(128) DEFAULT NULL COMMENT '分类图标',
  sort_no int DEFAULT NULL COMMENT '排序',
  description varchar(256) DEFAULT NULL COMMENT '分类说明',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
