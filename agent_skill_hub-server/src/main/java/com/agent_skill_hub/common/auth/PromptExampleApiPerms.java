package com.agent_skill_hub.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * PromptExample 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_skill_hub_prompt_example:*）。
 */
@Component
public class PromptExampleApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /prompt_example/page", "agent_skill_hub_prompt_example:list");
        m.put("GET /prompt_example/tree", "agent_skill_hub_prompt_example:list");
        m.put("GET /prompt_example/options", "agent_skill_hub_prompt_example:list");
        m.put("GET /prompt_example/bind-values", "agent_skill_hub_prompt_example:list");
        m.put("GET /prompt_example/{id}", "agent_skill_hub_prompt_example:list");
        m.put("GET /prompt_example/{id}/with-children", "agent_skill_hub_prompt_example:list");
        m.put("POST /prompt_example/export", "agent_skill_hub_prompt_example:list");
        m.put("GET /prompt_example/import-template", "agent_skill_hub_prompt_example:list");
        m.put("GET /prompt_example/import/failed", "agent_skill_hub_prompt_example:list");
        m.put("POST /prompt_example", "agent_skill_hub_prompt_example:add");
        m.put("PUT /prompt_example", "agent_skill_hub_prompt_example:edit");
        m.put("POST /prompt_example/import", "agent_skill_hub_prompt_example:add");
        m.put("POST /prompt_example/save-with-children", "agent_skill_hub_prompt_example:edit");
        m.put("DELETE /prompt_example/{id}", "agent_skill_hub_prompt_example:remove");
        return m;
    }
}
