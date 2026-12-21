package com.agent_skill_hub.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * CallRecord 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_skill_hub_call_record:*）。
 */
@Component
public class CallRecordApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /call_record/page", "agent_skill_hub_call_record:list");
        m.put("GET /call_record/tree", "agent_skill_hub_call_record:list");
        m.put("GET /call_record/options", "agent_skill_hub_call_record:list");
        m.put("GET /call_record/bind-values", "agent_skill_hub_call_record:list");
        m.put("GET /call_record/{id}", "agent_skill_hub_call_record:list");
        m.put("GET /call_record/{id}/with-children", "agent_skill_hub_call_record:list");
        m.put("POST /call_record/export", "agent_skill_hub_call_record:list");
        m.put("GET /call_record/import-template", "agent_skill_hub_call_record:list");
        m.put("GET /call_record/import/failed", "agent_skill_hub_call_record:list");
        m.put("POST /call_record", "agent_skill_hub_call_record:add");
        m.put("PUT /call_record", "agent_skill_hub_call_record:edit");
        m.put("POST /call_record/import", "agent_skill_hub_call_record:add");
        m.put("POST /call_record/save-with-children", "agent_skill_hub_call_record:edit");
        m.put("DELETE /call_record/{id}", "agent_skill_hub_call_record:remove");
        return m;
    }
}
