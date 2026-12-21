package com.agent_skill_hub.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_skill_hub.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 提示词模板
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("prompt_template")
public class PromptTemplate extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 模板编码
     */
    private String templateCode;

    /**
     * 模板名称
     */
    private String templateName;

    /**
     * 适用场景
     */
    private String scene;

    /**
     * 模型类型
     */
    private String modelType;

    /**
     * 模板内容
     */
    private String content;

    /**
     * 变量列表
     */
    private String variables;

    /**
     * 当前版本
     */
    private String versionNo;

    /**
     * 状态
     */
    private Integer status;

    /**
     * 使用次数
     */
    private Integer usageCount;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}