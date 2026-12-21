package com.agent_skill_hub.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * DocFaq 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_skill_hub_doc_faq:*）。
 */
@Component
public class DocFaqApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /doc_faq/page", "agent_skill_hub_doc_faq:list");
        m.put("GET /doc_faq/tree", "agent_skill_hub_doc_faq:list");
        m.put("GET /doc_faq/options", "agent_skill_hub_doc_faq:list");
        m.put("GET /doc_faq/bind-values", "agent_skill_hub_doc_faq:list");
        m.put("GET /doc_faq/{id}", "agent_skill_hub_doc_faq:list");
        m.put("GET /doc_faq/{id}/with-children", "agent_skill_hub_doc_faq:list");
        m.put("POST /doc_faq/export", "agent_skill_hub_doc_faq:list");
        m.put("GET /doc_faq/import-template", "agent_skill_hub_doc_faq:list");
        m.put("GET /doc_faq/import/failed", "agent_skill_hub_doc_faq:list");
        m.put("POST /doc_faq", "agent_skill_hub_doc_faq:add");
        m.put("PUT /doc_faq", "agent_skill_hub_doc_faq:edit");
        m.put("POST /doc_faq/import", "agent_skill_hub_doc_faq:add");
        m.put("POST /doc_faq/save-with-children", "agent_skill_hub_doc_faq:edit");
        m.put("DELETE /doc_faq/{id}", "agent_skill_hub_doc_faq:remove");
        return m;
    }
}
