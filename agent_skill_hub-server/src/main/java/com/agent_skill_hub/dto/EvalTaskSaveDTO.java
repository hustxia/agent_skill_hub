package com.agent_skill_hub.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 评测任务保存 DTO（新增/修改）
 */
@Data
public class EvalTaskSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 128, message = "任务名称长度不能超过128")
    private String taskName;
    private Long datasetId;
    @Size(max = 32, message = "技能版本长度不能超过32")
    private String skillVersion;
    @Size(max = 64, message = "评测模型长度不能超过64")
    private String modelName;
    private Integer status;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private BigDecimal score;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}