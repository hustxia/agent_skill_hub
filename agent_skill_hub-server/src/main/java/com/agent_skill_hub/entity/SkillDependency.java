package com.agent_skill_hub.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_skill_hub.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 技能依赖
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("skill_dependency")
public class SkillDependency extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 技能ID
     */
    private Long skillId;

    /**
     * 依赖名称
     */
    private String depName;

    /**
     * 依赖版本
     */
    private String depVersion;

    /**
     * 依赖类型
     */
    private String depType;

    /**
     * 是否必需
     */
    private Integer isRequired;

    /**
     * 备注
     */
    private String remark;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}