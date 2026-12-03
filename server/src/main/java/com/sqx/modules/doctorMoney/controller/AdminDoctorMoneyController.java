package com.sqx.modules.doctorMoney.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.app.annotation.Login;
import com.sqx.modules.doctorMoney.entity.DoctorMoney;
import com.sqx.modules.doctorMoney.service.IDoctorMoneyService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 服务价格-管理端
 *
 * @author wuChang
 * @since 2023-09-19
 */
@RestController
@Api(value = "服务价格-管理端", tags = {"服务价格-管理端"})
@RequestMapping("/admin/doctorMoney/")
public class AdminDoctorMoneyController {
    @Autowired
    private IDoctorMoneyService iDoctorMoneyService;

    /**
     * 新增或修改服务价格
     *
     * @param doctorMoney
     * @return
     */
    @ApiOperation("新增或修改服务价格")
    @PostMapping(value = "saveDoctorMoney")
    public Result saveDoctorMoney(DoctorMoney doctorMoney) {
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
    @ApiOperation("获取指定服务价格列表")
    @GetMapping(value = "getDoctorMoneyList")
    public Result getDoctorMoneyList(Integer page, Integer limit, DoctorMoney doctorMoney) {
        return Result.success().put("data", iDoctorMoneyService.getDoctorMoneyList(page, limit, doctorMoney));
    }

    /**
     * 删除价格
     *
     * @param serviceId 服务id
     * @return
     */
    @ApiOperation("删除价格")
    @PostMapping(value = "deleteDoctorMoney")
    public Result deleteDoctorMoney(Long serviceId) {
        return iDoctorMoneyService.removeById(serviceId) ? Result.success() : Result.error();
    }
}
