package com.sqx.modules.bindingPhone.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.app.annotation.Login;
import com.sqx.modules.bindingPhone.entity.BindingPhone;
import com.sqx.modules.bindingPhone.service.IBindingPhoneService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.stereotype.Controller;

/**
 * 号码绑定-管理端
 *
 * @author wuChang
 * @since 2023-09-18
 */
@RestController
@Api(value = "号码绑定-管理端", tags = {"号码绑定-管理端"})
@RequestMapping("/admin/bindingPhone/")
public class AdminBindingPhoneController {
    @Autowired
    private IBindingPhoneService iBindingPhoneService;


    /**
     * 获取虚拟号码绑定列表
     * @param page 第几页
     * @param limit 多少条
     * @param bindingPhone
     * @return
     */
    @ApiOperation("获取虚拟号码绑定列表")
    @GetMapping(value = "getBindingPhoneList")
    public Result getBindingPhoneList(Integer page, Integer limit, BindingPhone bindingPhone) {
        return Result.success().put("data", iBindingPhoneService.getBindingPhoneList(page, limit, bindingPhone));
    }

    /**
     * 解绑虚拟号码
     * @param indentId 订单id
     * @return
     */
    @ApiOperation("解绑虚拟号码")
    @GetMapping(value = "unbindPhone")
    public Result unbindPhone(Long indentId) {
        return iBindingPhoneService.unbindPhone(indentId);
    }

}
