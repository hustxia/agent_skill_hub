CREATE DATABASE IF NOT EXISTS `agent_skill_hub` DEFAULT CHARACTER SET utf8mb4;

CREATE TABLE IF NOT EXISTS `skill_asset` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `skill_code` varchar(64) NULL COMMENT '技能编码',
  `skill_name` varchar(128) NULL COMMENT '技能名称',
  `category_id` bigint NULL COMMENT '所属分类',
  `summary` varchar(512) NULL COMMENT '技能简介',
  `description` text NULL COMMENT '技能详情',
  `author` varchar(64) NULL COMMENT '作者',
  `latest_version` varchar(32) NULL COMMENT '最新版本',
  `license` varchar(64) NULL COMMENT '开源协议',
  `status` tinyint NULL COMMENT '状态',
  `install_count` int NULL COMMENT '安装次数',
  `call_count` int NULL COMMENT '调用次数',
  `rating` decimal(3,2) NULL COMMENT '综合评分',
  `tags` varchar(256) NULL COMMENT '标签',
  `published_at` datetime NULL COMMENT '发布时间',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='技能资产';

CREATE TABLE IF NOT EXISTS `skill_version` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `skill_id` bigint NULL COMMENT '技能ID',
  `version_no` varchar(32) NULL COMMENT '版本号',
  `changelog` text NULL COMMENT '更新说明',
  `package_path` varchar(256) NULL COMMENT '包路径',
  `package_size` int NULL COMMENT '包大小',
  `checksum` varchar(128) NULL COMMENT '校验和',
  `status` tinyint NULL COMMENT '状态',
  `published_at` datetime NULL COMMENT '发布时间',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='技能版本';

CREATE TABLE IF NOT EXISTS `skill_file` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `skill_id` bigint NULL COMMENT '技能ID',
  `version_id` bigint NULL COMMENT '版本ID',
  `file_name` varchar(128) NULL COMMENT '文件名',
  `file_path` varchar(256) NULL COMMENT '文件路径',
  `file_type` varchar(32) NULL COMMENT '文件类型',
  `file_size` int NULL COMMENT '文件大小',
  `content_hash` varchar(128) NULL COMMENT '内容哈希',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='技能文件';

CREATE TABLE IF NOT EXISTS `skill_dependency` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `skill_id` bigint NULL COMMENT '技能ID',
  `dep_name` varchar(128) NULL COMMENT '依赖名称',
  `dep_version` varchar(32) NULL COMMENT '依赖版本',
  `dep_type` varchar(32) NULL COMMENT '依赖类型',
  `is_required` tinyint NULL COMMENT '是否必需',
  `remark` varchar(256) NULL COMMENT '备注',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='技能依赖';

CREATE TABLE IF NOT EXISTS `prompt_template` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `template_code` varchar(64) NULL COMMENT '模板编码',
  `template_name` varchar(128) NULL COMMENT '模板名称',
  `scene` varchar(64) NULL COMMENT '适用场景',
  `model_type` varchar(64) NULL COMMENT '模型类型',
  `content` text NULL COMMENT '模板内容',
  `variables` varchar(512) NULL COMMENT '变量列表',
  `version_no` varchar(32) NULL COMMENT '当前版本',
  `status` tinyint NULL COMMENT '状态',
  `usage_count` int NULL COMMENT '使用次数',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='提示词模板';

CREATE TABLE IF NOT EXISTS `prompt_version` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `template_id` bigint NULL COMMENT '模板ID',
  `version_no` varchar(32) NULL COMMENT '版本号',
  `content` text NULL COMMENT '版本内容',
  `change_note` varchar(512) NULL COMMENT '变更说明',
  `is_active` tinyint NULL COMMENT '是否当前版本',
  `operator_name` varchar(64) NULL COMMENT '操作人',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='模板版本';

