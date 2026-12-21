package com.agent_skill_hub.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_skill_hub.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 评测集
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("eval_dataset")
public class EvalDataset extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 评测集名称
     */
    private String datasetName;

    /**
     * 关联技能
     */
    private Long skillId;

    /**
     * 评测集说明
     */
    private String description;

    /**
     * 用例数量
     */
    private Integer caseCount;

    /**
     * 状态
     */
    private Integer status;

    /**
     * 负责人
     */
    private String owner;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}