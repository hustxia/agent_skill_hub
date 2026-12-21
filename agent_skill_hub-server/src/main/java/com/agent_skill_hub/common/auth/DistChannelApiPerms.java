package com.agent_skill_hub.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * DistChannel 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_skill_hub_dist_channel:*）。
 */
@Component
public class DistChannelApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /dist_channel/page", "agent_skill_hub_dist_channel:list");
        m.put("GET /dist_channel/tree", "agent_skill_hub_dist_channel:list");
        m.put("GET /dist_channel/options", "agent_skill_hub_dist_channel:list");
        m.put("GET /dist_channel/bind-values", "agent_skill_hub_dist_channel:list");
        m.put("GET /dist_channel/{id}", "agent_skill_hub_dist_channel:list");
        m.put("GET /dist_channel/{id}/with-children", "agent_skill_hub_dist_channel:list");
        m.put("POST /dist_channel/export", "agent_skill_hub_dist_channel:list");
        m.put("GET /dist_channel/import-template", "agent_skill_hub_dist_channel:list");
        m.put("GET /dist_channel/import/failed", "agent_skill_hub_dist_channel:list");
        m.put("POST /dist_channel", "agent_skill_hub_dist_channel:add");
        m.put("PUT /dist_channel", "agent_skill_hub_dist_channel:edit");
        m.put("POST /dist_channel/import", "agent_skill_hub_dist_channel:add");
        m.put("POST /dist_channel/save-with-children", "agent_skill_hub_dist_channel:edit");
        m.put("DELETE /dist_channel/{id}", "agent_skill_hub_dist_channel:remove");
        return m;
    }
}
