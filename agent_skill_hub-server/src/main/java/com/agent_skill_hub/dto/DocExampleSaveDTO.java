package com.agent_skill_hub.dto;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 使用示例保存 DTO（新增/修改）
 */
@Data
public class DocExampleSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    private Long skillId;
    @Size(max = 128, message = "示例标题长度不能超过128")
    private String title;
    @Size(max = 32, message = "编程语言长度不能超过32")
    private String language;
    private String codeSnippet;
    @Size(max = 512, message = "示例说明长度不能超过512")
    private String description;
    private Integer sortNo;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}