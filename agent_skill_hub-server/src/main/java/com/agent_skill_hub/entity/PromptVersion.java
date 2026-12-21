package com.agent_skill_hub.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_skill_hub.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 模板版本
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("prompt_version")
public class PromptVersion extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 模板ID
     */
    private Long templateId;

    /**
     * 版本号
     */
    private String versionNo;

    /**
     * 版本内容
     */
    private String content;

    /**
     * 变更说明
     */
    private String changeNote;

    /**
     * 是否当前版本
     */
    private Integer isActive;

    /**
     * 操作人
     */
    private String operatorName;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}