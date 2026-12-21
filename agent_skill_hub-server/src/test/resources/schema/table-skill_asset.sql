-- 技能资产 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS skill_asset (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  skill_code varchar(64) DEFAULT NULL COMMENT '技能编码',
  skill_name varchar(128) DEFAULT NULL COMMENT '技能名称',
  category_id bigint DEFAULT NULL COMMENT '所属分类',
  summary varchar(512) DEFAULT NULL COMMENT '技能简介',
  description text DEFAULT NULL COMMENT '技能详情',
  author varchar(64) DEFAULT NULL COMMENT '作者',
  latest_version varchar(32) DEFAULT NULL COMMENT '最新版本',
  license varchar(64) DEFAULT NULL COMMENT '开源协议',
  status tinyint DEFAULT NULL COMMENT '状态',
  install_count int DEFAULT NULL COMMENT '安装次数',
  call_count int DEFAULT NULL COMMENT '调用次数',
  rating decimal(3,2) DEFAULT NULL COMMENT '综合评分',
  tags varchar(256) DEFAULT NULL COMMENT '标签',
  published_at datetime DEFAULT NULL COMMENT '发布时间',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
