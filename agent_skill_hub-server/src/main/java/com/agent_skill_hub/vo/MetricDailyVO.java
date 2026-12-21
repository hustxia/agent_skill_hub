package com.agent_skill_hub.vo;

import lombok.Data;
import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * 每日指标 VO
 */
@Data
public class MetricDailyVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="vo-fields">
    private Long id;
    private LocalDate statDate;
    private Integer newSkills;
    private Integer activeAgents;
    private Integer totalCalls;
    private BigDecimal successRate;
    private Integer avgLatency;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    // <gen:end key="vo-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}