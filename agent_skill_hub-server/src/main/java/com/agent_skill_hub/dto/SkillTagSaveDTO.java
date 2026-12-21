package com.agent_skill_hub.dto;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 技能标签保存 DTO（新增/修改）
 */
@Data
public class SkillTagSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 64, message = "标签名称长度不能超过64")
    private String tagName;
    @Size(max = 16, message = "标签颜色长度不能超过16")
    private String color;
    @Size(max = 32, message = "标签类型长度不能超过32")
    private String tagType;
    private Integer usageCount;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}