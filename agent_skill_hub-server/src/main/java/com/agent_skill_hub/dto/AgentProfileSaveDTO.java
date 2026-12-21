package com.agent_skill_hub.dto;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 智能体档案保存 DTO（新增/修改）
 */
@Data
public class AgentProfileSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 64, message = "智能体编码长度不能超过64")
    private String agentCode;
    @Size(max = 128, message = "智能体名称长度不能超过128")
    private String agentName;
    @Size(max = 256, message = "头像地址长度不能超过256")
    private String avatar;
    @Size(max = 512, message = "智能体描述长度不能超过512")
    private String description;
    @Size(max = 64, message = "使用模型长度不能超过64")
    private String modelName;
    private String systemPrompt;
    private Integer status;
    @Size(max = 64, message = "负责人长度不能超过64")
    private String owner;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}