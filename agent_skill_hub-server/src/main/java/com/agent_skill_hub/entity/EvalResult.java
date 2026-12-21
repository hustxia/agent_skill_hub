package com.agent_skill_hub.entity;

import java.math.BigDecimal;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_skill_hub.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 评测结果
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("eval_result")
public class EvalResult extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 任务ID
     */
    private Long taskId;

    /**
     * 用例ID
     */
    private Long caseId;

    /**
     * 实际输出
     */
    private String outputText;

    /**
     * 得分
     */
    private BigDecimal score;

    /**
     * 是否通过
     */
    private Integer passed;

    /**
     * 耗时毫秒
     */
    private Integer latencyMs;

    /**
     * 错误信息
     */
    private String errorMsg;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}