package com.agent_skill_hub.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * EvalTask 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_skill_hub_eval_task:*）。
 */
@Component
public class EvalTaskApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /eval_task/page", "agent_skill_hub_eval_task:list");
        m.put("GET /eval_task/tree", "agent_skill_hub_eval_task:list");
        m.put("GET /eval_task/options", "agent_skill_hub_eval_task:list");
        m.put("GET /eval_task/bind-values", "agent_skill_hub_eval_task:list");
        m.put("GET /eval_task/{id}", "agent_skill_hub_eval_task:list");
        m.put("GET /eval_task/{id}/with-children", "agent_skill_hub_eval_task:list");
        m.put("POST /eval_task/export", "agent_skill_hub_eval_task:list");
        m.put("GET /eval_task/import-template", "agent_skill_hub_eval_task:list");
        m.put("GET /eval_task/import/failed", "agent_skill_hub_eval_task:list");
        m.put("POST /eval_task", "agent_skill_hub_eval_task:add");
        m.put("PUT /eval_task", "agent_skill_hub_eval_task:edit");
        m.put("POST /eval_task/import", "agent_skill_hub_eval_task:add");
        m.put("POST /eval_task/save-with-children", "agent_skill_hub_eval_task:edit");
        m.put("DELETE /eval_task/{id}", "agent_skill_hub_eval_task:remove");
        return m;
    }
}
