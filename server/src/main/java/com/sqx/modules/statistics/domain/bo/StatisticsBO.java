package com.sqx.modules.statistics.domain.bo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * @author chengming
 * @since 2025/1/20
 */
@Data
public class StatisticsBO {

    @ApiModelProperty("统计类型 1：按日统计 2：按月统计 3：按年统计 4: 按周统计")
    @NotNull(message = "统计类型不能为空")
    private Integer statisticsType;

    @ApiModelProperty("统计日期 格式：yyyy-MM-dd")
    private String statisticsDate;
}
