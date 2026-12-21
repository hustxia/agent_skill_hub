package com.agent_skill_hub.entity;

import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_skill_hub.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 技能版本
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("skill_version")
public class SkillVersion extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 技能ID
     */
    private Long skillId;

    /**
     * 版本号
     */
    private String versionNo;

    /**
     * 更新说明
     */
    private String changelog;

    /**
     * 包路径
     */
    private String packagePath;

    /**
     * 包大小
     */
    private Integer packageSize;

    /**
     * 校验和
     */
    private String checksum;

    /**
     * 状态
     */
    private Integer status;

    /**
     * 发布时间
     */
    private LocalDateTime publishedAt;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}