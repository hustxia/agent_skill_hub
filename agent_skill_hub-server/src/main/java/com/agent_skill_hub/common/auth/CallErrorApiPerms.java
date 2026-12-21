package com.agent_skill_hub.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * CallError 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_skill_hub_call_error:*）。
 */
@Component
public class CallErrorApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /call_error/page", "agent_skill_hub_call_error:list");
        m.put("GET /call_error/tree", "agent_skill_hub_call_error:list");
        m.put("GET /call_error/options", "agent_skill_hub_call_error:list");
        m.put("GET /call_error/bind-values", "agent_skill_hub_call_error:list");
        m.put("GET /call_error/{id}", "agent_skill_hub_call_error:list");
        m.put("GET /call_error/{id}/with-children", "agent_skill_hub_call_error:list");
        m.put("POST /call_error/export", "agent_skill_hub_call_error:list");
        m.put("GET /call_error/import-template", "agent_skill_hub_call_error:list");
        m.put("GET /call_error/import/failed", "agent_skill_hub_call_error:list");
        m.put("POST /call_error", "agent_skill_hub_call_error:add");
        m.put("PUT /call_error", "agent_skill_hub_call_error:edit");
        m.put("POST /call_error/import", "agent_skill_hub_call_error:add");
        m.put("POST /call_error/save-with-children", "agent_skill_hub_call_error:edit");
        m.put("DELETE /call_error/{id}", "agent_skill_hub_call_error:remove");
        return m;
    }
}
