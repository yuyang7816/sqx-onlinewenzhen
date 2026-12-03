package com.sqx.modules.statistics.service;

import com.sqx.common.utils.Result;
import com.sqx.modules.statistics.domain.bo.ChartStatisticsBO;
import com.sqx.modules.statistics.domain.bo.StatisticsBO;

/**
 * @author chengming
 * @since 2025/1/6
 */
public interface StatisticsService {
    Result aggregate(Long userId);

    Result userStatistics();

    Result orderStatistics(StatisticsBO statisticsBo);

    Result userTypeStatistics(StatisticsBO statisticsBo);

    Result orderLineChartStatistics(ChartStatisticsBO chartStatisticsBO);

    Result userLineChartStatistics(ChartStatisticsBO chartStatisticsBO);
}
