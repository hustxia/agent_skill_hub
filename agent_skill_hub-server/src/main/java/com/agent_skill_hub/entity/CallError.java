package com.agent_skill_hub.entity;

import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_skill_hub.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 调用异常
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("call_error")
public class CallError extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 调用记录ID
     */
    private Long callId;

    /**
     * 错误码
     */
    private String errorCode;

    /**
     * 错误信息
     */
    private String errorMsg;

    /**
     * 异常堆栈
     */
    private String stackTrace;

    /**
     * 发生时间
     */
    private LocalDateTime occurredAt;

    /**
     * 是否已处理
     */
    private Integer isHandled;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}