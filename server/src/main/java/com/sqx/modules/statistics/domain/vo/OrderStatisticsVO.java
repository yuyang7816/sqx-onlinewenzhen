package com.sqx.modules.statistics.domain.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author chengming
 * @since 2025/1/20
 */
@Data
public class OrderStatisticsVO {

    @ApiModelProperty("订单统计")
    private OrderVO orderVO;

    @ApiModelProperty("金额统计")
    private AmountVO amountVO;

    @Data
    public static class OrderVO {
        @ApiModelProperty("总订单数")
        private Long allNum;

        @ApiModelProperty("等待支付订单数")
        private Long waitPayNum;

        @ApiModelProperty("待接单订单数")
        private Long pendingNum;

        @ApiModelProperty("问诊中订单数")
        private Long underwayNum;

        @ApiModelProperty("已完成订单数")
        private Long completeNum;

        @ApiModelProperty("已取消订单数")
        private Long cancelNum;
    }

    @Data
    public static class AmountVO {
        @ApiModelProperty("总金额")
        private BigDecimal allAmount;

        @ApiModelProperty("等待支付金额")
        private BigDecimal waitPayAmount;

        @ApiModelProperty("待接单金额")
        private BigDecimal pendingAmount;

        @ApiModelProperty("问诊中金额")
        private BigDecimal underwayAmount;

        @ApiModelProperty("已完成金额")
        private BigDecimal completeAmount;

        @ApiModelProperty("已取消金额")
        private BigDecimal cancelAmount;
    }
}
