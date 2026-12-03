package com.sqx.modules.doctorMoney.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.app.annotation.Login;
import com.sqx.modules.doctorMoney.entity.DoctorMoney;
import com.sqx.modules.doctorMoney.service.IDoctorMoneyService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.java.Log;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.stereotype.Controller;

import java.math.BigDecimal;

/**
 * 服务价格-用户端
 *
 * @author wuChang
 * @since 2023-09-19
 */
@RestController
@Api(value = "服务价格-用户端", tags = {"服务价格-用户端"})
@RequestMapping("/app/doctorMoney/")
public class AppDoctorMoneyController {
    @Autowired
    private IDoctorMoneyService iDoctorMoneyService;

    /**
     * 新增或修改服务价格
     *
     * @param doctorMoney
     * @return
     */
    @Login
    @ApiOperation("新增或修改服务价格")
    @PostMapping(value = "saveDoctorMoney")
    public Result saveDoctorMoney(@RequestAttribute("userId") Long userId, DoctorMoney doctorMoney) {
        doctorMoney.setUserId(userId);
        return iDoctorMoneyService.saveDoctorMoney(doctorMoney);
    }

    /**
     * 获取服务价格列表
     *
     * @param page        第几页
     * @param limit       多少条
     * @param doctorMoney
     * @return
     */
    @Login
    @ApiOperation("获取改服务价格列表")
    @GetMapping(value = "getDoctorMoneyList")
    public Result getDoctorMoneyList(@RequestAttribute("userId") Long userId, Integer page, Integer limit, DoctorMoney doctorMoney) {
        doctorMoney.setUserId(userId);
        return Result.success().put("data", iDoctorMoneyService.getDoctorMoneyList(page, limit, doctorMoney));
    }

    /**
     * 删除价格
     *
     * @param serviceId 服务id
     * @return
     */
    @Login
    @ApiOperation("删除价格")
    @PostMapping(value = "deleteDoctorMoney")
    public Result deleteDoctorMoney(Long serviceId) {
        return iDoctorMoneyService.removeById(serviceId) ? Result.success() : Result.error();
    }
}
