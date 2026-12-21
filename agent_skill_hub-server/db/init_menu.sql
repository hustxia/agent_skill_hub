-- ============================================================
-- 代码生成器产出的菜单注册 SQL（三级结构：系统 → 业务域 → 页面）
-- 目标工程需存在 sys_menu / sys_role_menu（字段：parent_id,name,path,component,perms,type,sort,status,deleted）
-- 生成时间：2026-12-21 10:02:55
-- 父菜单 ID：0    授权角色 ID：1
-- ============================================================

START TRANSACTION;

-- 【一级】AI Agent 技能管理平台
SET @dir_sys_agent_skill_hub = (SELECT id FROM sys_menu WHERE parent_id = 0 AND name = 'AI Agent 技能管理平台' AND type = 1 AND deleted = 0 LIMIT 1);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
SELECT 0, 'AI Agent 技能管理平台', '/agent_skill_hub', NULL, NULL, 1, 1, 1, 0 FROM DUAL
WHERE @dir_sys_agent_skill_hub IS NULL;
SET @dir_sys_agent_skill_hub = COALESCE(@dir_sys_agent_skill_hub, LAST_INSERT_ID());

-- 【二级】其他
SET @dir_grp_other = (SELECT id FROM sys_menu WHERE parent_id = @dir_sys_agent_skill_hub AND name = '其他' AND type = 1 AND deleted = 0 LIMIT 1);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
SELECT @dir_sys_agent_skill_hub, '其他', '/agent_skill_hub/other', NULL, NULL, 1, 1, 1, 0 FROM DUAL
WHERE @dir_grp_other IS NULL;
SET @dir_grp_other = COALESCE(@dir_grp_other, LAST_INSERT_ID());

-- 【二级】调度作业
SET @dir_grp_dispatch = (SELECT id FROM sys_menu WHERE parent_id = @dir_sys_agent_skill_hub AND name = '调度作业' AND type = 1 AND deleted = 0 LIMIT 1);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
SELECT @dir_sys_agent_skill_hub, '调度作业', '/agent_skill_hub/dispatch', NULL, NULL, 1, 1, 1, 0 FROM DUAL
WHERE @dir_grp_dispatch IS NULL;
SET @dir_grp_dispatch = COALESCE(@dir_grp_dispatch, LAST_INSERT_ID());

-- 【二级】流程管理
SET @dir_grp_flow = (SELECT id FROM sys_menu WHERE parent_id = @dir_sys_agent_skill_hub AND name = '流程管理' AND type = 1 AND deleted = 0 LIMIT 1);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
SELECT @dir_sys_agent_skill_hub, '流程管理', '/agent_skill_hub/flow', NULL, NULL, 1, 1, 1, 0 FROM DUAL
WHERE @dir_grp_flow IS NULL;
SET @dir_grp_flow = COALESCE(@dir_grp_flow, LAST_INSERT_ID());

-- 【二级】客户管理
SET @dir_grp_customer = (SELECT id FROM sys_menu WHERE parent_id = @dir_sys_agent_skill_hub AND name = '客户管理' AND type = 1 AND deleted = 0 LIMIT 1);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
SELECT @dir_sys_agent_skill_hub, '客户管理', '/agent_skill_hub/customer', NULL, NULL, 1, 1, 1, 0 FROM DUAL
WHERE @dir_grp_customer IS NULL;
SET @dir_grp_customer = COALESCE(@dir_grp_customer, LAST_INSERT_ID());

-- ===== 三级：页面 =====
-- AI Agent 技能管理平台 / 其他 / 技能资产（skill_asset）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '技能资产', '/agent_skill_hub/other/skill_asset/list', 'skill_asset/index', 'agent_skill_hub_skill_asset:list', 2, 1, 1, 0);
SET @menu_skill_asset = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_skill_asset, '新增', NULL, NULL, 'agent_skill_hub_skill_asset:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_skill_asset, '修改', NULL, NULL, 'agent_skill_hub_skill_asset:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_skill_asset, '删除', NULL, NULL, 'agent_skill_hub_skill_asset:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_skill_asset, 0);

-- AI Agent 技能管理平台 / 其他 / 技能版本（skill_version）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '技能版本', '/agent_skill_hub/other/skill_version/list', 'skill_version/index', 'agent_skill_hub_skill_version:list', 2, 1, 1, 0);
SET @menu_skill_version = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_skill_version, '新增', NULL, NULL, 'agent_skill_hub_skill_version:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_skill_version, '修改', NULL, NULL, 'agent_skill_hub_skill_version:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_skill_version, '删除', NULL, NULL, 'agent_skill_hub_skill_version:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_skill_version, 0);

