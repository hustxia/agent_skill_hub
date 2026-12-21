package com.agent_skill_hub.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * RiskCheck 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_skill_hub_risk_check:*）。
 */
@Component
public class RiskCheckApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /risk_check/page", "agent_skill_hub_risk_check:list");
        m.put("GET /risk_check/tree", "agent_skill_hub_risk_check:list");
        m.put("GET /risk_check/options", "agent_skill_hub_risk_check:list");
        m.put("GET /risk_check/bind-values", "agent_skill_hub_risk_check:list");
        m.put("GET /risk_check/{id}", "agent_skill_hub_risk_check:list");
        m.put("GET /risk_check/{id}/with-children", "agent_skill_hub_risk_check:list");
        m.put("POST /risk_check/export", "agent_skill_hub_risk_check:list");
        m.put("GET /risk_check/import-template", "agent_skill_hub_risk_check:list");
        m.put("GET /risk_check/import/failed", "agent_skill_hub_risk_check:list");
        m.put("POST /risk_check", "agent_skill_hub_risk_check:add");
        m.put("PUT /risk_check", "agent_skill_hub_risk_check:edit");
        m.put("POST /risk_check/import", "agent_skill_hub_risk_check:add");
        m.put("POST /risk_check/save-with-children", "agent_skill_hub_risk_check:edit");
        m.put("DELETE /risk_check/{id}", "agent_skill_hub_risk_check:remove");
        return m;
    }
}
