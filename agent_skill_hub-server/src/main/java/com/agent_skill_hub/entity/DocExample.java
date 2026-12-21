package com.agent_skill_hub.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_skill_hub.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 使用示例
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("doc_example")
public class DocExample extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 关联技能
     */
    private Long skillId;

    /**
     * 示例标题
     */
    private String title;

    /**
     * 编程语言
     */
    private String language;

    /**
     * 示例代码
     */
    private String codeSnippet;

    /**
     * 示例说明
     */
    private String description;

    /**
     * 排序
     */
    private Integer sortNo;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}