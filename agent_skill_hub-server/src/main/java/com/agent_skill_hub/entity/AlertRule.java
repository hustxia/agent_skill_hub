package com.agent_skill_hub.entity;

import java.math.BigDecimal;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_skill_hub.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 告警规则
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("alert_rule")
public class AlertRule extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 规则名称
     */
    private String ruleName;

    /**
     * 监控指标
     */
    private String metric;

    /**
     * 阈值
     */
    private BigDecimal threshold;

    /**
     * 比较符
     */
    private String compareOp;

    /**
     * 告警级别
     */
    private String alertLevel;

    /**
     * 通知渠道
     */
    private String notifyChannel;

    /**
     * 是否启用
     */
    private Integer isEnabled;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}