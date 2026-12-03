package com.sqx.modules.evaluate.controller;


import com.sqx.common.utils.Result;
import com.sqx.modules.app.annotation.Login;
import com.sqx.modules.evaluate.entity.SysEvaluate;
import com.sqx.modules.evaluate.service.SysEvaluateService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 评价管理-用户端
 *
 * @author wuchang
 * @since 2022-11-10
 */
@RestController
@Api(value = "评价管理-用户端", tags = {"评价管理-用户端"})
@RequestMapping("/app/evaluate/")
public class SysEvaluateController {
    @Autowired
    private SysEvaluateService evaluateService;

    /**
     * 获取评价列表（用户）
     *
     * @param page
     * @param limit
     * @param evaluate 评级信息
     * @return
     */
    @ApiOperation("获取我的评价列表")
    @GetMapping("getUserEvaluateList")
    public Result getUserEvaluateList(Integer page, Integer limit, SysEvaluate evaluate) {
        return Result.success().put("data", evaluateService.getUserEvaluateList(page, limit, evaluate));
    }

    /**
     * 获取评价列表(医生)
     *
     * @param page
     * @param limit
     * @param evaluate 评级信息
     * @return
     */
    @Login
    @ApiOperation("获取我的评价列表")
    @GetMapping("getDoctorEvaluateList")
    public Result getDoctorEvaluateList(@RequestAttribute("userId") Long userId, Integer page, Integer limit, SysEvaluate evaluate) {
//        evaluate.setRiderUserId(userId);
        return Result.success().put("data", evaluateService.getUserEvaluateList(page, limit, evaluate));
    }

    /**
     * 用户评价
     *
     * @param evaluate 评级信息
     * @return
     */
    @Login
    @ApiOperation("用户评价")
    @PostMapping("addEvaluate")
    public Result addEvaluate(@RequestAttribute("userId") Long userId, SysEvaluate evaluate) {
        evaluate.setUserId(userId);
        return evaluateService.addEvaluate(evaluate);
    }

    /**
     * 删除评价
     *
     * @param evaluateId 评价id
     * @return
     */
    @ApiOperation("删除评价")
    @GetMapping("deleteEvaluate")
    public Result deleteEvaluate(@RequestAttribute("userId") Long userId, Long evaluateId) {
        return evaluateService.deleteEvaluate(userId, evaluateId, 2);
    }

    /**
     * 获取评论详情
     *
     * @param evaluateId 评价id
     * @return
     */
    @ApiOperation("获取评论详情")
    @GetMapping("getEvaluateInfo")
    public Result getEvaluateInfo(Long evaluateId) {
        return Result.success().put("data", evaluateService.getById(evaluateId));
    }
}

