package com.sqx.modules.doctorTime.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.sqx.common.utils.Result;
import com.sqx.modules.app.annotation.Login;
import com.sqx.modules.doctorTime.entity.DoctorTime;
import com.sqx.modules.doctorTime.service.IDoctorTimeService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.java.Log;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.stereotype.Controller;

import javax.print.Doc;

/**
 * 预约时间配置-用户端
 *
 * @author wuChang
 * @since 2023-09-12
 */
@RestController
@Api(value = "预约时间配置-用户端", tags = {"预约时间配置-用户端"})
@RequestMapping("/app/doctorTime/")
public class AppDoctorTimeController {
    @Autowired
    private IDoctorTimeService iDoctorTimeService;

    /**
     * 新增或修改预约时间配置
     * @param doctorTime
     * @return
     */
    @Login
    @ApiOperation("新增或修改预约时间配置")
    @PostMapping(value = "saveDoctorTime")
    public Result saveDoctorTime(@RequestAttribute("userId") Long userId, @RequestBody DoctorTime doctorTime) {
        doctorTime.setUserId(userId);
        return iDoctorTimeService.saveDoctorTime(doctorTime);
    }

    /**
     * 获取我的预约配置信息
     * @return
     */
    @Login
    @ApiOperation("获取我的预约配置信息")
    @GetMapping(value = "getMyDoctorInfo")
    public Result getMyDoctorInfo(@RequestAttribute("userId") Long userId) {
        return Result.success().put("data", iDoctorTimeService.list(new QueryWrapper<DoctorTime>().eq("user_id", userId).orderByAsc("sort")));
    }

    /**
     * 获取医生的预约配置信息
     * @return
     */
    @ApiOperation("获取医生的预约时间配置列表")
    @GetMapping(value = "getTimeList")
    public Result getTimeList( Long riderUserId,String dateTime) {
        return Result.success().put("data", iDoctorTimeService.getTimeList(riderUserId,dateTime));
    }
}
