package com.agent_skill_hub.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * PromptVariable 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_skill_hub_prompt_variable:*）。
 */
@Component
public class PromptVariableApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /prompt_variable/page", "agent_skill_hub_prompt_variable:list");
        m.put("GET /prompt_variable/tree", "agent_skill_hub_prompt_variable:list");
        m.put("GET /prompt_variable/options", "agent_skill_hub_prompt_variable:list");
        m.put("GET /prompt_variable/bind-values", "agent_skill_hub_prompt_variable:list");
        m.put("GET /prompt_variable/{id}", "agent_skill_hub_prompt_variable:list");
        m.put("GET /prompt_variable/{id}/with-children", "agent_skill_hub_prompt_variable:list");
        m.put("POST /prompt_variable/export", "agent_skill_hub_prompt_variable:list");
        m.put("GET /prompt_variable/import-template", "agent_skill_hub_prompt_variable:list");
        m.put("GET /prompt_variable/import/failed", "agent_skill_hub_prompt_variable:list");
        m.put("POST /prompt_variable", "agent_skill_hub_prompt_variable:add");
        m.put("PUT /prompt_variable", "agent_skill_hub_prompt_variable:edit");
        m.put("POST /prompt_variable/import", "agent_skill_hub_prompt_variable:add");
        m.put("POST /prompt_variable/save-with-children", "agent_skill_hub_prompt_variable:edit");
        m.put("DELETE /prompt_variable/{id}", "agent_skill_hub_prompt_variable:remove");
        return m;
    }
}
