package com.agent_skill_hub.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * AgentChannel 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_skill_hub_agent_channel:*）。
 */
@Component
public class AgentChannelApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /agent_channel/page", "agent_skill_hub_agent_channel:list");
        m.put("GET /agent_channel/tree", "agent_skill_hub_agent_channel:list");
        m.put("GET /agent_channel/options", "agent_skill_hub_agent_channel:list");
        m.put("GET /agent_channel/bind-values", "agent_skill_hub_agent_channel:list");
        m.put("GET /agent_channel/{id}", "agent_skill_hub_agent_channel:list");
        m.put("GET /agent_channel/{id}/with-children", "agent_skill_hub_agent_channel:list");
        m.put("POST /agent_channel/export", "agent_skill_hub_agent_channel:list");
        m.put("GET /agent_channel/import-template", "agent_skill_hub_agent_channel:list");
        m.put("GET /agent_channel/import/failed", "agent_skill_hub_agent_channel:list");
        m.put("POST /agent_channel", "agent_skill_hub_agent_channel:add");
        m.put("PUT /agent_channel", "agent_skill_hub_agent_channel:edit");
        m.put("POST /agent_channel/import", "agent_skill_hub_agent_channel:add");
        m.put("POST /agent_channel/save-with-children", "agent_skill_hub_agent_channel:edit");
        m.put("DELETE /agent_channel/{id}", "agent_skill_hub_agent_channel:remove");
        return m;
    }
}
