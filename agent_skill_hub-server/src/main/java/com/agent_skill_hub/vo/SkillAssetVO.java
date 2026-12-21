package com.agent_skill_hub.vo;

import lombok.Data;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;

/**
 * 技能资产 VO
 */
@Data
public class SkillAssetVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="vo-fields">
    private Long id;
    private String skillCode;
    private String skillName;
    private Long categoryId;
    private String summary;
    private String description;
    private String author;
    private String latestVersion;
    private String license;
    private Integer status;
    private Integer installCount;
    private Integer callCount;
    private BigDecimal rating;
    private String tags;
    private LocalDateTime publishedAt;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    // <gen:end key="vo-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}