-- AI Agent 技能管理平台 / 其他 / 技能文件（skill_file）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '技能文件', '/agent_skill_hub/other/skill_file/list', 'skill_file/index', 'agent_skill_hub_skill_file:list', 2, 1, 1, 0);
SET @menu_skill_file = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_skill_file, '新增', NULL, NULL, 'agent_skill_hub_skill_file:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_skill_file, '修改', NULL, NULL, 'agent_skill_hub_skill_file:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_skill_file, '删除', NULL, NULL, 'agent_skill_hub_skill_file:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_skill_file, 0);

-- AI Agent 技能管理平台 / 其他 / 技能依赖（skill_dependency）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '技能依赖', '/agent_skill_hub/other/skill_dependency/list', 'skill_dependency/index', 'agent_skill_hub_skill_dependency:list', 2, 1, 1, 0);
SET @menu_skill_dependency = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_skill_dependency, '新增', NULL, NULL, 'agent_skill_hub_skill_dependency:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_skill_dependency, '修改', NULL, NULL, 'agent_skill_hub_skill_dependency:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_skill_dependency, '删除', NULL, NULL, 'agent_skill_hub_skill_dependency:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_skill_dependency, 0);

-- AI Agent 技能管理平台 / 其他 / 提示词模板（prompt_template）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '提示词模板', '/agent_skill_hub/other/prompt_template/list', 'prompt_template/index', 'agent_skill_hub_prompt_template:list', 2, 1, 1, 0);
SET @menu_prompt_template = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_prompt_template, '新增', NULL, NULL, 'agent_skill_hub_prompt_template:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_prompt_template, '修改', NULL, NULL, 'agent_skill_hub_prompt_template:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_prompt_template, '删除', NULL, NULL, 'agent_skill_hub_prompt_template:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_prompt_template, 0);

-- AI Agent 技能管理平台 / 其他 / 模板版本（prompt_version）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '模板版本', '/agent_skill_hub/other/prompt_version/list', 'prompt_version/index', 'agent_skill_hub_prompt_version:list', 2, 1, 1, 0);
SET @menu_prompt_version = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_prompt_version, '新增', NULL, NULL, 'agent_skill_hub_prompt_version:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_prompt_version, '修改', NULL, NULL, 'agent_skill_hub_prompt_version:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_prompt_version, '删除', NULL, NULL, 'agent_skill_hub_prompt_version:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_prompt_version, 0);

-- AI Agent 技能管理平台 / 其他 / 模板变量（prompt_variable）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '模板变量', '/agent_skill_hub/other/prompt_variable/list', 'prompt_variable/index', 'agent_skill_hub_prompt_variable:list', 2, 1, 1, 0);
SET @menu_prompt_variable = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_prompt_variable, '新增', NULL, NULL, 'agent_skill_hub_prompt_variable:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_prompt_variable, '修改', NULL, NULL, 'agent_skill_hub_prompt_variable:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_prompt_variable, '删除', NULL, NULL, 'agent_skill_hub_prompt_variable:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_prompt_variable, 0);

-- AI Agent 技能管理平台 / 其他 / 模板示例（prompt_example）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '模板示例', '/agent_skill_hub/other/prompt_example/list', 'prompt_example/index', 'agent_skill_hub_prompt_example:list', 2, 1, 1, 0);
SET @menu_prompt_example = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_prompt_example, '新增', NULL, NULL, 'agent_skill_hub_prompt_example:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_prompt_example, '修改', NULL, NULL, 'agent_skill_hub_prompt_example:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_prompt_example, '删除', NULL, NULL, 'agent_skill_hub_prompt_example:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_prompt_example, 0);

-- AI Agent 技能管理平台 / 其他 / 评测集（eval_dataset）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '评测集', '/agent_skill_hub/other/eval_dataset/list', 'eval_dataset/index', 'agent_skill_hub_eval_dataset:list', 2, 1, 1, 0);
SET @menu_eval_dataset = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_eval_dataset, '新增', NULL, NULL, 'agent_skill_hub_eval_dataset:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_eval_dataset, '修改', NULL, NULL, 'agent_skill_hub_eval_dataset:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_eval_dataset, '删除', NULL, NULL, 'agent_skill_hub_eval_dataset:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_eval_dataset, 0);

