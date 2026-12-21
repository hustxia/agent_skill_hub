package com.agent_skill_hub.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_skill_hub.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 技能标签
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("skill_tag")
public class SkillTag extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 标签名称
     */
    private String tagName;

    /**
     * 标签颜色
     */
    private String color;

    /**
     * 标签类型
     */
    private String tagType;

    /**
     * 使用次数
     */
    private Integer usageCount;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}