package com.sqx.modules.statistics.domain;

import lombok.Data;

import java.time.LocalDate;

/**
 * @author chengming
 * @since 2025/1/22
 */
@Data
public class StartAndEndDateAo {

    /**
     * 起始时间
     */
    private LocalDate startDate;

    /**
     * 结束时间
     */
    private LocalDate endDate;
}
