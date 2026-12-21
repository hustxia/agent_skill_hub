package com.agent_skill_hub.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_skill_hub.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 评测任务
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("eval_task")
public class EvalTask extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 任务名称
     */
    private String taskName;

    /**
     * 评测集ID
     */
    private Long datasetId;

    /**
     * 技能版本
     */
    private String skillVersion;

    /**
     * 评测模型
     */
    private String modelName;

    /**
     * 任务状态
     */
    private Integer status;

    /**
     * 开始时间
     */
    private LocalDateTime startTime;

    /**
     * 结束时间
     */
    private LocalDateTime endTime;

    /**
     * 综合得分
     */
    private BigDecimal score;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}