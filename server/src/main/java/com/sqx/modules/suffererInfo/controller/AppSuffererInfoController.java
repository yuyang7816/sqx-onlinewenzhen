package com.sqx.modules.suffererInfo.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.app.annotation.Login;
import com.sqx.modules.suffererInfo.entity.SuffererInfo;
import com.sqx.modules.suffererInfo.service.ISuffererInfoService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

/**
 * 患者信息-用户端
 *
 * @author wuChang
 * @since 2023-09-15
 */
@RestController
@RequestMapping("/app/suffererInfo/")
@Api(value = "患者信息-用户端", tags = {"患者信息-用户端"})
public class AppSuffererInfoController {
    @Autowired
    private ISuffererInfoService iSuffererInfoService;

    /**
     * 新增或修改患者信息
     *
     * @param suffererInfo 患者信息
     * @return
     */
    @Login
    @ApiOperation("新增或修改患者信息")
    @PostMapping(value = "saveSuffererInfo")
    public Result saveSuffererInfo(@RequestAttribute("userId") Long userId, SuffererInfo suffererInfo) {
        suffererInfo.setUserId(userId);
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
    @Login
    @ApiOperation("获取改患者信息列表")
    @GetMapping(value = "getSuffererInfoList")
    public Result getSuffererInfoList(@RequestAttribute("userId") Long userId, Integer page, Integer limit, SuffererInfo suffererInfo) {
        suffererInfo.setUserId(userId);
        return Result.success().put("data", iSuffererInfoService.getSuffererInfoList(page, limit, suffererInfo));
    }

    /**
     * 删除患者信息
     *
     * @param infoId 信息id
     * @return
     */
    @Login
    @ApiOperation("删除患者信息")
    @PostMapping(value = "deleteSufferer")
    public Result deleteSufferer(@RequestAttribute("userId") Long userId, Long infoId) {
        SuffererInfo suffererInfo = iSuffererInfoService.getById(infoId);
        if (!suffererInfo.getUserId().equals(userId)) {
            return Result.error("您无权操作");
        }
        return iSuffererInfoService.removeById(infoId) ? Result.success() : Result.error();
    }

    /**
     * 获取患者信息详情
     *
     * @param infoId 信息id
     * @return
     */
    @ApiOperation("获取患者信息详情")
    @GetMapping(value = "getSuffererInfo")
    public Result getSuffererInfo(Long infoId) {
        return Result.success().put("data", iSuffererInfoService.getById(infoId));
    }
}