-- AI Agent 技能管理平台 / 其他 / 评测用例（eval_case）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '评测用例', '/agent_skill_hub/other/eval_case/list', 'eval_case/index', 'agent_skill_hub_eval_case:list', 2, 1, 1, 0);
SET @menu_eval_case = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_eval_case, '新增', NULL, NULL, 'agent_skill_hub_eval_case:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_eval_case, '修改', NULL, NULL, 'agent_skill_hub_eval_case:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_eval_case, '删除', NULL, NULL, 'agent_skill_hub_eval_case:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_eval_case, 0);

-- AI Agent 技能管理平台 / 调度作业 / 评测任务（eval_task）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_dispatch, '评测任务', '/agent_skill_hub/dispatch/eval_task/list', 'eval_task/index', 'agent_skill_hub_eval_task:list', 2, 1, 1, 0);
SET @menu_eval_task = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_eval_task, '新增', NULL, NULL, 'agent_skill_hub_eval_task:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_eval_task, '修改', NULL, NULL, 'agent_skill_hub_eval_task:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_eval_task, '删除', NULL, NULL, 'agent_skill_hub_eval_task:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_eval_task, 0);

-- AI Agent 技能管理平台 / 其他 / 评测结果（eval_result）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '评测结果', '/agent_skill_hub/other/eval_result/list', 'eval_result/index', 'agent_skill_hub_eval_result:list', 2, 1, 1, 0);
SET @menu_eval_result = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_eval_result, '新增', NULL, NULL, 'agent_skill_hub_eval_result:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_eval_result, '修改', NULL, NULL, 'agent_skill_hub_eval_result:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_eval_result, '删除', NULL, NULL, 'agent_skill_hub_eval_result:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_eval_result, 0);

-- AI Agent 技能管理平台 / 其他 / 智能体档案（agent_profile）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '智能体档案', '/agent_skill_hub/other/agent_profile/list', 'agent_profile/index', 'agent_skill_hub_agent_profile:list', 2, 1, 1, 0);
SET @menu_agent_profile = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_agent_profile, '新增', NULL, NULL, 'agent_skill_hub_agent_profile:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_agent_profile, '修改', NULL, NULL, 'agent_skill_hub_agent_profile:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_agent_profile, '删除', NULL, NULL, 'agent_skill_hub_agent_profile:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_agent_profile, 0);

-- AI Agent 技能管理平台 / 其他 / 智能体技能绑定（agent_skill_bind）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '智能体技能绑定', '/agent_skill_hub/other/agent_skill_bind/list', 'agent_skill_bind/index', 'agent_skill_hub_agent_skill_bind:list', 2, 1, 1, 0);
SET @menu_agent_skill_bind = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_agent_skill_bind, '新增', NULL, NULL, 'agent_skill_hub_agent_skill_bind:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_agent_skill_bind, '修改', NULL, NULL, 'agent_skill_hub_agent_skill_bind:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_agent_skill_bind, '删除', NULL, NULL, 'agent_skill_hub_agent_skill_bind:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_agent_skill_bind, 0);

-- AI Agent 技能管理平台 / 其他 / 智能体渠道（agent_channel）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '智能体渠道', '/agent_skill_hub/other/agent_channel/list', 'agent_channel/index', 'agent_skill_hub_agent_channel:list', 2, 1, 1, 0);
SET @menu_agent_channel = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_agent_channel, '新增', NULL, NULL, 'agent_skill_hub_agent_channel:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_agent_channel, '修改', NULL, NULL, 'agent_skill_hub_agent_channel:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_agent_channel, '删除', NULL, NULL, 'agent_skill_hub_agent_channel:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_agent_channel, 0);

-- AI Agent 技能管理平台 / 其他 / 模型配置（agent_model）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '模型配置', '/agent_skill_hub/other/agent_model/list', 'agent_model/index', 'agent_skill_hub_agent_model:list', 2, 1, 1, 0);
SET @menu_agent_model = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_agent_model, '新增', NULL, NULL, 'agent_skill_hub_agent_model:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_agent_model, '修改', NULL, NULL, 'agent_skill_hub_agent_model:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_agent_model, '删除', NULL, NULL, 'agent_skill_hub_agent_model:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_agent_model, 0);

-- AI Agent 技能管理平台 / 流程管理 / 工作流定义（flow_definition）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_flow, '工作流定义', '/agent_skill_hub/flow/flow_definition/list', 'flow_definition/index', 'agent_skill_hub_flow_definition:list', 2, 1, 1, 0);
SET @menu_flow_definition = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_flow_definition, '新增', NULL, NULL, 'agent_skill_hub_flow_definition:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_flow_definition, '修改', NULL, NULL, 'agent_skill_hub_flow_definition:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_flow_definition, '删除', NULL, NULL, 'agent_skill_hub_flow_definition:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_flow_definition, 0);

