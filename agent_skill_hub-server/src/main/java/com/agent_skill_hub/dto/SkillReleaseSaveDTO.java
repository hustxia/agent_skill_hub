package com.agent_skill_hub.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 技能发布保存 DTO（新增/修改）
 */
@Data
public class SkillReleaseSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    private Long skillId;
    @Size(max = 64, message = "发布单号长度不能超过64")
    private String releaseNo;
    @Size(max = 64, message = "发布渠道长度不能超过64")
    private String releaseChannel;
    @Size(max = 512, message = "发布说明长度不能超过512")
    private String releaseNote;
    private Integer status;
    private LocalDateTime releasedAt;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}