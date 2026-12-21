package com.agent_skill_hub.common.auth;

import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

/**
 * ClientDevice 端点-权限映射（代码生成器随 Controller 同源生成）。
 * perms 值与菜单注册/前端 v-hasPermi 同源（agent_skill_hub_client_device:*）。
 */
@Component
public class ClientDeviceApiPerms implements ApiPermContributor {

    @Override
    public Map<String, String> endpointPerms() {
        Map<String, String> m = new HashMap<>();
        m.put("POST /client_device/page", "agent_skill_hub_client_device:list");
        m.put("GET /client_device/tree", "agent_skill_hub_client_device:list");
        m.put("GET /client_device/options", "agent_skill_hub_client_device:list");
        m.put("GET /client_device/bind-values", "agent_skill_hub_client_device:list");
        m.put("GET /client_device/{id}", "agent_skill_hub_client_device:list");
        m.put("GET /client_device/{id}/with-children", "agent_skill_hub_client_device:list");
        m.put("POST /client_device/export", "agent_skill_hub_client_device:list");
        m.put("GET /client_device/import-template", "agent_skill_hub_client_device:list");
        m.put("GET /client_device/import/failed", "agent_skill_hub_client_device:list");
        m.put("POST /client_device", "agent_skill_hub_client_device:add");
        m.put("PUT /client_device", "agent_skill_hub_client_device:edit");
        m.put("POST /client_device/import", "agent_skill_hub_client_device:add");
        m.put("POST /client_device/save-with-children", "agent_skill_hub_client_device:edit");
        m.put("DELETE /client_device/{id}", "agent_skill_hub_client_device:remove");
        return m;
    }
}
