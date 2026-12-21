package com.agent_skill_hub.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Size;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 客户端设备保存 DTO（新增/修改）
 */
@Data
public class ClientDeviceSaveDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    // <gen:begin key="dto-fields">
    /**
     * 主键，新增时为空
     */
    private Long id;

    @Size(max = 64, message = "设备编号长度不能超过64")
    private String deviceCode;
    @Size(max = 128, message = "设备名称长度不能超过128")
    private String deviceName;
    @Size(max = 32, message = "客户端类型长度不能超过32")
    private String clientType;
    @Size(max = 64, message = "系统版本长度不能超过64")
    private String osVersion;
    private LocalDateTime lastOnline;
    private Integer status;
    // <gen:end key="dto-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}