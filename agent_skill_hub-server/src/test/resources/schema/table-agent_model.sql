-- 模型配置 测试库建表（H2 MODE=MySQL；由代码生成器 V6.7 逐表落盘，重新生成覆盖）
-- 与正式 db/*.sql 同一列模型产出；转换规则：去 ENGINE/CHARSET/表注释/ON UPDATE
CREATE TABLE IF NOT EXISTS agent_model (
  id bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  model_name varchar(64) DEFAULT NULL COMMENT '模型名称',
  provider varchar(64) DEFAULT NULL COMMENT '模型提供商',
  base_url varchar(256) DEFAULT NULL COMMENT '接口地址',
  api_key varchar(256) DEFAULT NULL COMMENT '访问密钥',
  max_tokens int DEFAULT NULL COMMENT '最大令牌数',
  temperature decimal(3,2) DEFAULT NULL COMMENT '温度参数',
  status tinyint DEFAULT NULL COMMENT '状态',
  deleted tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  create_by bigint NULL COMMENT '创建人',
  create_time datetime NULL COMMENT '创建时间',
  update_by bigint NULL COMMENT '更新人',
  update_time datetime NULL COMMENT '更新时间',
  PRIMARY KEY (id)
);
