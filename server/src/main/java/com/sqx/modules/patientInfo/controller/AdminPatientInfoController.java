package com.sqx.modules.patientInfo.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.sqx.common.utils.Result;
import com.sqx.modules.app.annotation.Login;
import com.sqx.modules.patientInfo.entity.PatientInfo;
import com.sqx.modules.patientInfo.service.IPatientInfoService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

/**
 * 病情档案-管理端
 *
 * @author wuChang
 * @since 2023-09-12
 */
@RestController
@RequestMapping("/admin/patientInfo/")
@Api(value = "病情档案-管理端", tags = {"病情档案-管理端"})
public class AdminPatientInfoController {
    @Autowired
    private IPatientInfoService iPatientInfoService;

    /**
     * 新增或修改病情档案
     * @param patientInfo
     * @return
     */
    @ApiOperation("新增或修改病情档案")
    @PostMapping(value = "savePatientInfo")
    public Result savePatientInfo(PatientInfo patientInfo) {
        return iPatientInfoService.savePatientInfo(patientInfo);
    }

    /**
     * 获取病情档案列表
     * @param page 第几页
     * @param limit 第几条
     * @param patientInfo 病情档案
     * @return PatientInfo
     */
    @ApiOperation("获取病情档案列表")
    @GetMapping(value = "getPatientList")
    public Result getPatientList(Integer page,Integer limit,PatientInfo patientInfo){
        return Result.success().put("data", iPatientInfoService.getPatientInfoList(page, limit, patientInfo));
    }

    /**
     * 获取指定用户的病情档案
     *
     * @param userId 用户id
     * @return PatientInfo
     */
    @ApiOperation("获取我的病情档案")
    @PostMapping(value = "getMyPatientInfo")
    public Result getMyPatientInfo(Long userId) {
        return Result.success().put("data", iPatientInfoService.getOne(new QueryWrapper<PatientInfo>().eq("user_id", userId)));
    }

    /**
     * 删除病情档案
     * @param patientId 信息id
     * @return
     */
    @ApiOperation("删除病情档案")
    @PostMapping(value = "deletePatientInfo")
    public Result deletePatientInfo(Long patientId) {
        return iPatientInfoService.deletePatientInfo(null, patientId);
    }
}
