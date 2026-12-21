package com.agent_skill_hub.entity;

import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_skill_hub.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 调用记录
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("call_record")
public class CallRecord extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 技能ID
     */
    private Long skillId;

    /**
     * 智能体ID
     */
    private Long agentId;

    /**
     * 请求编号
     */
    private String requestNo;

    /**
     * 输入内容
     */
    private String inputText;

    /**
     * 输出内容
     */
    private String outputText;

    /**
     * 调用状态
     */
    private Integer status;

    /**
     * 耗时毫秒
     */
    private Integer latencyMs;

    /**
     * 令牌用量
     */
    private Integer tokenUsage;

    /**
     * 调用时间
     */
    private LocalDateTime calledAt;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}