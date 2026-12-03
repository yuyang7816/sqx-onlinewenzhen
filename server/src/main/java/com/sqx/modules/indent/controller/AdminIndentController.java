package com.sqx.modules.indent.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.indent.entity.Indent;
import com.sqx.modules.indent.service.IIndentService;
import com.sqx.modules.indent.vo.IndentVo;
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
@RequestMapping("/admin/indent/")
public class AdminIndentController {
    @Autowired
    private IIndentService iIndentService;

    /**
     * 添加订单
     *
     * @param indent 订单信息
     * @return
     */
    @ApiOperation("用户下单")
    @PostMapping(value = "addIndent")
    public Result saveIndent(@RequestBody Indent indent) {
        return iIndentService.saveIndent(indent);
    }

    /**
     * 取消订单
     *
     * @param indentId 订单id
     * @return
     */
    @ApiOperation("取消订单")
    @PostMapping(value = "cancelIndent")
    public Result cancelIndent(Long indentId) {
        return iIndentService.cancelIndent(null, indentId);
    }

    /**
     * 查看订单详情
     *
     * @return
     */
    @ApiOperation("查看订单详情")
    @GetMapping(value = "getIndentInfo")
    public Result getIndentInfo(Long indentId) {
        return Result.success().put("data", iIndentService.getIndentInfo(indentId));
    }

    /**
     * 查看订单列表
     *
     * @param page
     * @param limit
     * @return
     */
    @ApiOperation("查看我的订单列表")
    @GetMapping(value = "getAdminIndentList")
    public Result getAdminIndentList(Integer page, Integer limit,String startTime,String endTime, IndentVo indentVo) {
        return Result.success().put("data", iIndentService.getAdminIndentList(page, limit,startTime,endTime, indentVo));
    }
    /**
     * 完成订单
     *
     * @param userId   用户id或医生id
     * @param indentId 订单id
     * @return
     */
    @ApiOperation("完成订单")
    @PostMapping(value = "finishIndent")
    public Result finishIndent(Long userId, Long indentId){
        return iIndentService.finishIndent(userId, indentId, false);
    }

    @ApiOperation("查看我的接单")
    @GetMapping("getAdminTakeIndentList")
    public Result getAdminTakeIndentList(Integer page, Integer limit, Long userId) {
        return iIndentService.getAdminTakeIndentList(page, limit, userId);
    }

}
