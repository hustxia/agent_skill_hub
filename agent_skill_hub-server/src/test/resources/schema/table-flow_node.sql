-- 工作流节点 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS flow_node (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  flow_id bigint DEFAULT NULL COMMENT '工作流ID',
  node_key varchar(64) DEFAULT NULL COMMENT '节点标识',
  node_type varchar(32) DEFAULT NULL COMMENT '节点类型',
  node_name varchar(128) DEFAULT NULL COMMENT '节点名称',
  skill_id bigint DEFAULT NULL COMMENT '关联技能',
  config_json text DEFAULT NULL COMMENT '节点配置',
  pos_x int DEFAULT NULL COMMENT 'X坐标',
  pos_y int DEFAULT NULL COMMENT 'Y坐标',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
