package com.agent_skill_hub.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * FlowNode 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_skill_hub_flow_node:*）。
 */
@Component
public class FlowNodeApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /flow_node/page", "agent_skill_hub_flow_node:list");
        m.put("GET /flow_node/tree", "agent_skill_hub_flow_node:list");
        m.put("GET /flow_node/options", "agent_skill_hub_flow_node:list");
        m.put("GET /flow_node/bind-values", "agent_skill_hub_flow_node:list");
        m.put("GET /flow_node/{id}", "agent_skill_hub_flow_node:list");
        m.put("GET /flow_node/{id}/with-children", "agent_skill_hub_flow_node:list");
        m.put("POST /flow_node/export", "agent_skill_hub_flow_node:list");
        m.put("GET /flow_node/import-template", "agent_skill_hub_flow_node:list");
        m.put("GET /flow_node/import/failed", "agent_skill_hub_flow_node:list");
        m.put("POST /flow_node", "agent_skill_hub_flow_node:add");
        m.put("PUT /flow_node", "agent_skill_hub_flow_node:edit");
        m.put("POST /flow_node/import", "agent_skill_hub_flow_node:add");
        m.put("POST /flow_node/save-with-children", "agent_skill_hub_flow_node:edit");
        m.put("DELETE /flow_node/{id}", "agent_skill_hub_flow_node:remove");
        return m;
    }
}
