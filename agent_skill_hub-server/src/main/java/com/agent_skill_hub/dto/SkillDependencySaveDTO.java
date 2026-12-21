package com.agent_skill_hub.dto;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 技能依赖保存 DTO（新增/修改）
 */
@Data
public class SkillDependencySaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    private Long skillId;
    @Size(max = 128, message = "依赖名称长度不能超过128")
    private String depName;
    @Size(max = 32, message = "依赖版本长度不能超过32")
    private String depVersion;
    @Size(max = 32, message = "依赖类型长度不能超过32")
    private String depType;
    private Integer isRequired;
    @Size(max = 256, message = "备注长度不能超过256")
    private String remark;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}