package com.agent_skill_hub.dto;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 提示词模板保存 DTO（新增/修改）
 */
@Data
public class PromptTemplateSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 64, message = "模板编码长度不能超过64")
    private String templateCode;
    @Size(max = 128, message = "模板名称长度不能超过128")
    private String templateName;
    @Size(max = 64, message = "适用场景长度不能超过64")
    private String scene;
    @Size(max = 64, message = "模型类型长度不能超过64")
    private String modelType;
    private String content;
    @Size(max = 512, message = "变量列表长度不能超过512")
    private String variables;
    @Size(max = 32, message = "当前版本长度不能超过32")
    private String versionNo;
    private Integer status;
    private Integer usageCount;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}