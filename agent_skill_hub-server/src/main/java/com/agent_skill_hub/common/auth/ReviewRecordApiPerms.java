package com.agent_skill_hub.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * ReviewRecord 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_skill_hub_review_record:*）。
 */
@Component
public class ReviewRecordApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /review_record/page", "agent_skill_hub_review_record:list");
        m.put("GET /review_record/tree", "agent_skill_hub_review_record:list");
        m.put("GET /review_record/options", "agent_skill_hub_review_record:list");
        m.put("GET /review_record/bind-values", "agent_skill_hub_review_record:list");
        m.put("GET /review_record/{id}", "agent_skill_hub_review_record:list");
        m.put("GET /review_record/{id}/with-children", "agent_skill_hub_review_record:list");
        m.put("POST /review_record/export", "agent_skill_hub_review_record:list");
        m.put("GET /review_record/import-template", "agent_skill_hub_review_record:list");
        m.put("GET /review_record/import/failed", "agent_skill_hub_review_record:list");
        m.put("POST /review_record", "agent_skill_hub_review_record:add");
        m.put("PUT /review_record", "agent_skill_hub_review_record:edit");
        m.put("POST /review_record/import", "agent_skill_hub_review_record:add");
        m.put("POST /review_record/save-with-children", "agent_skill_hub_review_record:edit");
        m.put("DELETE /review_record/{id}", "agent_skill_hub_review_record:remove");
        return m;
    }
}
