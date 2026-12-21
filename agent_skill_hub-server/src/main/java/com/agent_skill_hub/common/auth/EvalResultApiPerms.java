package com.agent_skill_hub.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * EvalResult 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_skill_hub_eval_result:*）。
 */
@Component
public class EvalResultApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /eval_result/page", "agent_skill_hub_eval_result:list");
        m.put("GET /eval_result/tree", "agent_skill_hub_eval_result:list");
        m.put("GET /eval_result/options", "agent_skill_hub_eval_result:list");
        m.put("GET /eval_result/bind-values", "agent_skill_hub_eval_result:list");
        m.put("GET /eval_result/{id}", "agent_skill_hub_eval_result:list");
        m.put("GET /eval_result/{id}/with-children", "agent_skill_hub_eval_result:list");
        m.put("POST /eval_result/export", "agent_skill_hub_eval_result:list");
        m.put("GET /eval_result/import-template", "agent_skill_hub_eval_result:list");
        m.put("GET /eval_result/import/failed", "agent_skill_hub_eval_result:list");
        m.put("POST /eval_result", "agent_skill_hub_eval_result:add");
        m.put("PUT /eval_result", "agent_skill_hub_eval_result:edit");
        m.put("POST /eval_result/import", "agent_skill_hub_eval_result:add");
        m.put("POST /eval_result/save-with-children", "agent_skill_hub_eval_result:edit");
        m.put("DELETE /eval_result/{id}", "agent_skill_hub_eval_result:remove");
        return m;
    }
}
