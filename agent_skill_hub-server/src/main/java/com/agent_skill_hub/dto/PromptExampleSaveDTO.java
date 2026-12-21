package com.agent_skill_hub.dto;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 模板示例保存 DTO（新增/修改）
 */
@Data
public class PromptExampleSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    private Long templateId;
    @Size(max = 128, message = "示例标题长度不能超过128")
    private String title;
    private String inputText;
    private String outputText;
    @Size(max = 64, message = "使用模型长度不能超过64")
    private String modelName;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}