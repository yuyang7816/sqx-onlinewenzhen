package com.sqx.modules.indent.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.app.annotation.Login;
import com.sqx.modules.indent.entity.Indent;
import com.sqx.modules.indent.service.IIndentService;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 订单表
 *
 * @author wuChang
 * @since 2023-09-12
 */
@RestController
@RequestMapping("/app/indent/")
public class AppIndentController {
    @Autowired
    private IIndentService iIndentService;

    /**
     * 用户下单
     *
     * @param userId 用户id
     * @param indent 订单信息
     * @return
     */
    @Login
    @ApiOperation("用户下单")
    @PostMapping(value = "addIndent")
    public Result saveIndent(@RequestAttribute("userId") Long userId, @RequestBody Indent indent) {
        indent.setUserId(userId);
        return iIndentService.saveIndent(indent);
    }

    /**
     * 查看我的订单列表（用户）
     *
     * @param page  第几页
     * @param limit 多少条
     * @return
     */
    @Login
    @ApiOperation("查看我的订单列表")
    @GetMapping(value = "getMyIndentList")
    public Result getMyIndentList(Integer page, Integer limit, @RequestAttribute("userId") Long userId, Integer indentStatus, Long suffererInfoId) {
        return Result.success().put("data", iIndentService.getMyIndentList(page, limit, userId, indentStatus, suffererInfoId));
    }

    /**
     * 查看我的订单列表（医生）
     *
     * @param page  第几页
     * @param limit 多少条
     * @return
     */
    @Login
    @ApiOperation("查看我的订单列表")
    @GetMapping(value = "getRiderIndentList")
    public Result getRiderIndentList(Integer page, Integer limit, @RequestAttribute("userId") Long riderUserId, Long userId, Integer indentStatus) {
        return Result.success().put("data", iIndentService.getRiderIndentList(page, limit, riderUserId, userId, indentStatus));
    }

    @Login
    @ApiOperation("获取患者列表")
    @GetMapping(value = "getPatientList")
    public Result getPatientList(Integer page, Integer limit, @RequestAttribute("userId") Long userId) {
        return Result.success().put("data", iIndentService.getPatientList(page, limit, userId));
    }

    /**
     * 查看订单详情
     *
     * @return
     */
    @Login
    @ApiOperation("查看订单详情")
    @GetMapping(value = "getIndentInfo")
    public Result getIndentInfo(Long indentId) {
        return Result.success().put("data", iIndentService.getIndentInfo(indentId));
    }

    /**
     * 取消订单
     *
     * @param userId   用户id或医生id
     * @param indentId 订单id
     * @return
     */
    @Login
    @ApiOperation("取消订单")
    @PostMapping(value = "cancelIndent")
    public Result cancelIndent(@RequestAttribute("userId") Long userId, Long indentId) {
        return iIndentService.cancelIndent(userId, indentId);
    }

    /**
     * 开始问诊
     *
     * @param userId   用户id或医生id
     * @param indentId 订单id
     * @return
     */
    @Login
    @ApiOperation("开始问诊")
    @PostMapping(value = "startIndent")
    public Result startIndent(@RequestAttribute("userId") Long userId, Long indentId) {
        return iIndentService.startIndent(userId, indentId);
    }

    /**
     * 完成订单
     *
     * @param indentId 订单id
     * @return
     */
    @Login
    @ApiOperation("完成订单")
    @PostMapping(value = "finishIndent")
    public Result finishIndent(Long indentId) {
        return iIndentService.finishIndent(null, indentId, false);
    }

    /**
     * 获取预约信息（医生端）
     *
     * @return
     */
    @Login
    @ApiOperation("获取预约信息")
    @GetMapping("getHopeInfo")
    public Result getHopeInfo(@RequestAttribute("userId") Long riderUserId) {
        return Result.success().put("data", iIndentService.getHopeInfo(riderUserId));
    }
    /**
     * 获取预约信息订单提示（医生端）
     *
     * @return
     */
    @Login
    @ApiOperation("获取预约信息订单提示")
    @GetMapping("getHopeTips")
    public Result getHopeTips(@RequestAttribute("userId") Long riderUserId){
        return Result.success().put("data",iIndentService.getHopeTips(riderUserId));
    }
    /**
     * 获取订单列表（医生端）
     *
     * @return
     */
    @Login
    @ApiOperation("获取订单列表")
    @GetMapping("getTodayIndent")
    public Result getTodayIndent(Integer page,Integer limit,@RequestAttribute("userId")Long riderUserId){
        return Result.success().put("data",iIndentService.getTodayIndent(page,limit,riderUserId));
    }
    /**
     * 获取订单数（医生端）
     *
     * @return
     */
    @Login
    @ApiOperation("获取订单数")
    @GetMapping("getTodayIndentCount")
    public Result getTodayIndentCount(@RequestAttribute("userId")Long riderUserId){
        return Result.success().put("data", iIndentService.getTodayIndentCount(riderUserId));
    }
    /**
     * 我的页面的统计（医生端）
     *
     * @return
     */
    @Login
    @ApiOperation("我的页面的统计")
    @GetMapping("getMyStatistics")
    public Result getMyStatistics(@RequestAttribute("userId")Long riderUserId){
        return Result.success().put("data", iIndentService.getMyStatistics(riderUserId));
    }

    /**
     * 昨日数据（咨询师端）
     *
     * @return
     */
    @Login
    @ApiOperation("昨日数据")
    @GetMapping("yesterdayData")
    public Result yesterdayData(@RequestAttribute("userId") Long userId){
        return Result.success().put("data", iIndentService.yesterdayData(userId));
    }

    @Login
    @ApiOperation("用户修改预约时间")
    @GetMapping("updateHopeDateTime")
    public Result updateHopeDateTime(@RequestAttribute("userId") Long userId, Long indentId, String hopeDateTime){
        return Result.success().put("data", iIndentService.updateHopeDateTime(userId, indentId, hopeDateTime));
    }

}
