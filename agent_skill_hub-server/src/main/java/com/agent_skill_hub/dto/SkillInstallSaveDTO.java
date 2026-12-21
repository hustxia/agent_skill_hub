package com.agent_skill_hub.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 技能安装保存 DTO（新增/修改）
 */
@Data
public class SkillInstallSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    private Long skillId;
    @Size(max = 32, message = "安装版本长度不能超过32")
    private String versionNo;
    private Long deviceId;
    @Size(max = 32, message = "客户端类型长度不能超过32")
    private String clientType;
    private LocalDateTime installedAt;
    private Integer status;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}