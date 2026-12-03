package com.sqx.modules.statistics.domain.bo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author chengming
 * @since 2025/2/5
 */
@Data
public class ChartStatisticsBO {

    /**
     * 起始时间
     */
    @ApiModelProperty("起始时间")
    private String startTime;

    /**
     * 结束时间
     */
    @ApiModelProperty("结束时间")
    private String endTime;
}
