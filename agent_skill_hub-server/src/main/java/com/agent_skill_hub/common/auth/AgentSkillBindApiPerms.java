package com.agent_skill_hub.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * AgentSkillBind 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_skill_hub_agent_skill_bind:*）。
 */
@Component
public class AgentSkillBindApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /agent_skill_bind/page", "agent_skill_hub_agent_skill_bind:list");
        m.put("GET /agent_skill_bind/tree", "agent_skill_hub_agent_skill_bind:list");
        m.put("GET /agent_skill_bind/options", "agent_skill_hub_agent_skill_bind:list");
        m.put("GET /agent_skill_bind/bind-values", "agent_skill_hub_agent_skill_bind:list");
        m.put("GET /agent_skill_bind/{id}", "agent_skill_hub_agent_skill_bind:list");
        m.put("GET /agent_skill_bind/{id}/with-children", "agent_skill_hub_agent_skill_bind:list");
        m.put("POST /agent_skill_bind/export", "agent_skill_hub_agent_skill_bind:list");
        m.put("GET /agent_skill_bind/import-template", "agent_skill_hub_agent_skill_bind:list");
        m.put("GET /agent_skill_bind/import/failed", "agent_skill_hub_agent_skill_bind:list");
        m.put("POST /agent_skill_bind", "agent_skill_hub_agent_skill_bind:add");
        m.put("PUT /agent_skill_bind", "agent_skill_hub_agent_skill_bind:edit");
        m.put("POST /agent_skill_bind/import", "agent_skill_hub_agent_skill_bind:add");
        m.put("POST /agent_skill_bind/save-with-children", "agent_skill_hub_agent_skill_bind:edit");
        m.put("DELETE /agent_skill_bind/{id}", "agent_skill_hub_agent_skill_bind:remove");
        return m;
    }
}
