package com.agent_skill_hub.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 调用记录保存 DTO（新增/修改）
 */
@Data
public class CallRecordSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    private Long skillId;
    private Long agentId;
    @Size(max = 64, message = "请求编号长度不能超过64")
    private String requestNo;
    private String inputText;
    private String outputText;
    private Integer status;
    private Integer latencyMs;
    private Integer tokenUsage;
    private LocalDateTime calledAt;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}