-- AI Agent 技能管理平台 / 流程管理 / 工作流节点（flow_node）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_flow, '工作流节点', '/agent_skill_hub/flow/flow_node/list', 'flow_node/index', 'agent_skill_hub_flow_node:list', 2, 1, 1, 0);
SET @menu_flow_node = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_flow_node, '新增', NULL, NULL, 'agent_skill_hub_flow_node:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_flow_node, '修改', NULL, NULL, 'agent_skill_hub_flow_node:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_flow_node, '删除', NULL, NULL, 'agent_skill_hub_flow_node:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_flow_node, 0);

-- AI Agent 技能管理平台 / 流程管理 / 工作流执行（flow_run）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_flow, '工作流执行', '/agent_skill_hub/flow/flow_run/list', 'flow_run/index', 'agent_skill_hub_flow_run:list', 2, 1, 1, 0);
SET @menu_flow_run = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_flow_run, '新增', NULL, NULL, 'agent_skill_hub_flow_run:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_flow_run, '修改', NULL, NULL, 'agent_skill_hub_flow_run:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_flow_run, '删除', NULL, NULL, 'agent_skill_hub_flow_run:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_flow_run, 0);

-- AI Agent 技能管理平台 / 其他 / 技能安装（skill_install）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '技能安装', '/agent_skill_hub/other/skill_install/list', 'skill_install/index', 'agent_skill_hub_skill_install:list', 2, 1, 1, 0);
SET @menu_skill_install = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_skill_install, '新增', NULL, NULL, 'agent_skill_hub_skill_install:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_skill_install, '修改', NULL, NULL, 'agent_skill_hub_skill_install:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_skill_install, '删除', NULL, NULL, 'agent_skill_hub_skill_install:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_skill_install, 0);

-- AI Agent 技能管理平台 / 其他 / 技能发布（skill_release）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '技能发布', '/agent_skill_hub/other/skill_release/list', 'skill_release/index', 'agent_skill_hub_skill_release:list', 2, 1, 1, 0);
SET @menu_skill_release = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_skill_release, '新增', NULL, NULL, 'agent_skill_hub_skill_release:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_skill_release, '修改', NULL, NULL, 'agent_skill_hub_skill_release:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_skill_release, '删除', NULL, NULL, 'agent_skill_hub_skill_release:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_skill_release, 0);

-- AI Agent 技能管理平台 / 客户管理 / 客户端设备（client_device）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_customer, '客户端设备', '/agent_skill_hub/customer/client_device/list', 'client_device/index', 'agent_skill_hub_client_device:list', 2, 1, 1, 0);
SET @menu_client_device = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_client_device, '新增', NULL, NULL, 'agent_skill_hub_client_device:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_client_device, '修改', NULL, NULL, 'agent_skill_hub_client_device:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_client_device, '删除', NULL, NULL, 'agent_skill_hub_client_device:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_client_device, 0);

-- AI Agent 技能管理平台 / 其他 / 分发渠道（dist_channel）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '分发渠道', '/agent_skill_hub/other/dist_channel/list', 'dist_channel/index', 'agent_skill_hub_dist_channel:list', 2, 1, 1, 0);
SET @menu_dist_channel = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_dist_channel, '新增', NULL, NULL, 'agent_skill_hub_dist_channel:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_dist_channel, '修改', NULL, NULL, 'agent_skill_hub_dist_channel:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_dist_channel, '删除', NULL, NULL, 'agent_skill_hub_dist_channel:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_dist_channel, 0);

-- AI Agent 技能管理平台 / 其他 / 调用记录（call_record）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '调用记录', '/agent_skill_hub/other/call_record/list', 'call_record/index', 'agent_skill_hub_call_record:list', 2, 1, 1, 0);
SET @menu_call_record = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_call_record, '新增', NULL, NULL, 'agent_skill_hub_call_record:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_call_record, '修改', NULL, NULL, 'agent_skill_hub_call_record:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_call_record, '删除', NULL, NULL, 'agent_skill_hub_call_record:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_call_record, 0);

