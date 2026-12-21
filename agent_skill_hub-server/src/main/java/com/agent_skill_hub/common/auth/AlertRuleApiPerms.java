package com.agent_skill_hub.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * AlertRule 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_skill_hub_alert_rule:*）。
 */
@Component
public class AlertRuleApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /alert_rule/page", "agent_skill_hub_alert_rule:list");
        m.put("GET /alert_rule/tree", "agent_skill_hub_alert_rule:list");
        m.put("GET /alert_rule/options", "agent_skill_hub_alert_rule:list");
        m.put("GET /alert_rule/bind-values", "agent_skill_hub_alert_rule:list");
        m.put("GET /alert_rule/{id}", "agent_skill_hub_alert_rule:list");
        m.put("GET /alert_rule/{id}/with-children", "agent_skill_hub_alert_rule:list");
        m.put("POST /alert_rule/export", "agent_skill_hub_alert_rule:list");
        m.put("GET /alert_rule/import-template", "agent_skill_hub_alert_rule:list");
        m.put("GET /alert_rule/import/failed", "agent_skill_hub_alert_rule:list");
        m.put("POST /alert_rule", "agent_skill_hub_alert_rule:add");
        m.put("PUT /alert_rule", "agent_skill_hub_alert_rule:edit");
        m.put("POST /alert_rule/import", "agent_skill_hub_alert_rule:add");
        m.put("POST /alert_rule/save-with-children", "agent_skill_hub_alert_rule:edit");
        m.put("DELETE /alert_rule/{id}", "agent_skill_hub_alert_rule:remove");
        return m;
    }
}
