package com.sqx.modules.suffererInfo.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.suffererInfo.entity.SuffererInfo;
import com.sqx.modules.suffererInfo.service.ISuffererInfoService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RestController;

/**
 * 患者信息-管理端
 *
 * @author wuChang
 * @since 2023-09-15
 */
@RestController
@RequestMapping("/admin/suffererInfo/")
@Api(value = "患者信息-管理端", tags = {"患者信息-管理端"})
public class AdminSuffererInfoController {
    @Autowired
    private ISuffererInfoService iSuffererInfoService;

    /**
     * 新增或修改患者信息
     *
     * @param suffererInfo 患者信息
     * @return
     */
    @ApiOperation("新增或修改患者信息")
    @PostMapping(value = "saveSuffererInfo")
    public Result saveSuffererInfo(SuffererInfo suffererInfo) {
        return iSuffererInfoService.saveSuffererInfo(suffererInfo);
    }

    /**
     * 获取患者信息列表
     *
     * @param page         第几页
     * @param limit        多少条
     * @param suffererInfo 患者信息
     * @return
     */
    @ApiOperation("获取改患者信息列表")
    @GetMapping(value = "getSuffererInfoList")
    public Result getSuffererInfoList(Integer page, Integer limit, SuffererInfo suffererInfo) {

        return Result.success().put("data", iSuffererInfoService.getSuffererInfoList(page, limit, suffererInfo));
    }

    /**
     * 删除患者信息
     *
     * @param infoId 信息id
     * @return
     */
    @ApiOperation("删除患者信息")
    @PostMapping(value = "deleteSufferer")
    public Result deleteSufferer(Long infoId) {
        return iSuffererInfoService.removeById(infoId) ? Result.success() : Result.error();
    }

    @ApiOperation("我的患者")
    @GetMapping("mySuffererList")
    public Result mySuffererList(Integer page, Integer limit, Long userId) {
        return iSuffererInfoService.mySuffererList(page, limit, userId);
    }

    @ApiOperation("医生的患者")
    @GetMapping("doctorSufferList")
    public Result doctorSufferList(Integer page, Integer limit, Long doctorId, String sufferName) {
        return iSuffererInfoService.doctorSufferList(page, limit, doctorId, sufferName);
    }
}
