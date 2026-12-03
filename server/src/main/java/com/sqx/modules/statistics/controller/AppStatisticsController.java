package com.sqx.modules.statistics.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.app.annotation.Login;
import com.sqx.modules.statistics.service.StatisticsService;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author chengming
 * @since 2025/1/6
 */
@RestController
@RequestMapping("/app/statistics")
public class AppStatisticsController {
    @Autowired
    private StatisticsService statisticsService;

    @ApiOperation("我的页面数据统计")
    @Login
    @GetMapping("aggregate")
    public Result aggregate(@RequestAttribute("userId") Long userId) {
        return statisticsService.aggregate(userId);
    }

}
