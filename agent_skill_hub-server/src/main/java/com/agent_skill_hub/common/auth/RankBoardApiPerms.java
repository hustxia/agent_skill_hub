package com.agent_skill_hub.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * RankBoard 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_skill_hub_rank_board:*）。
 */
@Component
public class RankBoardApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /rank_board/page", "agent_skill_hub_rank_board:list");
        m.put("GET /rank_board/tree", "agent_skill_hub_rank_board:list");
        m.put("GET /rank_board/options", "agent_skill_hub_rank_board:list");
        m.put("GET /rank_board/bind-values", "agent_skill_hub_rank_board:list");
        m.put("GET /rank_board/{id}", "agent_skill_hub_rank_board:list");
        m.put("GET /rank_board/{id}/with-children", "agent_skill_hub_rank_board:list");
        m.put("POST /rank_board/export", "agent_skill_hub_rank_board:list");
        m.put("GET /rank_board/import-template", "agent_skill_hub_rank_board:list");
        m.put("GET /rank_board/import/failed", "agent_skill_hub_rank_board:list");
        m.put("POST /rank_board", "agent_skill_hub_rank_board:add");
        m.put("PUT /rank_board", "agent_skill_hub_rank_board:edit");
        m.put("POST /rank_board/import", "agent_skill_hub_rank_board:add");
        m.put("POST /rank_board/save-with-children", "agent_skill_hub_rank_board:edit");
        m.put("DELETE /rank_board/{id}", "agent_skill_hub_rank_board:remove");
        return m;
    }
}
