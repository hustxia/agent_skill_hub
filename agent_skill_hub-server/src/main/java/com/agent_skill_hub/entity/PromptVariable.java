package com.agent_skill_hub.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_skill_hub.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 模板变量
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("prompt_variable")
public class PromptVariable extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 模板ID
     */
    private Long templateId;

    /**
     * 变量名
     */
    private String varName;

    /**
     * 变量类型
     */
    private String varType;

    /**
     * 默认值
     */
    private String defaultValue;

    /**
     * 是否必填
     */
    private Integer isRequired;

    /**
     * 变量说明
     */
    private String description;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}