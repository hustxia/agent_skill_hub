package com.agent_skill_hub.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SkillDependency 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_skill_hub_skill_dependency:*）。
 */
@Component
public class SkillDependencyApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /skill_dependency/page", "agent_skill_hub_skill_dependency:list");
        m.put("GET /skill_dependency/tree", "agent_skill_hub_skill_dependency:list");
        m.put("GET /skill_dependency/options", "agent_skill_hub_skill_dependency:list");
        m.put("GET /skill_dependency/bind-values", "agent_skill_hub_skill_dependency:list");
        m.put("GET /skill_dependency/{id}", "agent_skill_hub_skill_dependency:list");
        m.put("GET /skill_dependency/{id}/with-children", "agent_skill_hub_skill_dependency:list");
        m.put("POST /skill_dependency/export", "agent_skill_hub_skill_dependency:list");
        m.put("GET /skill_dependency/import-template", "agent_skill_hub_skill_dependency:list");
        m.put("GET /skill_dependency/import/failed", "agent_skill_hub_skill_dependency:list");
        m.put("POST /skill_dependency", "agent_skill_hub_skill_dependency:add");
        m.put("PUT /skill_dependency", "agent_skill_hub_skill_dependency:edit");
        m.put("POST /skill_dependency/import", "agent_skill_hub_skill_dependency:add");
        m.put("POST /skill_dependency/save-with-children", "agent_skill_hub_skill_dependency:edit");
        m.put("DELETE /skill_dependency/{id}", "agent_skill_hub_skill_dependency:remove");
        return m;
    }
}
