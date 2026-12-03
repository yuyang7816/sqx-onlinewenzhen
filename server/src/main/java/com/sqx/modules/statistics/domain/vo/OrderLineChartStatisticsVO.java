package com.sqx.modules.statistics.domain.vo;

import lombok.Data;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * @author chengming
 * @since 2025/1/22
 */
@Data
public class OrderLineChartStatisticsVO {

    /**
     * 日期列表
     */
    private List<String> dateList;

    /**
     *  订单数量列表
     */
    private List<Long> orderNumList;

    /**
     * 订单金额列表
     */
    private List<BigDecimal> orderAmountList;

    // 订单状态 0待支付 1待接单 2问诊中 3已完成 4已取消
    /**
     * 待支付订单数量列表
     */
    private List<Long> waitPayOrderNumList;

    /**
     * 待支付订单数量列表
     */
    private List<Long> pendingOrderNumList;

    /**
     * 问诊中订单数量列表
     */
    private List<Long> underwayOrderNumList;

    /**
     * 已完成订单数量列表
     */
    private List<Long> completedOrderNumList;

    /**
     * 已取消订单数量列表
     */
    private List<Long> cancelOrderNumList;
}
