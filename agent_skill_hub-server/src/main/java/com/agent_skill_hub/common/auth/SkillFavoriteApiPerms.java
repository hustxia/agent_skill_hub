package com.agent_skill_hub.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SkillFavorite 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_skill_hub_skill_favorite:*）。
 */
@Component
public class SkillFavoriteApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /skill_favorite/page", "agent_skill_hub_skill_favorite:list");
        m.put("GET /skill_favorite/tree", "agent_skill_hub_skill_favorite:list");
        m.put("GET /skill_favorite/options", "agent_skill_hub_skill_favorite:list");
        m.put("GET /skill_favorite/bind-values", "agent_skill_hub_skill_favorite:list");
        m.put("GET /skill_favorite/{id}", "agent_skill_hub_skill_favorite:list");
        m.put("GET /skill_favorite/{id}/with-children", "agent_skill_hub_skill_favorite:list");
        m.put("POST /skill_favorite/export", "agent_skill_hub_skill_favorite:list");
        m.put("GET /skill_favorite/import-template", "agent_skill_hub_skill_favorite:list");
        m.put("GET /skill_favorite/import/failed", "agent_skill_hub_skill_favorite:list");
        m.put("POST /skill_favorite", "agent_skill_hub_skill_favorite:add");
        m.put("PUT /skill_favorite", "agent_skill_hub_skill_favorite:edit");
        m.put("POST /skill_favorite/import", "agent_skill_hub_skill_favorite:add");
        m.put("POST /skill_favorite/save-with-children", "agent_skill_hub_skill_favorite:edit");
        m.put("DELETE /skill_favorite/{id}", "agent_skill_hub_skill_favorite:remove");
        return m;
    }
}
