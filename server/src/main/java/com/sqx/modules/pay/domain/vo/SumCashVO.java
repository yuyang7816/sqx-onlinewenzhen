package com.sqx.modules.pay.domain.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author chengming
 * @since 2025/1/16
 */
@Data
public class SumCashVO {

    @ApiModelProperty("正在提现金额")
    private BigDecimal withdrawingAmount;

    @ApiModelProperty("已提现金额")
    private BigDecimal withdrawedAmount;

    @ApiModelProperty("当前余额")
    private BigDecimal currAmount;

    @ApiModelProperty("累计金额")
    private BigDecimal accAmount;
}
