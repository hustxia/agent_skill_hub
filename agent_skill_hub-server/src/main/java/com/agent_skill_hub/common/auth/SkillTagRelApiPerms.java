package com.agent_skill_hub.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SkillTagRel 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_skill_hub_skill_tag_rel:*）。
 */
@Component
public class SkillTagRelApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /skill_tag_rel/page", "agent_skill_hub_skill_tag_rel:list");
        m.put("GET /skill_tag_rel/tree", "agent_skill_hub_skill_tag_rel:list");
        m.put("GET /skill_tag_rel/options", "agent_skill_hub_skill_tag_rel:list");
        m.put("GET /skill_tag_rel/bind-values", "agent_skill_hub_skill_tag_rel:list");
        m.put("GET /skill_tag_rel/{id}", "agent_skill_hub_skill_tag_rel:list");
        m.put("GET /skill_tag_rel/{id}/with-children", "agent_skill_hub_skill_tag_rel:list");
        m.put("POST /skill_tag_rel/export", "agent_skill_hub_skill_tag_rel:list");
        m.put("GET /skill_tag_rel/import-template", "agent_skill_hub_skill_tag_rel:list");
        m.put("GET /skill_tag_rel/import/failed", "agent_skill_hub_skill_tag_rel:list");
        m.put("POST /skill_tag_rel", "agent_skill_hub_skill_tag_rel:add");
        m.put("PUT /skill_tag_rel", "agent_skill_hub_skill_tag_rel:edit");
        m.put("POST /skill_tag_rel/import", "agent_skill_hub_skill_tag_rel:add");
        m.put("POST /skill_tag_rel/save-with-children", "agent_skill_hub_skill_tag_rel:edit");
        m.put("DELETE /skill_tag_rel/{id}", "agent_skill_hub_skill_tag_rel:remove");
        return m;
    }
}
