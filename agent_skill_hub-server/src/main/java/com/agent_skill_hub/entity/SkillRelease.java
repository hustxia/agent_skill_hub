package com.agent_skill_hub.entity;

import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_skill_hub.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 技能发布
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("skill_release")
public class SkillRelease extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 技能ID
     */
    private Long skillId;

    /**
     * 发布单号
     */
    private String releaseNo;

    /**
     * 发布渠道
     */
    private String releaseChannel;

    /**
     * 发布说明
     */
    private String releaseNote;

    /**
     * 状态
     */
    private Integer status;

    /**
     * 发布时间
     */
    private LocalDateTime releasedAt;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}