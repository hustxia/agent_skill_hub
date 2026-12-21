package com.agent_skill_hub.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 榜单排名保存 DTO（新增/修改）
 */
@Data
public class RankBoardSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 32, message = "榜单类型长度不能超过32")
    private String boardType;
    private Integer rankNo;
    private Long skillId;
    private BigDecimal score;
    @Size(max = 32, message = "统计周期长度不能超过32")
    private String period;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}