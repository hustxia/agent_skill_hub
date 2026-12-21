package com.agent_skill_hub.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SkillInstall 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_skill_hub_skill_install:*）。
 */
@Component
public class SkillInstallApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /skill_install/page", "agent_skill_hub_skill_install:list");
        m.put("GET /skill_install/tree", "agent_skill_hub_skill_install:list");
        m.put("GET /skill_install/options", "agent_skill_hub_skill_install:list");
        m.put("GET /skill_install/bind-values", "agent_skill_hub_skill_install:list");
        m.put("GET /skill_install/{id}", "agent_skill_hub_skill_install:list");
        m.put("GET /skill_install/{id}/with-children", "agent_skill_hub_skill_install:list");
        m.put("POST /skill_install/export", "agent_skill_hub_skill_install:list");
        m.put("GET /skill_install/import-template", "agent_skill_hub_skill_install:list");
        m.put("GET /skill_install/import/failed", "agent_skill_hub_skill_install:list");
        m.put("POST /skill_install", "agent_skill_hub_skill_install:add");
        m.put("PUT /skill_install", "agent_skill_hub_skill_install:edit");
        m.put("POST /skill_install/import", "agent_skill_hub_skill_install:add");
        m.put("POST /skill_install/save-with-children", "agent_skill_hub_skill_install:edit");
        m.put("DELETE /skill_install/{id}", "agent_skill_hub_skill_install:remove");
        return m;
    }
}
