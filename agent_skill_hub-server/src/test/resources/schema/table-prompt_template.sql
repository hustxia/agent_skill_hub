-- 提示词模板 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS prompt_template (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  template_code varchar(64) DEFAULT NULL COMMENT '模板编码',
  template_name varchar(128) DEFAULT NULL COMMENT '模板名称',
  scene varchar(64) DEFAULT NULL COMMENT '适用场景',
  model_type varchar(64) DEFAULT NULL COMMENT '模型类型',
  content text DEFAULT NULL COMMENT '模板内容',
  variables varchar(512) DEFAULT NULL COMMENT '变量列表',
  version_no varchar(32) DEFAULT NULL COMMENT '当前版本',
  status tinyint DEFAULT NULL COMMENT '状态',
  usage_count int DEFAULT NULL COMMENT '使用次数',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
