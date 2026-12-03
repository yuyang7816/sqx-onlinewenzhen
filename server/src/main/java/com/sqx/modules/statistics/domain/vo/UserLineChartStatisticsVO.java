package com.sqx.modules.statistics.domain.vo;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

/**
 * @author chengming
 * @since 2025/1/22
 */
@Data
public class UserLineChartStatisticsVO {

    /**
     * 日期列表
     */
    private List<String> dateList;

    /**
     * 新增用户列表
     */
    private List<Long> userNumList;

    /**
     * 新增医生列表
     */
    private List<Long> doctorNumList;

}
