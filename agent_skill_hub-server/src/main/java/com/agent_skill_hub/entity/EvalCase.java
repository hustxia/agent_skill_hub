package com.agent_skill_hub.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_skill_hub.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 评测用例
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("eval_case")
public class EvalCase extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 评测集ID
     */
    private Long datasetId;

    /**
     * 输入内容
     */
    private String inputText;

    /**
     * 期望输出
     */
    private String expectedOutput;

    /**
     * 评分规则
     */
    private String scoringRule;

    /**
     * 难度
     */
    private String difficulty;

    /**
     * 标签
     */
    private String tags;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}