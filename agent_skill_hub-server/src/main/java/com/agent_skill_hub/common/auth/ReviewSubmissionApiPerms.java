package com.agent_skill_hub.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * ReviewSubmission 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_skill_hub_review_submission:*）。
 */
@Component
public class ReviewSubmissionApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /review_submission/page", "agent_skill_hub_review_submission:list");
        m.put("GET /review_submission/tree", "agent_skill_hub_review_submission:list");
        m.put("GET /review_submission/options", "agent_skill_hub_review_submission:list");
        m.put("GET /review_submission/bind-values", "agent_skill_hub_review_submission:list");
        m.put("GET /review_submission/{id}", "agent_skill_hub_review_submission:list");
        m.put("GET /review_submission/{id}/with-children", "agent_skill_hub_review_submission:list");
        m.put("POST /review_submission/export", "agent_skill_hub_review_submission:list");
        m.put("GET /review_submission/import-template", "agent_skill_hub_review_submission:list");
        m.put("GET /review_submission/import/failed", "agent_skill_hub_review_submission:list");
        m.put("POST /review_submission", "agent_skill_hub_review_submission:add");
        m.put("PUT /review_submission", "agent_skill_hub_review_submission:edit");
        m.put("POST /review_submission/import", "agent_skill_hub_review_submission:add");
        m.put("POST /review_submission/save-with-children", "agent_skill_hub_review_submission:edit");
        m.put("DELETE /review_submission/{id}", "agent_skill_hub_review_submission:remove");
        return m;
    }
}
