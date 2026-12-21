package com.agent_skill_hub.dto;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 评测用例保存 DTO（新增/修改）
 */
@Data
public class EvalCaseSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    private Long datasetId;
    private String inputText;
    private String expectedOutput;
    @Size(max = 256, message = "评分规则长度不能超过256")
    private String scoringRule;
    @Size(max = 32, message = "难度长度不能超过32")
    private String difficulty;
    @Size(max = 256, message = "标签长度不能超过256")
    private String tags;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}