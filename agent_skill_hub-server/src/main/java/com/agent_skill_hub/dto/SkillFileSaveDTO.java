package com.agent_skill_hub.dto;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 技能文件保存 DTO（新增/修改）
 */
@Data
public class SkillFileSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    private Long skillId;
    private Long versionId;
    @Size(max = 128, message = "文件名长度不能超过128")
    private String fileName;
    @Size(max = 256, message = "文件路径长度不能超过256")
    private String filePath;
    @Size(max = 32, message = "文件类型长度不能超过32")
    private String fileType;
    private Integer fileSize;
    @Size(max = 128, message = "内容哈希长度不能超过128")
    private String contentHash;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}