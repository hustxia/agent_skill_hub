package com.agent_skill_hub.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 工作流执行保存 DTO（新增/修改）
 */
@Data
public class FlowRunSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    private Long flowId;
    @Size(max = 64, message = "执行编号长度不能超过64")
    private String runNo;
    private String inputJson;
    private String outputJson;
    private Integer status;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Integer durationMs;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}