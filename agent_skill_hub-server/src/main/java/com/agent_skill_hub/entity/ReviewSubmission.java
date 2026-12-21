package com.agent_skill_hub.entity;

import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_skill_hub.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 审核提交
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("review_submission")
public class ReviewSubmission extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 技能ID
     */
    private Long skillId;

    /**
     * 版本号
     */
    private String versionNo;

    /**
     * 提交人
     */
    private String submitter;

    /**
     * 提交说明
     */
    private String submitNote;

    /**
     * 审核状态
     */
    private Integer status;

    /**
     * 提交时间
     */
    private LocalDateTime submittedAt;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}