package com.sqx.modules.userCertification.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.sqx.common.utils.Result;
import com.sqx.modules.app.annotation.Login;
import com.sqx.modules.userCertification.entity.UserCertification;
import com.sqx.modules.userCertification.service.IUserCertificationService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.stereotype.Controller;

/**
 * 实名认证-用户端
 *
 * @author wuChang
 * @since 2023-09-08
 */
@RestController
@Api(value = "实名认证-用户端", tags = {"实名认证-用户端"})
@RequestMapping("/app/userCertification/")
public class AppUserCertificationController {
    @Autowired
    private IUserCertificationService iUserCertificationService;

    /**
     * 新增或修改实名认证
     */
    @Login
    @ApiOperation("新增或修改实名认证")
    @PostMapping(value = "saveUserCertification")
    public Result saveUserCertification(@RequestAttribute("userId") Long userId, UserCertification userCertification) {
        userCertification.setUserId(userId);
        return iUserCertificationService.saveUserCertification(userCertification);
    }

    /**
     * 获取我的实名认证信息
     * @param userId
     */
    @Login
    @ApiOperation("获取我的实名认证信息")
    @GetMapping("getMyUserCertification")
    public Result getMyUserCertification(@RequestAttribute("userId") Long userId) {
        return Result.success().put("data", iUserCertificationService.getMyUserCertification(userId));
    }

}
