package com.agent_skill_hub.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 技能版本保存 DTO（新增/修改）
 */
@Data
public class SkillVersionSaveDTO implements Serializable {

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
    private String changelog;
    @Size(max = 256, message = "包路径长度不能超过256")
    private String packagePath;
    private Integer packageSize;
    @Size(max = 128, message = "校验和长度不能超过128")
    private String checksum;
    private Integer status;
    private LocalDateTime publishedAt;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}