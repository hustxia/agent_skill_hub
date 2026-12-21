package com.agent_skill_hub.dto;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 分发渠道保存 DTO（新增/修改）
 */
@Data
public class DistChannelSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 64, message = "渠道编码长度不能超过64")
    private String channelCode;
    @Size(max = 128, message = "渠道名称长度不能超过128")
    private String channelName;
    @Size(max = 32, message = "渠道类型长度不能超过32")
    private String channelType;
    @Size(max = 512, message = "渠道说明长度不能超过512")
    private String description;
    private Integer status;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}