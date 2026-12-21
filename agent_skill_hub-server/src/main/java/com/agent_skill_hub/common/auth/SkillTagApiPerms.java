package com.agent_skill_hub.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SkillTag 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_skill_hub_skill_tag:*）。
 */
@Component
public class SkillTagApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /skill_tag/page", "agent_skill_hub_skill_tag:list");
        m.put("GET /skill_tag/tree", "agent_skill_hub_skill_tag:list");
        m.put("GET /skill_tag/options", "agent_skill_hub_skill_tag:list");
        m.put("GET /skill_tag/bind-values", "agent_skill_hub_skill_tag:list");
        m.put("GET /skill_tag/{id}", "agent_skill_hub_skill_tag:list");
        m.put("GET /skill_tag/{id}/with-children", "agent_skill_hub_skill_tag:list");
        m.put("POST /skill_tag/export", "agent_skill_hub_skill_tag:list");
        m.put("GET /skill_tag/import-template", "agent_skill_hub_skill_tag:list");
        m.put("GET /skill_tag/import/failed", "agent_skill_hub_skill_tag:list");
        m.put("POST /skill_tag", "agent_skill_hub_skill_tag:add");
        m.put("PUT /skill_tag", "agent_skill_hub_skill_tag:edit");
        m.put("POST /skill_tag/import", "agent_skill_hub_skill_tag:add");
        m.put("POST /skill_tag/save-with-children", "agent_skill_hub_skill_tag:edit");
        m.put("DELETE /skill_tag/{id}", "agent_skill_hub_skill_tag:remove");
        return m;
    }
}
