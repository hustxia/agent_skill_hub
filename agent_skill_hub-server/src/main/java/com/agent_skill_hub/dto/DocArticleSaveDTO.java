package com.agent_skill_hub.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 技能文档保存 DTO（新增/修改）
 */
@Data
public class DocArticleSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 128, message = "文档标题长度不能超过128")
    private String title;
    private Long skillId;
    @Size(max = 32, message = "文档类型长度不能超过32")
    private String docType;
    private String content;
    @Size(max = 64, message = "作者长度不能超过64")
    private String author;
    private Integer viewCount;
    private Integer status;
    private LocalDateTime publishedAt;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}