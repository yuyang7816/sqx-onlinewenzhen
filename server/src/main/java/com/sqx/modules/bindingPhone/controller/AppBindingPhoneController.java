package com.sqx.modules.bindingPhone.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.app.annotation.Login;
import com.sqx.modules.bindingPhone.service.IBindingPhoneService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 号码绑定-用户端
 *
 * @author wuChang
 * @since 2023-09-18
 */
@RestController
@Api(value = "号码绑定-用户端", tags = {"号码绑定-用户端"})
@RequestMapping("/app/bindingPhone/")
public class AppBindingPhoneController {
    @Autowired
    private IBindingPhoneService iBindingPhoneService;


    @Login
    @ApiOperation("获取用户电话")
    @GetMapping(value = "getDoctorPhone")
    public Result getDoctorPhone(@RequestAttribute("userId") Long userId, Long indentId){
        return iBindingPhoneService.getDoctorPhone(userId,indentId);
    }


}