-- AI Agent 技能管理平台 / 其他 / 调用统计（call_stat）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '调用统计', '/agent_skill_hub/other/call_stat/list', 'call_stat/index', 'agent_skill_hub_call_stat:list', 2, 1, 1, 0);
SET @menu_call_stat = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_call_stat, '新增', NULL, NULL, 'agent_skill_hub_call_stat:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_call_stat, '修改', NULL, NULL, 'agent_skill_hub_call_stat:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_call_stat, '删除', NULL, NULL, 'agent_skill_hub_call_stat:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_call_stat, 0);

-- AI Agent 技能管理平台 / 其他 / 调用异常（call_error）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '调用异常', '/agent_skill_hub/other/call_error/list', 'call_error/index', 'agent_skill_hub_call_error:list', 2, 1, 1, 0);
SET @menu_call_error = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_call_error, '新增', NULL, NULL, 'agent_skill_hub_call_error:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_call_error, '修改', NULL, NULL, 'agent_skill_hub_call_error:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_call_error, '删除', NULL, NULL, 'agent_skill_hub_call_error:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_call_error, 0);

-- AI Agent 技能管理平台 / 其他 / 告警规则（alert_rule）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '告警规则', '/agent_skill_hub/other/alert_rule/list', 'alert_rule/index', 'agent_skill_hub_alert_rule:list', 2, 1, 1, 0);
SET @menu_alert_rule = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_alert_rule, '新增', NULL, NULL, 'agent_skill_hub_alert_rule:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_alert_rule, '修改', NULL, NULL, 'agent_skill_hub_alert_rule:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_alert_rule, '删除', NULL, NULL, 'agent_skill_hub_alert_rule:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_alert_rule, 0);

-- AI Agent 技能管理平台 / 其他 / 审核提交（review_submission）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '审核提交', '/agent_skill_hub/other/review_submission/list', 'review_submission/index', 'agent_skill_hub_review_submission:list', 2, 1, 1, 0);
SET @menu_review_submission = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_review_submission, '新增', NULL, NULL, 'agent_skill_hub_review_submission:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_review_submission, '修改', NULL, NULL, 'agent_skill_hub_review_submission:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_review_submission, '删除', NULL, NULL, 'agent_skill_hub_review_submission:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_review_submission, 0);

-- AI Agent 技能管理平台 / 其他 / 审核记录（review_record）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '审核记录', '/agent_skill_hub/other/review_record/list', 'review_record/index', 'agent_skill_hub_review_record:list', 2, 1, 1, 0);
SET @menu_review_record = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_review_record, '新增', NULL, NULL, 'agent_skill_hub_review_record:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_review_record, '修改', NULL, NULL, 'agent_skill_hub_review_record:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_review_record, '删除', NULL, NULL, 'agent_skill_hub_review_record:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_review_record, 0);

-- AI Agent 技能管理平台 / 其他 / 合规检查（risk_check）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '合规检查', '/agent_skill_hub/other/risk_check/list', 'risk_check/index', 'agent_skill_hub_risk_check:list', 2, 1, 1, 0);
SET @menu_risk_check = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_risk_check, '新增', NULL, NULL, 'agent_skill_hub_risk_check:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_risk_check, '修改', NULL, NULL, 'agent_skill_hub_risk_check:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_risk_check, '删除', NULL, NULL, 'agent_skill_hub_risk_check:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_risk_check, 0);

-- AI Agent 技能管理平台 / 其他 / 技能分类（skill_category）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '技能分类', '/agent_skill_hub/other/skill_category/list', 'skill_category/index', 'agent_skill_hub_skill_category:list', 2, 1, 1, 0);
SET @menu_skill_category = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_skill_category, '新增', NULL, NULL, 'agent_skill_hub_skill_category:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_skill_category, '修改', NULL, NULL, 'agent_skill_hub_skill_category:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_skill_category, '删除', NULL, NULL, 'agent_skill_hub_skill_category:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_skill_category, 0);

-- AI Agent 技能管理平台 / 其他 / 技能标签（skill_tag）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '技能标签', '/agent_skill_hub/other/skill_tag/list', 'skill_tag/index', 'agent_skill_hub_skill_tag:list', 2, 1, 1, 0);
SET @menu_skill_tag = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_skill_tag, '新增', NULL, NULL, 'agent_skill_hub_skill_tag:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_skill_tag, '修改', NULL, NULL, 'agent_skill_hub_skill_tag:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_skill_tag, '删除', NULL, NULL, 'agent_skill_hub_skill_tag:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_skill_tag, 0);

