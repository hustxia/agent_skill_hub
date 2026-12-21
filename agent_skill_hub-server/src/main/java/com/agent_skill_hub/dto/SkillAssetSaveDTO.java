package com.agent_skill_hub.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 技能资产保存 DTO（新增/修改）
 */
@Data
public class SkillAssetSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 64, message = "技能编码长度不能超过64")
    private String skillCode;
    @Size(max = 128, message = "技能名称长度不能超过128")
    private String skillName;
    private Long categoryId;
    @Size(max = 512, message = "技能简介长度不能超过512")
    private String summary;
    private String description;
    @Size(max = 64, message = "作者长度不能超过64")
    private String author;
    @Size(max = 32, message = "最新版本长度不能超过32")
    private String latestVersion;
    @Size(max = 64, message = "开源协议长度不能超过64")
    private String license;
    private Integer status;
    private Integer installCount;
    private Integer callCount;
    private BigDecimal rating;
    @Size(max = 256, message = "标签长度不能超过256")
    private String tags;
    private LocalDateTime publishedAt;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}