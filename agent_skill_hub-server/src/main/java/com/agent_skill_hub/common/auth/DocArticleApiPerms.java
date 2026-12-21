package com.agent_skill_hub.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * DocArticle 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_skill_hub_doc_article:*）。
 */
@Component
public class DocArticleApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /doc_article/page", "agent_skill_hub_doc_article:list");
        m.put("GET /doc_article/tree", "agent_skill_hub_doc_article:list");
        m.put("GET /doc_article/options", "agent_skill_hub_doc_article:list");
        m.put("GET /doc_article/bind-values", "agent_skill_hub_doc_article:list");
        m.put("GET /doc_article/{id}", "agent_skill_hub_doc_article:list");
        m.put("GET /doc_article/{id}/with-children", "agent_skill_hub_doc_article:list");
        m.put("POST /doc_article/export", "agent_skill_hub_doc_article:list");
        m.put("GET /doc_article/import-template", "agent_skill_hub_doc_article:list");
        m.put("GET /doc_article/import/failed", "agent_skill_hub_doc_article:list");
        m.put("POST /doc_article", "agent_skill_hub_doc_article:add");
        m.put("PUT /doc_article", "agent_skill_hub_doc_article:edit");
        m.put("POST /doc_article/import", "agent_skill_hub_doc_article:add");
        m.put("POST /doc_article/save-with-children", "agent_skill_hub_doc_article:edit");
        m.put("DELETE /doc_article/{id}", "agent_skill_hub_doc_article:remove");
        return m;
    }
}