-- AI Agent 技能管理平台 / 其他 / 标签关联（skill_tag_rel）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '标签关联', '/agent_skill_hub/other/skill_tag_rel/list', 'skill_tag_rel/index', 'agent_skill_hub_skill_tag_rel:list', 2, 1, 1, 0);
SET @menu_skill_tag_rel = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_skill_tag_rel, '新增', NULL, NULL, 'agent_skill_hub_skill_tag_rel:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_skill_tag_rel, '修改', NULL, NULL, 'agent_skill_hub_skill_tag_rel:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_skill_tag_rel, '删除', NULL, NULL, 'agent_skill_hub_skill_tag_rel:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_skill_tag_rel, 0);

-- AI Agent 技能管理平台 / 其他 / 技能文档（doc_article）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '技能文档', '/agent_skill_hub/other/doc_article/list', 'doc_article/index', 'agent_skill_hub_doc_article:list', 2, 1, 1, 0);
SET @menu_doc_article = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_doc_article, '新增', NULL, NULL, 'agent_skill_hub_doc_article:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_doc_article, '修改', NULL, NULL, 'agent_skill_hub_doc_article:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_doc_article, '删除', NULL, NULL, 'agent_skill_hub_doc_article:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_doc_article, 0);

-- AI Agent 技能管理平台 / 其他 / 使用示例（doc_example）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '使用示例', '/agent_skill_hub/other/doc_example/list', 'doc_example/index', 'agent_skill_hub_doc_example:list', 2, 1, 1, 0);
SET @menu_doc_example = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_doc_example, '新增', NULL, NULL, 'agent_skill_hub_doc_example:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_doc_example, '修改', NULL, NULL, 'agent_skill_hub_doc_example:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_doc_example, '删除', NULL, NULL, 'agent_skill_hub_doc_example:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_doc_example, 0);

-- AI Agent 技能管理平台 / 其他 / 常见问题（doc_faq）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '常见问题', '/agent_skill_hub/other/doc_faq/list', 'doc_faq/index', 'agent_skill_hub_doc_faq:list', 2, 1, 1, 0);
SET @menu_doc_faq = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_doc_faq, '新增', NULL, NULL, 'agent_skill_hub_doc_faq:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_doc_faq, '修改', NULL, NULL, 'agent_skill_hub_doc_faq:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_doc_faq, '删除', NULL, NULL, 'agent_skill_hub_doc_faq:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_doc_faq, 0);

-- AI Agent 技能管理平台 / 其他 / 每日指标（metric_daily）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '每日指标', '/agent_skill_hub/other/metric_daily/list', 'metric_daily/index', 'agent_skill_hub_metric_daily:list', 2, 1, 1, 0);
SET @menu_metric_daily = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_metric_daily, '新增', NULL, NULL, 'agent_skill_hub_metric_daily:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_metric_daily, '修改', NULL, NULL, 'agent_skill_hub_metric_daily:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_metric_daily, '删除', NULL, NULL, 'agent_skill_hub_metric_daily:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_metric_daily, 0);

-- AI Agent 技能管理平台 / 其他 / 榜单排名（rank_board）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '榜单排名', '/agent_skill_hub/other/rank_board/list', 'rank_board/index', 'agent_skill_hub_rank_board:list', 2, 1, 1, 0);
SET @menu_rank_board = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_rank_board, '新增', NULL, NULL, 'agent_skill_hub_rank_board:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_rank_board, '修改', NULL, NULL, 'agent_skill_hub_rank_board:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_rank_board, '删除', NULL, NULL, 'agent_skill_hub_rank_board:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_rank_board, 0);

-- AI Agent 技能管理平台 / 其他 / 技能收藏（skill_favorite）
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@dir_grp_other, '技能收藏', '/agent_skill_hub/other/skill_favorite/list', 'skill_favorite/index', 'agent_skill_hub_skill_favorite:list', 2, 1, 1, 0);
SET @menu_skill_favorite = LAST_INSERT_ID();
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_skill_favorite, '新增', NULL, NULL, 'agent_skill_hub_skill_favorite:add', 3, 1, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_skill_favorite, '修改', NULL, NULL, 'agent_skill_hub_skill_favorite:edit', 3, 2, 1, 0);
INSERT INTO sys_menu (parent_id, name, path, component, perms, type, sort, status, deleted)
VALUES (@menu_skill_favorite, '删除', NULL, NULL, 'agent_skill_hub_skill_favorite:remove', 3, 3, 1, 0);
INSERT INTO sys_role_menu (role_id, menu_id, deleted) VALUES (1, @menu_skill_favorite, 0);

COMMIT;
