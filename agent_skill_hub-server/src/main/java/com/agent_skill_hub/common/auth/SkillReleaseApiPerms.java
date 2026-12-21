package com.agent_skill_hub.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SkillRelease 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_skill_hub_skill_release:*）。
 */
@Component
public class SkillReleaseApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /skill_release/page", "agent_skill_hub_skill_release:list");
        m.put("GET /skill_release/tree", "agent_skill_hub_skill_release:list");
        m.put("GET /skill_release/options", "agent_skill_hub_skill_release:list");
        m.put("GET /skill_release/bind-values", "agent_skill_hub_skill_release:list");
        m.put("GET /skill_release/{id}", "agent_skill_hub_skill_release:list");
        m.put("GET /skill_release/{id}/with-children", "agent_skill_hub_skill_release:list");
        m.put("POST /skill_release/export", "agent_skill_hub_skill_release:list");
        m.put("GET /skill_release/import-template", "agent_skill_hub_skill_release:list");
        m.put("GET /skill_release/import/failed", "agent_skill_hub_skill_release:list");
        m.put("POST /skill_release", "agent_skill_hub_skill_release:add");
        m.put("PUT /skill_release", "agent_skill_hub_skill_release:edit");
        m.put("POST /skill_release/import", "agent_skill_hub_skill_release:add");
        m.put("POST /skill_release/save-with-children", "agent_skill_hub_skill_release:edit");
        m.put("DELETE /skill_release/{id}", "agent_skill_hub_skill_release:remove");
        return m;
    }
}
