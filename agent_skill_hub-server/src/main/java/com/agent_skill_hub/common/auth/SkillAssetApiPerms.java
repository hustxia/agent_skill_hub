package com.agent_skill_hub.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * SkillAsset 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_skill_hub_skill_asset:*）。
 */
@Component
public class SkillAssetApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /skill_asset/page", "agent_skill_hub_skill_asset:list");
        m.put("GET /skill_asset/tree", "agent_skill_hub_skill_asset:list");
        m.put("GET /skill_asset/options", "agent_skill_hub_skill_asset:list");
        m.put("GET /skill_asset/bind-values", "agent_skill_hub_skill_asset:list");
        m.put("GET /skill_asset/{id}", "agent_skill_hub_skill_asset:list");
        m.put("GET /skill_asset/{id}/with-children", "agent_skill_hub_skill_asset:list");
        m.put("POST /skill_asset/export", "agent_skill_hub_skill_asset:list");
        m.put("GET /skill_asset/import-template", "agent_skill_hub_skill_asset:list");
        m.put("GET /skill_asset/import/failed", "agent_skill_hub_skill_asset:list");
        m.put("POST /skill_asset", "agent_skill_hub_skill_asset:add");
        m.put("PUT /skill_asset", "agent_skill_hub_skill_asset:edit");
        m.put("POST /skill_asset/import", "agent_skill_hub_skill_asset:add");
        m.put("POST /skill_asset/save-with-children", "agent_skill_hub_skill_asset:edit");
        m.put("DELETE /skill_asset/{id}", "agent_skill_hub_skill_asset:remove");
        return m;
    }
}
