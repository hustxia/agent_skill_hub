-- 智能体档案 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS agent_profile (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  agent_code varchar(64) DEFAULT NULL COMMENT '智能体编码',
  agent_name varchar(128) DEFAULT NULL COMMENT '智能体名称',
  avatar varchar(256) DEFAULT NULL COMMENT '头像地址',
  description varchar(512) DEFAULT NULL COMMENT '智能体描述',
  model_name varchar(64) DEFAULT NULL COMMENT '使用模型',
  system_prompt text DEFAULT NULL COMMENT '系统提示词',
  status tinyint DEFAULT NULL COMMENT '状态',
  owner varchar(64) DEFAULT NULL COMMENT '负责人',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
