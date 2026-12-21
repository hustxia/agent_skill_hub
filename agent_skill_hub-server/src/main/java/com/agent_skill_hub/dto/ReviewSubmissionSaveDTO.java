package com.agent_skill_hub.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 审核提交保存 DTO（新增/修改）
 */
@Data
public class ReviewSubmissionSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    private Long skillId;
    @Size(max = 32, message = "版本号长度不能超过32")
    private String versionNo;
    @Size(max = 64, message = "提交人长度不能超过64")
    private String submitter;
    @Size(max = 512, message = "提交说明长度不能超过512")
    private String submitNote;
    private Integer status;
    private LocalDateTime submittedAt;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}