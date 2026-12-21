package com.agent_skill_hub.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SkillCategory 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_skill_hub_skill_category:*）。
 */
@Component
public class SkillCategoryApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /skill_category/page", "agent_skill_hub_skill_category:list");
        m.put("GET /skill_category/tree", "agent_skill_hub_skill_category:list");
        m.put("GET /skill_category/options", "agent_skill_hub_skill_category:list");
        m.put("GET /skill_category/bind-values", "agent_skill_hub_skill_category:list");
        m.put("GET /skill_category/{id}", "agent_skill_hub_skill_category:list");
        m.put("GET /skill_category/{id}/with-children", "agent_skill_hub_skill_category:list");
        m.put("POST /skill_category/export", "agent_skill_hub_skill_category:list");
        m.put("GET /skill_category/import-template", "agent_skill_hub_skill_category:list");
        m.put("GET /skill_category/import/failed", "agent_skill_hub_skill_category:list");
        m.put("POST /skill_category", "agent_skill_hub_skill_category:add");
        m.put("PUT /skill_category", "agent_skill_hub_skill_category:edit");
        m.put("POST /skill_category/import", "agent_skill_hub_skill_category:add");
        m.put("POST /skill_category/save-with-children", "agent_skill_hub_skill_category:edit");
        m.put("DELETE /skill_category/{id}", "agent_skill_hub_skill_category:remove");
        return m;
    }
}
