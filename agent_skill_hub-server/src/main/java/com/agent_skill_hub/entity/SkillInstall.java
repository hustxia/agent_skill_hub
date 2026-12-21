package com.agent_skill_hub.entity;

import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_skill_hub.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 技能安装
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("skill_install")
public class SkillInstall extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 技能ID
     */
    private Long skillId;

    /**
     * 安装版本
     */
    private String versionNo;

    /**
     * 设备ID
     */
    private Long deviceId;

    /**
     * 客户端类型
     */
    private String clientType;

    /**
     * 安装时间
     */
    private LocalDateTime installedAt;

    /**
     * 状态
     */
    private Integer status;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}