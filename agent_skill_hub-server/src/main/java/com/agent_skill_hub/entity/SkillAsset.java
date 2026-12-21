package com.agent_skill_hub.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_skill_hub.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 技能资产
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("skill_asset")
public class SkillAsset extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 技能编码
     */
    private String skillCode;

    /**
     * 技能名称
     */
    private String skillName;

    /**
     * 所属分类
     */
    private Long categoryId;

    /**
     * 技能简介
     */
    private String summary;

    /**
     * 技能详情
     */
    private String description;

    /**
     * 作者
     */
    private String author;

    /**
     * 最新版本
     */
    private String latestVersion;

    /**
     * 开源协议
     */
    private String license;

    /**
     * 状态
     */
    private Integer status;

    /**
     * 安装次数
     */
    private Integer installCount;

    /**
     * 调用次数
     */
    private Integer callCount;

    /**
     * 综合评分
     */
    private BigDecimal rating;

    /**
     * 标签
     */
    private String tags;

    /**
     * 发布时间
     */
    private LocalDateTime publishedAt;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}