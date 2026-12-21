package com.agent_skill_hub.entity;

import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_skill_hub.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 工作流执行
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("flow_run")
public class FlowRun extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 工作流ID
     */
    private Long flowId;

    /**
     * 执行编号
     */
    private String runNo;

    /**
     * 输入参数
     */
    private String inputJson;

    /**
     * 输出结果
     */
    private String outputJson;

    /**
     * 执行状态
     */
    private Integer status;

    /**
     * 开始时间
     */
    private LocalDateTime startTime;

    /**
     * 结束时间
     */
    private LocalDateTime endTime;

    /**
     * 耗时毫秒
     */
    private Integer durationMs;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}