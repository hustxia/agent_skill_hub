package com.agent_skill_hub.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * PromptVersion 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_skill_hub_prompt_version:*）。
 */
@Component
public class PromptVersionApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /prompt_version/page", "agent_skill_hub_prompt_version:list");
        m.put("GET /prompt_version/tree", "agent_skill_hub_prompt_version:list");
        m.put("GET /prompt_version/options", "agent_skill_hub_prompt_version:list");
        m.put("GET /prompt_version/bind-values", "agent_skill_hub_prompt_version:list");
        m.put("GET /prompt_version/{id}", "agent_skill_hub_prompt_version:list");
        m.put("GET /prompt_version/{id}/with-children", "agent_skill_hub_prompt_version:list");
        m.put("POST /prompt_version/export", "agent_skill_hub_prompt_version:list");
        m.put("GET /prompt_version/import-template", "agent_skill_hub_prompt_version:list");
        m.put("GET /prompt_version/import/failed", "agent_skill_hub_prompt_version:list");
        m.put("POST /prompt_version", "agent_skill_hub_prompt_version:add");
        m.put("PUT /prompt_version", "agent_skill_hub_prompt_version:edit");
        m.put("POST /prompt_version/import", "agent_skill_hub_prompt_version:add");
        m.put("POST /prompt_version/save-with-children", "agent_skill_hub_prompt_version:edit");
        m.put("DELETE /prompt_version/{id}", "agent_skill_hub_prompt_version:remove");
        return m;
    }
}