CREATE TABLE IF NOT EXISTS `prompt_variable` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `template_id` bigint NULL COMMENT '模板ID',
  `var_name` varchar(64) NULL COMMENT '变量名',
  `var_type` varchar(32) NULL COMMENT '变量类型',
  `default_value` varchar(256) NULL COMMENT '默认值',
  `is_required` tinyint NULL COMMENT '是否必填',
  `description` varchar(256) NULL COMMENT '变量说明',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='模板变量';

CREATE TABLE IF NOT EXISTS `prompt_example` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `template_id` bigint NULL COMMENT '模板ID',
  `title` varchar(128) NULL COMMENT '示例标题',
  `input_text` text NULL COMMENT '输入示例',
  `output_text` text NULL COMMENT '输出示例',
  `model_name` varchar(64) NULL COMMENT '使用模型',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='模板示例';

CREATE TABLE IF NOT EXISTS `eval_dataset` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `dataset_name` varchar(128) NULL COMMENT '评测集名称',
  `skill_id` bigint NULL COMMENT '关联技能',
  `description` varchar(512) NULL COMMENT '评测集说明',
  `case_count` int NULL COMMENT '用例数量',
  `status` tinyint NULL COMMENT '状态',
  `owner` varchar(64) NULL COMMENT '负责人',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='评测集';

CREATE TABLE IF NOT EXISTS `eval_case` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `dataset_id` bigint NULL COMMENT '评测集ID',
  `input_text` text NULL COMMENT '输入内容',
  `expected_output` text NULL COMMENT '期望输出',
  `scoring_rule` varchar(256) NULL COMMENT '评分规则',
  `difficulty` varchar(32) NULL COMMENT '难度',
  `tags` varchar(256) NULL COMMENT '标签',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='评测用例';

CREATE TABLE IF NOT EXISTS `eval_task` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `task_name` varchar(128) NULL COMMENT '任务名称',
  `dataset_id` bigint NULL COMMENT '评测集ID',
  `skill_version` varchar(32) NULL COMMENT '技能版本',
  `model_name` varchar(64) NULL COMMENT '评测模型',
  `status` tinyint NULL COMMENT '任务状态',
  `start_time` datetime NULL COMMENT '开始时间',
  `end_time` datetime NULL COMMENT '结束时间',
  `score` decimal(5,2) NULL COMMENT '综合得分',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='评测任务';

CREATE TABLE IF NOT EXISTS `eval_result` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `task_id` bigint NULL COMMENT '任务ID',
  `case_id` bigint NULL COMMENT '用例ID',
  `output_text` text NULL COMMENT '实际输出',
  `score` decimal(5,2) NULL COMMENT '得分',
  `passed` tinyint NULL COMMENT '是否通过',
  `latency_ms` int NULL COMMENT '耗时毫秒',
  `error_msg` varchar(512) NULL COMMENT '错误信息',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='评测结果';

CREATE TABLE IF NOT EXISTS `agent_profile` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `agent_code` varchar(64) NULL COMMENT '智能体编码',
  `agent_name` varchar(128) NULL COMMENT '智能体名称',
  `avatar` varchar(256) NULL COMMENT '头像地址',
  `description` varchar(512) NULL COMMENT '智能体描述',
  `model_name` varchar(64) NULL COMMENT '使用模型',
  `system_prompt` text NULL COMMENT '系统提示词',
  `status` tinyint NULL COMMENT '状态',
  `owner` varchar(64) NULL COMMENT '负责人',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='智能体档案';

CREATE TABLE IF NOT EXISTS `agent_skill_bind` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `agent_id` bigint NULL COMMENT '智能体ID',
  `skill_id` bigint NULL COMMENT '技能ID',
  `version_no` varchar(32) NULL COMMENT '使用版本',
  `is_enabled` tinyint NULL COMMENT '是否启用',
  `priority` int NULL COMMENT '优先级',
  `config_json` text NULL COMMENT '绑定配置',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='智能体技能绑定';

