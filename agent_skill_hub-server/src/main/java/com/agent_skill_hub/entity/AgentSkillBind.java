package com.agent_skill_hub.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_skill_hub.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 智能体技能绑定
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("agent_skill_bind")
public class AgentSkillBind extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 智能体ID
     */
    private Long agentId;

    /**
     * 技能ID
     */
    private Long skillId;

    /**
     * 使用版本
     */
    private String versionNo;

    /**
     * 是否启用
     */
    private Integer isEnabled;

    /**
     * 优先级
     */
    private Integer priority;

    /**
     * 绑定配置
     */
    private String configJson;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}