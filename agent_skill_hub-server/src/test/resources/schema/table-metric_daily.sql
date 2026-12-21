-- 每日指标 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS metric_daily (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  stat_date date DEFAULT NULL COMMENT '统计日期',
  new_skills int DEFAULT NULL COMMENT '新增技能数',
  active_agents int DEFAULT NULL COMMENT '活跃智能体数',
  total_calls int DEFAULT NULL COMMENT '总调用量',
  success_rate decimal(5,2) DEFAULT NULL COMMENT '成功率',
  avg_latency int DEFAULT NULL COMMENT '平均耗时',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
