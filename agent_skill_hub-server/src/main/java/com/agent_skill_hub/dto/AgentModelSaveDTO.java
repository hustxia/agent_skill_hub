package com.agent_skill_hub.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 模型配置保存 DTO（新增/修改）
 */
@Data
public class AgentModelSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 64, message = "模型名称长度不能超过64")
    private String modelName;
    @Size(max = 64, message = "模型提供商长度不能超过64")
    private String provider;
    @Size(max = 256, message = "接口地址长度不能超过256")
    private String baseUrl;
    @Size(max = 256, message = "访问密钥长度不能超过256")
    private String apiKey;
    private Integer maxTokens;
    private BigDecimal temperature;
    private Integer status;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}