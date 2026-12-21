package com.agent_skill_hub.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SkillVersion 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_skill_hub_skill_version:*）。
 */
@Component
public class SkillVersionApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /skill_version/page", "agent_skill_hub_skill_version:list");
        m.put("GET /skill_version/tree", "agent_skill_hub_skill_version:list");
        m.put("GET /skill_version/options", "agent_skill_hub_skill_version:list");
        m.put("GET /skill_version/bind-values", "agent_skill_hub_skill_version:list");
        m.put("GET /skill_version/{id}", "agent_skill_hub_skill_version:list");
        m.put("GET /skill_version/{id}/with-children", "agent_skill_hub_skill_version:list");
        m.put("POST /skill_version/export", "agent_skill_hub_skill_version:list");
        m.put("GET /skill_version/import-template", "agent_skill_hub_skill_version:list");
        m.put("GET /skill_version/import/failed", "agent_skill_hub_skill_version:list");
        m.put("POST /skill_version", "agent_skill_hub_skill_version:add");
        m.put("PUT /skill_version", "agent_skill_hub_skill_version:edit");
        m.put("POST /skill_version/import", "agent_skill_hub_skill_version:add");
        m.put("POST /skill_version/save-with-children", "agent_skill_hub_skill_version:edit");
        m.put("DELETE /skill_version/{id}", "agent_skill_hub_skill_version:remove");
        return m;
    }
}
