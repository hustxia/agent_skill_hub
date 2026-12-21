package com.agent_skill_hub.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * AgentProfile 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_skill_hub_agent_profile:*）。
 */
@Component
public class AgentProfileApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /agent_profile/page", "agent_skill_hub_agent_profile:list");
        m.put("GET /agent_profile/tree", "agent_skill_hub_agent_profile:list");
        m.put("GET /agent_profile/options", "agent_skill_hub_agent_profile:list");
        m.put("GET /agent_profile/bind-values", "agent_skill_hub_agent_profile:list");
        m.put("GET /agent_profile/{id}", "agent_skill_hub_agent_profile:list");
        m.put("GET /agent_profile/{id}/with-children", "agent_skill_hub_agent_profile:list");
        m.put("POST /agent_profile/export", "agent_skill_hub_agent_profile:list");
        m.put("GET /agent_profile/import-template", "agent_skill_hub_agent_profile:list");
        m.put("GET /agent_profile/import/failed", "agent_skill_hub_agent_profile:list");
        m.put("POST /agent_profile", "agent_skill_hub_agent_profile:add");
        m.put("PUT /agent_profile", "agent_skill_hub_agent_profile:edit");
        m.put("POST /agent_profile/import", "agent_skill_hub_agent_profile:add");
        m.put("POST /agent_profile/save-with-children", "agent_skill_hub_agent_profile:edit");
        m.put("DELETE /agent_profile/{id}", "agent_skill_hub_agent_profile:remove");
        return m;
    }
}
