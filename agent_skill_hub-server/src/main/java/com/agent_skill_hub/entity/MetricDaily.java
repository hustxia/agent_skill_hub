package com.agent_skill_hub.entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_skill_hub.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 每日指标
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("metric_daily")
public class MetricDaily extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 统计日期
     */
    private LocalDate statDate;

    /**
     * 新增技能数
     */
    private Integer newSkills;

    /**
     * 活跃智能体数
     */
    private Integer activeAgents;

    /**
     * 总调用量
     */
    private Integer totalCalls;

    /**
     * 成功率
     */
    private BigDecimal successRate;

    /**
     * 平均耗时
     */
    private Integer avgLatency;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}