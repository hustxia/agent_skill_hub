package com.agent_skill_hub.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SkillFile 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_skill_hub_skill_file:*）。
 */
@Component
public class SkillFileApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /skill_file/page", "agent_skill_hub_skill_file:list");
        m.put("GET /skill_file/tree", "agent_skill_hub_skill_file:list");
        m.put("GET /skill_file/options", "agent_skill_hub_skill_file:list");
        m.put("GET /skill_file/bind-values", "agent_skill_hub_skill_file:list");
        m.put("GET /skill_file/{id}", "agent_skill_hub_skill_file:list");
        m.put("GET /skill_file/{id}/with-children", "agent_skill_hub_skill_file:list");
        m.put("POST /skill_file/export", "agent_skill_hub_skill_file:list");
        m.put("GET /skill_file/import-template", "agent_skill_hub_skill_file:list");
        m.put("GET /skill_file/import/failed", "agent_skill_hub_skill_file:list");
        m.put("POST /skill_file", "agent_skill_hub_skill_file:add");
        m.put("PUT /skill_file", "agent_skill_hub_skill_file:edit");
        m.put("POST /skill_file/import", "agent_skill_hub_skill_file:add");
        m.put("POST /skill_file/save-with-children", "agent_skill_hub_skill_file:edit");
        m.put("DELETE /skill_file/{id}", "agent_skill_hub_skill_file:remove");
        return m;
    }
}
