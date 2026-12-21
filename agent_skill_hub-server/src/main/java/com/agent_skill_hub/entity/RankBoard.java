package com.agent_skill_hub.entity;

import java.math.BigDecimal;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_skill_hub.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 榜单排名
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("rank_board")
public class RankBoard extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 榜单类型
     */
    private String boardType;

    /**
     * 排名
     */
    private Integer rankNo;

    /**
     * 技能ID
     */
    private Long skillId;

    /**
     * 榜单得分
     */
    private BigDecimal score;

    /**
     * 统计周期
     */
    private String period;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}