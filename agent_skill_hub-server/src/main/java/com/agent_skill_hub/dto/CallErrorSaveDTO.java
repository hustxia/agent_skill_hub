package com.agent_skill_hub.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 调用异常保存 DTO（新增/修改）
 */
@Data
public class CallErrorSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    private Long callId;
    @Size(max = 32, message = "错误码长度不能超过32")
    private String errorCode;
    @Size(max = 512, message = "错误信息长度不能超过512")
    private String errorMsg;
    private String stackTrace;
    private LocalDateTime occurredAt;
    private Integer isHandled;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}