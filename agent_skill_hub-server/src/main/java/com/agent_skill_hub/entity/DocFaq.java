package com.agent_skill_hub.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_skill_hub.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 常见问题
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("doc_faq")
public class DocFaq extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 关联技能
     */
    private Long skillId;

    /**
     * 问题
     */
    private String question;

    /**
     * 回答
     */
    private String answer;

    /**
     * 排序
     */
    private Integer sortNo;

    /**
     * 有用次数
     */
    private Integer helpfulCount;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}