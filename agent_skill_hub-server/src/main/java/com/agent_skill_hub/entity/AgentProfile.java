package com.agent_skill_hub.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_skill_hub.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 智能体档案
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("agent_profile")
public class AgentProfile extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 智能体编码
     */
    private String agentCode;

    /**
     * 智能体名称
     */
    private String agentName;

    /**
     * 头像地址
     */
    private String avatar;

    /**
     * 智能体描述
     */
    private String description;

    /**
     * 使用模型
     */
    private String modelName;

    /**
     * 系统提示词
     */
    private String systemPrompt;

    /**
     * 状态
     */
    private Integer status;

    /**
     * 负责人
     */
    private String owner;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}