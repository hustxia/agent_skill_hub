package com.agent_skill_hub.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 每日指标保存 DTO（新增/修改）
 */
@Data
public class MetricDailySaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    private LocalDate statDate;
    private Integer newSkills;
    private Integer activeAgents;
    private Integer totalCalls;
    private BigDecimal successRate;
    private Integer avgLatency;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}