package com.agent_skill_hub.entity;

import java.time.LocalDate;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_skill_hub.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 调用统计
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("call_stat")
public class CallStat extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 统计日期
     */
    private LocalDate statDate;

    /**
     * 技能ID
     */
    private Long skillId;

    /**
     * 调用次数
     */
    private Integer callCount;

    /**
     * 成功次数
     */
    private Integer successCount;

    /**
     * 失败次数
     */
    private Integer failCount;

    /**
     * 平均耗时
     */
    private Integer avgLatency;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}