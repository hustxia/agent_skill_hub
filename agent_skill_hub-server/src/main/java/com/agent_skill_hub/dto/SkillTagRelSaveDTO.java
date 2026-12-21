package com.agent_skill_hub.dto;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 标签关联保存 DTO（新增/修改）
 */
@Data
public class SkillTagRelSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    private Long tagId;
    private Long skillId;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}