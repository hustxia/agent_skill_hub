package com.agent_skill_hub.dto;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 模板变量保存 DTO（新增/修改）
 */
@Data
public class PromptVariableSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    private Long templateId;
    @Size(max = 64, message = "变量名长度不能超过64")
    private String varName;
    @Size(max = 32, message = "变量类型长度不能超过32")
    private String varType;
    @Size(max = 256, message = "默认值长度不能超过256")
    private String defaultValue;
    private Integer isRequired;
    @Size(max = 256, message = "变量说明长度不能超过256")
    private String description;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}