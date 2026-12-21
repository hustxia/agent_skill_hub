package com.agent_skill_hub.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * PromptTemplate 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_skill_hub_prompt_template:*）。
 */
@Component
public class PromptTemplateApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /prompt_template/page", "agent_skill_hub_prompt_template:list");
        m.put("GET /prompt_template/tree", "agent_skill_hub_prompt_template:list");
        m.put("GET /prompt_template/options", "agent_skill_hub_prompt_template:list");
        m.put("GET /prompt_template/bind-values", "agent_skill_hub_prompt_template:list");
        m.put("GET /prompt_template/{id}", "agent_skill_hub_prompt_template:list");
        m.put("GET /prompt_template/{id}/with-children", "agent_skill_hub_prompt_template:list");
        m.put("POST /prompt_template/export", "agent_skill_hub_prompt_template:list");
        m.put("GET /prompt_template/import-template", "agent_skill_hub_prompt_template:list");
        m.put("GET /prompt_template/import/failed", "agent_skill_hub_prompt_template:list");
        m.put("POST /prompt_template", "agent_skill_hub_prompt_template:add");
        m.put("PUT /prompt_template", "agent_skill_hub_prompt_template:edit");
        m.put("POST /prompt_template/import", "agent_skill_hub_prompt_template:add");
        m.put("POST /prompt_template/save-with-children", "agent_skill_hub_prompt_template:edit");
        m.put("DELETE /prompt_template/{id}", "agent_skill_hub_prompt_template:remove");
        return m;
    }
}
