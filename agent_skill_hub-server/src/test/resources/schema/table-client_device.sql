-- 客户端设备 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS client_device (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  device_code varchar(64) DEFAULT NULL COMMENT '设备编号',
  device_name varchar(128) DEFAULT NULL COMMENT '设备名称',
  client_type varchar(32) DEFAULT NULL COMMENT '客户端类型',
  os_version varchar(64) DEFAULT NULL COMMENT '系统版本',
  last_online datetime DEFAULT NULL COMMENT '最近在线',
  status tinyint DEFAULT NULL COMMENT '状态',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
