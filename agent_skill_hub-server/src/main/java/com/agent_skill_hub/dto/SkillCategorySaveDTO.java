package com.agent_skill_hub.dto;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 技能分类保存 DTO（新增/修改）
 */
@Data
public class SkillCategorySaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    private Long parentId;
    @Size(max = 128, message = "分类名称长度不能超过128")
    private String categoryName;
    @Size(max = 64, message = "分类编码长度不能超过64")
    private String categoryCode;
    @Size(max = 128, message = "分类图标长度不能超过128")
    private String icon;
    private Integer sortNo;
    @Size(max = 256, message = "分类说明长度不能超过256")
    private String description;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}