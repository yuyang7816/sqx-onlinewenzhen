package com.sqx.modules.patientInfo.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.sqx.common.utils.Result;
import com.sqx.modules.app.annotation.Login;
import com.sqx.modules.patientInfo.entity.PatientInfo;
import com.sqx.modules.patientInfo.service.IPatientInfoService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RestController;

/**
 * 病情档案-用户端
 *
 * @author wuChang
 * @since 2023-09-12
 */
@RestController
@RequestMapping("/app/patientInfo/")
@Api(value = "病情档案-用户端", tags = {"病情档案-用户端"})
public class AppPatientInfoController {
    @Autowired
    private IPatientInfoService iPatientInfoService;

    /**
     * 新增或修改病情档案
     */
    @Login
    @ApiOperation("新增或修改病情档案")
    @PostMapping(value = "savePatientInfo")
    public Result savePatientInfo(@RequestAttribute("userId") Long userId, PatientInfo patientInfo) {
        patientInfo.setUserId(userId);
        return iPatientInfoService.savePatientInfo(patientInfo);
    }

    /**
     * 获取我的病情档案
     *
     * @param userId
     * @return PatientInfo
     */
    @Login
    @ApiOperation("获取我的病情档案")
    @PostMapping(value = "getMyPatientInfo")
    public Result getMyPatientInfo(@RequestAttribute("userId") Long userId) {
        return Result.success().put("data", iPatientInfoService.getOne(new QueryWrapper<PatientInfo>().eq("user_id", userId)));
    }

    /**
     * 删除病情档案
     *
     * @param patientId 信息id
     * @return PatientInfo
     */
    @Login
    @ApiOperation("删除病情档案")
    @PostMapping(value = "deletePatientInfo")
    public Result deletePatientInfo(@RequestAttribute("userId") Long userId, Long patientId) {
        return iPatientInfoService.deletePatientInfo(userId, patientId);
    }
}
