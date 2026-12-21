package com.agent_skill_hub.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * AgentModel 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_skill_hub_agent_model:*）。
 */
@Component
public class AgentModelApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /agent_model/page", "agent_skill_hub_agent_model:list");
        m.put("GET /agent_model/tree", "agent_skill_hub_agent_model:list");
        m.put("GET /agent_model/options", "agent_skill_hub_agent_model:list");
        m.put("GET /agent_model/bind-values", "agent_skill_hub_agent_model:list");
        m.put("GET /agent_model/{id}", "agent_skill_hub_agent_model:list");
        m.put("GET /agent_model/{id}/with-children", "agent_skill_hub_agent_model:list");
        m.put("POST /agent_model/export", "agent_skill_hub_agent_model:list");
        m.put("GET /agent_model/import-template", "agent_skill_hub_agent_model:list");
        m.put("GET /agent_model/import/failed", "agent_skill_hub_agent_model:list");
        m.put("POST /agent_model", "agent_skill_hub_agent_model:add");
        m.put("PUT /agent_model", "agent_skill_hub_agent_model:edit");
        m.put("POST /agent_model/import", "agent_skill_hub_agent_model:add");
        m.put("POST /agent_model/save-with-children", "agent_skill_hub_agent_model:edit");
        m.put("DELETE /agent_model/{id}", "agent_skill_hub_agent_model:remove");
        return m;
    }
}
