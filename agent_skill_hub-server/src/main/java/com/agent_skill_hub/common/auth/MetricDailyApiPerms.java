package com.agent_skill_hub.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * MetricDaily 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_skill_hub_metric_daily:*）。
 */
@Component
public class MetricDailyApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /metric_daily/page", "agent_skill_hub_metric_daily:list");
        m.put("GET /metric_daily/tree", "agent_skill_hub_metric_daily:list");
        m.put("GET /metric_daily/options", "agent_skill_hub_metric_daily:list");
        m.put("GET /metric_daily/bind-values", "agent_skill_hub_metric_daily:list");
        m.put("GET /metric_daily/{id}", "agent_skill_hub_metric_daily:list");
        m.put("GET /metric_daily/{id}/with-children", "agent_skill_hub_metric_daily:list");
        m.put("POST /metric_daily/export", "agent_skill_hub_metric_daily:list");
        m.put("GET /metric_daily/import-template", "agent_skill_hub_metric_daily:list");
        m.put("GET /metric_daily/import/failed", "agent_skill_hub_metric_daily:list");
        m.put("POST /metric_daily", "agent_skill_hub_metric_daily:add");
        m.put("PUT /metric_daily", "agent_skill_hub_metric_daily:edit");
        m.put("POST /metric_daily/import", "agent_skill_hub_metric_daily:add");
        m.put("POST /metric_daily/save-with-children", "agent_skill_hub_metric_daily:edit");
        m.put("DELETE /metric_daily/{id}", "agent_skill_hub_metric_daily:remove");
        return m;
    }
}
