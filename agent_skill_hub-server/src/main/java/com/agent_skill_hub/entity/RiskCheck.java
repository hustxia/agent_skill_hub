package com.agent_skill_hub.entity;

import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_skill_hub.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 合规检查
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("risk_check")
public class RiskCheck extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 技能ID
     */
    private Long skillId;

    /**
     * 检查类型
     */
    private String checkType;

    /**
     * 检查结果
     */
    private String checkResult;

    /**
     * 风险等级
     */
    private String riskLevel;

    /**
     * 检查详情
     */
    private String detail;

    /**
     * 检查时间
     */
    private LocalDateTime checkedAt;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}