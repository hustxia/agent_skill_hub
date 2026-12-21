package com.agent_skill_hub.dto;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 模板版本保存 DTO（新增/修改）
 */
@Data
public class PromptVersionSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    private Long templateId;
    @Size(max = 32, message = "版本号长度不能超过32")
    private String versionNo;
    private String content;
    @Size(max = 512, message = "变更说明长度不能超过512")
    private String changeNote;
    private Integer isActive;
    @Size(max = 64, message = "操作人长度不能超过64")
    private String operatorName;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}