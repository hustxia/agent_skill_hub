package com.agent_skill_hub.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_skill_hub.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 工作流节点
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("flow_node")
public class FlowNode extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 工作流ID
     */
    private Long flowId;

    /**
     * 节点标识
     */
    private String nodeKey;

    /**
     * 节点类型
     */
    private String nodeType;

    /**
     * 节点名称
     */
    private String nodeName;

    /**
     * 关联技能
     */
    private Long skillId;

    /**
     * 节点配置
     */
    private String configJson;

    /**
     * X坐标
     */
    private Integer posX;

    /**
     * Y坐标
     */
    private Integer posY;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}