CREATE TABLE IF NOT EXISTS `agent_channel` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `agent_id` bigint NULL COMMENT '智能体ID',
  `channel_type` varchar(32) NULL COMMENT '渠道类型',
  `channel_name` varchar(128) NULL COMMENT '渠道名称',
  `endpoint` varchar(256) NULL COMMENT '接入地址',
  `status` tinyint NULL COMMENT '状态',
  `last_heartbeat` datetime NULL COMMENT '最近心跳',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='智能体渠道';

CREATE TABLE IF NOT EXISTS `agent_model` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `model_name` varchar(64) NULL COMMENT '模型名称',
  `provider` varchar(64) NULL COMMENT '模型提供商',
  `base_url` varchar(256) NULL COMMENT '接口地址',
  `api_key` varchar(256) NULL COMMENT '访问密钥',
  `max_tokens` int NULL COMMENT '最大令牌数',
  `temperature` decimal(3,2) NULL COMMENT '温度参数',
  `status` tinyint NULL COMMENT '状态',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='模型配置';

CREATE TABLE IF NOT EXISTS `flow_definition` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `flow_code` varchar(64) NULL COMMENT '流程编码',
  `flow_name` varchar(128) NULL COMMENT '工作流名称',
  `description` varchar(512) NULL COMMENT '流程说明',
  `graph_json` text NULL COMMENT '流程图定义',
  `version_no` varchar(32) NULL COMMENT '版本号',
  `status` tinyint NULL COMMENT '状态',
  `owner` varchar(64) NULL COMMENT '负责人',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='工作流定义';

CREATE TABLE IF NOT EXISTS `flow_node` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `flow_id` bigint NULL COMMENT '工作流ID',
  `node_key` varchar(64) NULL COMMENT '节点标识',
  `node_type` varchar(32) NULL COMMENT '节点类型',
  `node_name` varchar(128) NULL COMMENT '节点名称',
  `skill_id` bigint NULL COMMENT '关联技能',
  `config_json` text NULL COMMENT '节点配置',
  `pos_x` int NULL COMMENT 'X坐标',
  `pos_y` int NULL COMMENT 'Y坐标',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='工作流节点';

CREATE TABLE IF NOT EXISTS `flow_run` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `flow_id` bigint NULL COMMENT '工作流ID',
  `run_no` varchar(64) NULL COMMENT '执行编号',
  `input_json` text NULL COMMENT '输入参数',
  `output_json` text NULL COMMENT '输出结果',
  `status` tinyint NULL COMMENT '执行状态',
  `start_time` datetime NULL COMMENT '开始时间',
  `end_time` datetime NULL COMMENT '结束时间',
  `duration_ms` int NULL COMMENT '耗时毫秒',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='工作流执行';

CREATE TABLE IF NOT EXISTS `skill_install` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `skill_id` bigint NULL COMMENT '技能ID',
  `version_no` varchar(32) NULL COMMENT '安装版本',
  `device_id` bigint NULL COMMENT '设备ID',
  `client_type` varchar(32) NULL COMMENT '客户端类型',
  `installed_at` datetime NULL COMMENT '安装时间',
  `status` tinyint NULL COMMENT '状态',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='技能安装';

CREATE TABLE IF NOT EXISTS `skill_release` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `skill_id` bigint NULL COMMENT '技能ID',
  `release_no` varchar(64) NULL COMMENT '发布单号',
  `release_channel` varchar(64) NULL COMMENT '发布渠道',
  `release_note` varchar(512) NULL COMMENT '发布说明',
  `status` tinyint NULL COMMENT '状态',
  `released_at` datetime NULL COMMENT '发布时间',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='技能发布';

CREATE TABLE IF NOT EXISTS `client_device` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `device_code` varchar(64) NULL COMMENT '设备编号',
  `device_name` varchar(128) NULL COMMENT '设备名称',
  `client_type` varchar(32) NULL COMMENT '客户端类型',
  `os_version` varchar(64) NULL COMMENT '系统版本',
  `last_online` datetime NULL COMMENT '最近在线',
  `status` tinyint NULL COMMENT '状态',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='客户端设备';

