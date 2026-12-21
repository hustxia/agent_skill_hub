package com.agent_skill_hub.entity;

import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_skill_hub.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 技能收藏
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("skill_favorite")
public class SkillFavorite extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 技能ID
     */
    private Long skillId;

    /**
     * 收藏用户
     */
    private String userName;

    /**
     * 收藏时间
     */
    private LocalDateTime favoritedAt;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}