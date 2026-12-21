package com.agent_skill_hub.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * CallStat 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_skill_hub_call_stat:*）。
 */
@Component
public class CallStatApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /call_stat/page", "agent_skill_hub_call_stat:list");
        m.put("GET /call_stat/tree", "agent_skill_hub_call_stat:list");
        m.put("GET /call_stat/options", "agent_skill_hub_call_stat:list");
        m.put("GET /call_stat/bind-values", "agent_skill_hub_call_stat:list");
        m.put("GET /call_stat/{id}", "agent_skill_hub_call_stat:list");
        m.put("GET /call_stat/{id}/with-children", "agent_skill_hub_call_stat:list");
        m.put("POST /call_stat/export", "agent_skill_hub_call_stat:list");
        m.put("GET /call_stat/import-template", "agent_skill_hub_call_stat:list");
        m.put("GET /call_stat/import/failed", "agent_skill_hub_call_stat:list");
        m.put("POST /call_stat", "agent_skill_hub_call_stat:add");
        m.put("PUT /call_stat", "agent_skill_hub_call_stat:edit");
        m.put("POST /call_stat/import", "agent_skill_hub_call_stat:add");
        m.put("POST /call_stat/save-with-children", "agent_skill_hub_call_stat:edit");
        m.put("DELETE /call_stat/{id}", "agent_skill_hub_call_stat:remove");
        return m;
    }
}
