package com.agent_skill_hub.entity;

import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_skill_hub.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 智能体渠道
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("agent_channel")
public class AgentChannel extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 智能体ID
     */
    private Long agentId;

    /**
     * 渠道类型
     */
    private String channelType;

    /**
     * 渠道名称
     */
    private String channelName;

    /**
     * 接入地址
     */
    private String endpoint;

    /**
     * 状态
     */
    private Integer status;

    /**
     * 最近心跳
     */
    private LocalDateTime lastHeartbeat;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}