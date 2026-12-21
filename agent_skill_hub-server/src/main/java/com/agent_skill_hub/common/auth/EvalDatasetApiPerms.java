package com.agent_skill_hub.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * EvalDataset 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_skill_hub_eval_dataset:*）。
 */
@Component
public class EvalDatasetApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /eval_dataset/page", "agent_skill_hub_eval_dataset:list");
        m.put("GET /eval_dataset/tree", "agent_skill_hub_eval_dataset:list");
        m.put("GET /eval_dataset/options", "agent_skill_hub_eval_dataset:list");
        m.put("GET /eval_dataset/bind-values", "agent_skill_hub_eval_dataset:list");
        m.put("GET /eval_dataset/{id}", "agent_skill_hub_eval_dataset:list");
        m.put("GET /eval_dataset/{id}/with-children", "agent_skill_hub_eval_dataset:list");
        m.put("POST /eval_dataset/export", "agent_skill_hub_eval_dataset:list");
        m.put("GET /eval_dataset/import-template", "agent_skill_hub_eval_dataset:list");
        m.put("GET /eval_dataset/import/failed", "agent_skill_hub_eval_dataset:list");
        m.put("POST /eval_dataset", "agent_skill_hub_eval_dataset:add");
        m.put("PUT /eval_dataset", "agent_skill_hub_eval_dataset:edit");
        m.put("POST /eval_dataset/import", "agent_skill_hub_eval_dataset:add");
        m.put("POST /eval_dataset/save-with-children", "agent_skill_hub_eval_dataset:edit");
        m.put("DELETE /eval_dataset/{id}", "agent_skill_hub_eval_dataset:remove");
        return m;
    }
}
