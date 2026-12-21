package com.agent_skill_hub.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 智能体渠道保存 DTO（新增/修改）
 */
@Data
public class AgentChannelSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    private Long agentId;
    @Size(max = 32, message = "渠道类型长度不能超过32")
    private String channelType;
    @Size(max = 128, message = "渠道名称长度不能超过128")
    private String channelName;
    @Size(max = 256, message = "接入地址长度不能超过256")
    private String endpoint;
    private Integer status;
    private LocalDateTime lastHeartbeat;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}