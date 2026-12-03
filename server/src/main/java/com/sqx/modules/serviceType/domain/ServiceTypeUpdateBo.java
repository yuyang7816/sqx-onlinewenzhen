package com.sqx.modules.serviceType.domain;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author chengming
 * @since 2025/1/15
 */
@Data
public class ServiceTypeUpdateBo {

    private Long id;

    /**
     * 名称
     */
    private String name;

    /**
     * 描述
     */
    private String remark;

    /**
     * 图标
     */
    private String img;

    /**
     * 默认金额
     */
    private BigDecimal defaultAmount;

    /**
     * 默认时长
     */
    private Integer defaultMinute;
}
