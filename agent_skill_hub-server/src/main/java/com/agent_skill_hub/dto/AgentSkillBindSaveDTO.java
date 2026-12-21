package com.agent_skill_hub.dto;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 智能体技能绑定保存 DTO（新增/修改）
 */
@Data
public class AgentSkillBindSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    private Long agentId;
    private Long skillId;
    @Size(max = 32, message = "使用版本长度不能超过32")
    private String versionNo;
    private Integer isEnabled;
    private Integer priority;
    private String configJson;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}