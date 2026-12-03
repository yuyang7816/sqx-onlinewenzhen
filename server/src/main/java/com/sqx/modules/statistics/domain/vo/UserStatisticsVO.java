package com.sqx.modules.statistics.domain.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author chengming
 * @since 2025/1/20
 */
@Data
public class UserStatisticsVO {

    @ApiModelProperty("用户统计")
    private UserNumVO userNumVO;

    @ApiModelProperty("充值统计")
    private RechargeVO rechargeVO;

    @Data
    public static class UserNumVO {
        @ApiModelProperty("总用户数")
        private Long allNum;

        @ApiModelProperty("本日增长用户数")
        private Long todayIncrNum;

        @ApiModelProperty("本月增长用户数")
        private Long monthIncrNum;

        @ApiModelProperty("本年增长用户数")
        private Long yearIncrNum;
    }

    @Data
    public static class RechargeVO {
        @ApiModelProperty("总充值")
        private BigDecimal allAmount;

        @ApiModelProperty("本日充值")
        private BigDecimal todayAmount;

        @ApiModelProperty("本月充值")
        private BigDecimal monthAmount;

        @ApiModelProperty("本年充值")
        private BigDecimal yearAmount;
    }
}
