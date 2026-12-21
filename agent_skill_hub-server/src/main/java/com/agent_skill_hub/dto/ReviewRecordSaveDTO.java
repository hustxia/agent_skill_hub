package com.agent_skill_hub.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 审核记录保存 DTO（新增/修改）
 */
@Data
public class ReviewRecordSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    private Long submissionId;
    @Size(max = 64, message = "审核人长度不能超过64")
    private String reviewer;
    @Size(max = 16, message = "审核结果长度不能超过16")
    private String result;
    @Size(max = 512, message = "审核意见长度不能超过512")
    private String comment;
    private LocalDateTime reviewedAt;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}