package com.agent_skill_hub.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_skill_hub.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 工作流定义
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("flow_definition")
public class FlowDefinition extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 流程编码
     */
    private String flowCode;

    /**
     * 工作流名称
     */
    private String flowName;

    /**
     * 流程说明
     */
    private String description;

    /**
     * 流程图定义
     */
    private String graphJson;

    /**
     * 版本号
     */
    private String versionNo;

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