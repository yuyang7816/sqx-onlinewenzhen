package com.sqx.modules.doctorTime.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.app.annotation.Login;
import com.sqx.modules.doctorTime.entity.DoctorTime;
import com.sqx.modules.doctorTime.service.IDoctorTimeService;
import com.sqx.modules.doctorTime.vo.DoctorTimeVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

/**
 * 预约时间配置-管理端
 *
 * @author wuChang
 * @since 2023-09-12
 */
@RestController
@Api(value = "预约时间配置-管理端", tags = {"预约时间配置-管理端"})
@RequestMapping("/admin/doctorTime/")
public class AdminDoctorTimeController {
    @Autowired
    private IDoctorTimeService iDoctorTimeService;

    /**
     * 新增或修改预约时间配置
     * @param doctorTime 预约信息
     * @return
     */
    @ApiOperation("新增或修改预约时间配置")
    @PostMapping(value = "saveDoctorTime")
    public Result saveDoctorTime(@RequestBody DoctorTime doctorTime) {
        return iDoctorTimeService.saveDoctorTime(doctorTime);
    }

    /**
     * 获取时间配置列表
     * @param page 第几页
     * @param limit 多少条
     * @param doctorTimeVo
     * @return
     */
    @ApiOperation("获取指定医生的时间配置列表")
    @GetMapping(value = "getDoctorTimeList")
    public Result getDoctorTimeList(Integer page, Integer limit, DoctorTimeVo doctorTimeVo) {

        return Result.success().put("data", iDoctorTimeService.getDoctorTimeList(page, limit, doctorTimeVo));
    }
}
