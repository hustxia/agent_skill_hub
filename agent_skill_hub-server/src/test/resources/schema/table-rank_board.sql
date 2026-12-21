-- 榜单排名 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS rank_board (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  board_type varchar(32) DEFAULT NULL COMMENT '榜单类型',
  rank_no int DEFAULT NULL COMMENT '排名',
  skill_id bigint DEFAULT NULL COMMENT '技能ID',
  score decimal(10,2) DEFAULT NULL COMMENT '榜单得分',
  period varchar(32) DEFAULT NULL COMMENT '统计周期',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
