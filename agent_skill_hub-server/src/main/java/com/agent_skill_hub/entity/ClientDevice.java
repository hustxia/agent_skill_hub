package com.agent_skill_hub.entity;

import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_skill_hub.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 客户端设备
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("client_device")
public class ClientDevice extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 设备编号
     */
    private String deviceCode;

    /**
     * 设备名称
     */
    private String deviceName;

    /**
     * 客户端类型
     */
    private String clientType;

    /**
     * 系统版本
     */
    private String osVersion;

    /**
     * 最近在线
     */
    private LocalDateTime lastOnline;

    /**
     * 状态
     */
    private Integer status;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}