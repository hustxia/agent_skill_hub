package com.agent_skill_hub.dto;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 常见问题保存 DTO（新增/修改）
 */
@Data
public class DocFaqSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    private Long skillId;
    @Size(max = 256, message = "问题长度不能超过256")
    private String question;
    private String answer;
    private Integer sortNo;
    private Integer helpfulCount;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}