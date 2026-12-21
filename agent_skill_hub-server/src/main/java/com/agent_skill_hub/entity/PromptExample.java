package com.agent_skill_hub.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_skill_hub.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 模板示例
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("prompt_example")
public class PromptExample extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 模板ID
     */
    private Long templateId;

    /**
     * 示例标题
     */
    private String title;

    /**
     * 输入示例
     */
    private String inputText;

    /**
     * 输出示例
     */
    private String outputText;

    /**
     * 使用模型
     */
    private String modelName;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}