CREATE TABLE IF NOT EXISTS `dist_channel` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `channel_code` varchar(64) NULL COMMENT '渠道编码',
  `channel_name` varchar(128) NULL COMMENT '渠道名称',
  `channel_type` varchar(32) NULL COMMENT '渠道类型',
  `description` varchar(512) NULL COMMENT '渠道说明',
  `status` tinyint NULL COMMENT '状态',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='分发渠道';

CREATE TABLE IF NOT EXISTS `call_record` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `skill_id` bigint NULL COMMENT '技能ID',
  `agent_id` bigint NULL COMMENT '智能体ID',
  `request_no` varchar(64) NULL COMMENT '请求编号',
  `input_text` text NULL COMMENT '输入内容',
  `output_text` text NULL COMMENT '输出内容',
  `status` tinyint NULL COMMENT '调用状态',
  `latency_ms` int NULL COMMENT '耗时毫秒',
  `token_usage` int NULL COMMENT '令牌用量',
  `called_at` datetime NULL COMMENT '调用时间',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='调用记录';

CREATE TABLE IF NOT EXISTS `call_stat` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `stat_date` date NULL COMMENT '统计日期',
  `skill_id` bigint NULL COMMENT '技能ID',
  `call_count` int NULL COMMENT '调用次数',
  `success_count` int NULL COMMENT '成功次数',
  `fail_count` int NULL COMMENT '失败次数',
  `avg_latency` int NULL COMMENT '平均耗时',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='调用统计';

CREATE TABLE IF NOT EXISTS `call_error` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `call_id` bigint NULL COMMENT '调用记录ID',
  `error_code` varchar(32) NULL COMMENT '错误码',
  `error_msg` varchar(512) NULL COMMENT '错误信息',
  `stack_trace` text NULL COMMENT '异常堆栈',
  `occurred_at` datetime NULL COMMENT '发生时间',
  `is_handled` tinyint NULL COMMENT '是否已处理',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='调用异常';

CREATE TABLE IF NOT EXISTS `alert_rule` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `rule_name` varchar(128) NULL COMMENT '规则名称',
  `metric` varchar(64) NULL COMMENT '监控指标',
  `threshold` decimal(12,2) NULL COMMENT '阈值',
  `compare_op` varchar(8) NULL COMMENT '比较符',
  `alert_level` varchar(16) NULL COMMENT '告警级别',
  `notify_channel` varchar(64) NULL COMMENT '通知渠道',
  `is_enabled` tinyint NULL COMMENT '是否启用',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='告警规则';

CREATE TABLE IF NOT EXISTS `review_submission` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `skill_id` bigint NULL COMMENT '技能ID',
  `version_no` varchar(32) NULL COMMENT '版本号',
  `submitter` varchar(64) NULL COMMENT '提交人',
  `submit_note` varchar(512) NULL COMMENT '提交说明',
  `status` tinyint NULL COMMENT '审核状态',
  `submitted_at` datetime NULL COMMENT '提交时间',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='审核提交';

CREATE TABLE IF NOT EXISTS `review_record` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `submission_id` bigint NULL COMMENT '提交单ID',
  `reviewer` varchar(64) NULL COMMENT '审核人',
  `result` varchar(16) NULL COMMENT '审核结果',
  `comment` varchar(512) NULL COMMENT '审核意见',
  `reviewed_at` datetime NULL COMMENT '审核时间',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='审核记录';

CREATE TABLE IF NOT EXISTS `risk_check` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `skill_id` bigint NULL COMMENT '技能ID',
  `check_type` varchar(32) NULL COMMENT '检查类型',
  `check_result` varchar(16) NULL COMMENT '检查结果',
  `risk_level` varchar(16) NULL COMMENT '风险等级',
  `detail` varchar(512) NULL COMMENT '检查详情',
  `checked_at` datetime NULL COMMENT '检查时间',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='合规检查';

