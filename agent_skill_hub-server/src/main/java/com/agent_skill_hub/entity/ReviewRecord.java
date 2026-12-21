package com.agent_skill_hub.entity;

import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_skill_hub.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 审核记录
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("review_record")
public class ReviewRecord extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 提交单ID
     */
    private Long submissionId;

    /**
     * 审核人
     */
    private String reviewer;

    /**
     * 审核结果
     */
    private String result;

    /**
     * 审核意见
     */
    private String comment;

    /**
     * 审核时间
     */
    private LocalDateTime reviewedAt;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}