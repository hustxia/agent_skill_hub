package com.agent_skill_hub.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * FlowDefinition 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_skill_hub_flow_definition:*）。
 */
@Component
public class FlowDefinitionApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /flow_definition/page", "agent_skill_hub_flow_definition:list");
        m.put("GET /flow_definition/tree", "agent_skill_hub_flow_definition:list");
        m.put("GET /flow_definition/options", "agent_skill_hub_flow_definition:list");
        m.put("GET /flow_definition/bind-values", "agent_skill_hub_flow_definition:list");
        m.put("GET /flow_definition/{id}", "agent_skill_hub_flow_definition:list");
        m.put("GET /flow_definition/{id}/with-children", "agent_skill_hub_flow_definition:list");
        m.put("POST /flow_definition/export", "agent_skill_hub_flow_definition:list");
        m.put("GET /flow_definition/import-template", "agent_skill_hub_flow_definition:list");
        m.put("GET /flow_definition/import/failed", "agent_skill_hub_flow_definition:list");
        m.put("POST /flow_definition", "agent_skill_hub_flow_definition:add");
        m.put("PUT /flow_definition", "agent_skill_hub_flow_definition:edit");
        m.put("POST /flow_definition/import", "agent_skill_hub_flow_definition:add");
        m.put("POST /flow_definition/save-with-children", "agent_skill_hub_flow_definition:edit");
        m.put("DELETE /flow_definition/{id}", "agent_skill_hub_flow_definition:remove");
        return m;
    }
}
