package com.agent_skill_hub.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_skill_hub.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 标签关联
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("skill_tag_rel")
public class SkillTagRel extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 标签ID
     */
    private Long tagId;

    /**
     * 技能ID
     */
    private Long skillId;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}