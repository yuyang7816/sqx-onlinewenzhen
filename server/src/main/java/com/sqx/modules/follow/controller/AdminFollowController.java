package com.sqx.modules.follow.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.app.annotation.Login;
import com.sqx.modules.follow.entity.Follow;
import com.sqx.modules.follow.service.IFollowService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 关注-管理端
 *
 * @author wuChang
 * @since 2023-09-15
 */
@RestController
@Api(value = "关注-管理端", tags = {"关注-管理端"})
@RequestMapping("/admin/follow/")
public class AdminFollowController {
    @Autowired
    private IFollowService iFollowService;

    /**
     * 关注或取消关注
     *
     * @param follow 关注信息
     * @return
     */
    @ApiOperation("关注或取消关注")
    @PostMapping(value = "saveFollow")
    public Result saveFollow(Follow follow) {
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
    @ApiOperation("获取关注列表")
    @GetMapping(value = "getFollowList")
    public Result getFollowList(Integer page, Integer limit, Follow follow) {
        return Result.success().put("data", iFollowService.getFollowList(page, limit, follow));
    }

    /**
     * 获取粉丝列表
     *
     * @param page   第几页
     * @param limit  多少条
     * @param follow 关注信息
     * @return
     */
    @ApiOperation("获取粉丝列表")
    @GetMapping(value = "getFansList")
    public Result getFansList(Integer page, Integer limit, Follow follow) {
        return Result.success().put("data", iFollowService.getFansList(page, limit, follow));
    }
}
