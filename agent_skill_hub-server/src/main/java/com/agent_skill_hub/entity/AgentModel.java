package com.agent_skill_hub.entity;

import java.math.BigDecimal;

import com.baomidou.mybatisplus.annotation.TableName;
import com.agent_skill_hub.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 模型配置
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("agent_model")
public class AgentModel extends BaseEntity {

    // <gen:begin key="entity-fields">
    /**
     * 模型名称
     */
    private String modelName;

    /**
     * 模型提供商
     */
    private String provider;

    /**
     * 接口地址
     */
    private String baseUrl;

    /**
     * 访问密钥
     */
    private String apiKey;

    /**
     * 最大令牌数
     */
    private Integer maxTokens;

    /**
     * 温度参数
     */
    private BigDecimal temperature;

    /**
     * 状态
     */
    private Integer status;

    // <gen:end key="entity-fields">
    // ===== 以下为手写区：写在 gen:end 之后的内容，重新生成不会被覆盖 =====
}