CREATE TABLE IF NOT EXISTS `skill_category` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `parent_id` bigint NULL COMMENT '上级分类',
  `category_name` varchar(128) NULL COMMENT '分类名称',
  `category_code` varchar(64) NULL COMMENT '分类编码',
  `icon` varchar(128) NULL COMMENT '分类图标',
  `sort_no` int NULL COMMENT '排序',
  `description` varchar(256) NULL COMMENT '分类说明',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='技能分类';

CREATE TABLE IF NOT EXISTS `skill_tag` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `tag_name` varchar(64) NULL COMMENT '标签名称',
  `color` varchar(16) NULL COMMENT '标签颜色',
  `tag_type` varchar(32) NULL COMMENT '标签类型',
  `usage_count` int NULL COMMENT '使用次数',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='技能标签';

CREATE TABLE IF NOT EXISTS `skill_tag_rel` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `tag_id` bigint NULL COMMENT '标签ID',
  `skill_id` bigint NULL COMMENT '技能ID',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='标签关联';

CREATE TABLE IF NOT EXISTS `doc_article` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `title` varchar(128) NULL COMMENT '文档标题',
  `skill_id` bigint NULL COMMENT '关联技能',
  `doc_type` varchar(32) NULL COMMENT '文档类型',
  `content` text NULL COMMENT '文档内容',
  `author` varchar(64) NULL COMMENT '作者',
  `view_count` int NULL COMMENT '浏览次数',
  `status` tinyint NULL COMMENT '状态',
  `published_at` datetime NULL COMMENT '发布时间',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='技能文档';

CREATE TABLE IF NOT EXISTS `doc_example` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `skill_id` bigint NULL COMMENT '关联技能',
  `title` varchar(128) NULL COMMENT '示例标题',
  `language` varchar(32) NULL COMMENT '编程语言',
  `code_snippet` text NULL COMMENT '示例代码',
  `description` varchar(512) NULL COMMENT '示例说明',
  `sort_no` int NULL COMMENT '排序',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='使用示例';

CREATE TABLE IF NOT EXISTS `doc_faq` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `skill_id` bigint NULL COMMENT '关联技能',
  `question` varchar(256) NULL COMMENT '问题',
  `answer` text NULL COMMENT '回答',
  `sort_no` int NULL COMMENT '排序',
  `helpful_count` int NULL COMMENT '有用次数',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='常见问题';

CREATE TABLE IF NOT EXISTS `metric_daily` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `stat_date` date NULL COMMENT '统计日期',
  `new_skills` int NULL COMMENT '新增技能数',
  `active_agents` int NULL COMMENT '活跃智能体数',
  `total_calls` int NULL COMMENT '总调用量',
  `success_rate` decimal(5,2) NULL COMMENT '成功率',
  `avg_latency` int NULL COMMENT '平均耗时',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='每日指标';

CREATE TABLE IF NOT EXISTS `rank_board` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `board_type` varchar(32) NULL COMMENT '榜单类型',
  `rank_no` int NULL COMMENT '排名',
  `skill_id` bigint NULL COMMENT '技能ID',
  `score` decimal(10,2) NULL COMMENT '榜单得分',
  `period` varchar(32) NULL COMMENT '统计周期',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='榜单排名';

CREATE TABLE IF NOT EXISTS `skill_favorite` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `skill_id` bigint NULL COMMENT '技能ID',
  `user_name` varchar(64) NULL COMMENT '收藏用户',
  `favorited_at` datetime NULL COMMENT '收藏时间',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` bigint NULL COMMENT '创建人',
  `update_by` bigint NULL COMMENT '更新人',
  `deleted` tinyint NOT NULL DEFAULT 0 COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='技能收藏';
