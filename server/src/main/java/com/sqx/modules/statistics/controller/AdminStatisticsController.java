package com.sqx.modules.statistics.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.statistics.domain.bo.ChartStatisticsBO;
import com.sqx.modules.statistics.domain.bo.StatisticsBO;
import com.sqx.modules.statistics.service.StatisticsService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author chengming
 * @since 2025/1/6
 */
@Api(value = "管理端-首页统计", tags = {"管理端-首页统计"})
@RestController
@RequestMapping("/admin/statistics")
public class AdminStatisticsController {
    @Autowired
    private StatisticsService statisticsService;

    /**
     * 用户和充值统计
     * @return
     */
    @ApiOperation("用户和充值统计")
    @GetMapping("userStatistics")
    public Result userStatistics() {
        return statisticsService.userStatistics();
    }

    @ApiOperation("订单统计")
    @GetMapping("orderStatistics")
    public Result orderStatistics(StatisticsBO statisticsBo){
        return statisticsService.orderStatistics(statisticsBo);
    }

    @ApiOperation("用户类型统计")
    @GetMapping("userTypeStatistics")
    public Result userTypeStatistics(StatisticsBO statisticsBo){
        return statisticsService.userTypeStatistics(statisticsBo);
    }

    @ApiOperation("订单折线图统计")
    @GetMapping("orderLineChartStatistics")
    public Result orderLineChartStatistics(@Validated ChartStatisticsBO chartStatisticsBO){
        return statisticsService.orderLineChartStatistics(chartStatisticsBO);
    }

    @ApiOperation("用户折线图统计")
    @GetMapping("userLineChartStatistics")
    public Result userLineChartStatistics(@Validated ChartStatisticsBO chartStatisticsBO) {
        return statisticsService.userLineChartStatistics(chartStatisticsBO);
    }

}
