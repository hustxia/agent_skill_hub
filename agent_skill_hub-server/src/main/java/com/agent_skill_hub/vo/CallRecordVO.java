package com.agent_skill_hub.vo;

import lombok.Data;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 调用记录 VO
 */
@Data
public class CallRecordVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="vo-fields">
    private Long id;
    private Long skillId;
    private Long agentId;
    private String requestNo;
    private String inputText;
    private String outputText;
    private Integer status;
    private Integer latencyMs;
    private Integer tokenUsage;
    private LocalDateTime calledAt;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    // <gen:end key="vo-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}