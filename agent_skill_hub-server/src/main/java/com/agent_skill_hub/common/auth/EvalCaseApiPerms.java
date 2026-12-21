package com.agent_skill_hub.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * EvalCase 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_skill_hub_eval_case:*）。
 */
@Component
public class EvalCaseApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /eval_case/page", "agent_skill_hub_eval_case:list");
        m.put("GET /eval_case/tree", "agent_skill_hub_eval_case:list");
        m.put("GET /eval_case/options", "agent_skill_hub_eval_case:list");
        m.put("GET /eval_case/bind-values", "agent_skill_hub_eval_case:list");
        m.put("GET /eval_case/{id}", "agent_skill_hub_eval_case:list");
        m.put("GET /eval_case/{id}/with-children", "agent_skill_hub_eval_case:list");
        m.put("POST /eval_case/export", "agent_skill_hub_eval_case:list");
        m.put("GET /eval_case/import-template", "agent_skill_hub_eval_case:list");
        m.put("GET /eval_case/import/failed", "agent_skill_hub_eval_case:list");
        m.put("POST /eval_case", "agent_skill_hub_eval_case:add");
        m.put("PUT /eval_case", "agent_skill_hub_eval_case:edit");
        m.put("POST /eval_case/import", "agent_skill_hub_eval_case:add");
        m.put("POST /eval_case/save-with-children", "agent_skill_hub_eval_case:edit");
        m.put("DELETE /eval_case/{id}", "agent_skill_hub_eval_case:remove");
        return m;
    }
}
