package com.sqx.modules.follow.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.app.annotation.Login;
import com.sqx.modules.follow.entity.Follow;
import com.sqx.modules.follow.service.IFollowService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.java.Log;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.stereotype.Controller;

/**
 * 关注-用户端
 *
 * @author wuChang
 * @since 2023-09-15
 */
@RestController
@Api(value = "关注-用户端", tags = {"关注-用户端"})
@RequestMapping("/app/follow/")
public class AppFollowController {
    @Autowired
    private IFollowService iFollowService;

    /**
     * 关注或取消关注
     *
     * @param follow 关注信息
     * @return
     */
    @Login
    @ApiOperation("关注或取消关注")
    @PostMapping(value = "saveFollow")
    public Result saveFollow(@RequestAttribute("userId") Long userId, Follow follow) {
        follow.setUserId(userId);
        return iFollowService.saveFollow(follow);
    }

    /**
     * 获取关注列表
     *
     * @param page   第几页
     * @param limit  多少条
     * @param follow 关注信息
     * @return
     */
    @Login
    @ApiOperation("获取关注列表")
    @GetMapping(value = "getFollowList")
    public Result getFollowList(@RequestAttribute("userId") Long userId, Integer page, Integer limit, Follow follow) {
        follow.setUserId(userId);
        return Result.success().put("data", iFollowService.getFollowList(page, limit, follow));
    }

    @Login
    @ApiOperation("获取粉丝列表")
    @GetMapping(value = "getFansList")
    public Result getFansList(@RequestAttribute("userId") Long userId, Integer page, Integer limit, Follow follow) {
        follow.setByUserId(userId);
        return Result.success().put("data", iFollowService.getFansList(page, limit, follow));
    }

}
