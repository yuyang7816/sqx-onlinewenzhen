package com.sqx.modules.serviceType.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.serviceType.service.ServiceTypeService;
import io.swagger.annotations.Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author chengming
 * @since 2025/1/15
 */
@Api(value = "用户端-服务类型", tags = {"用户端-服务类型"})
@RestController
@RequestMapping("/app/serviceType")
public class AppServiceTypeController {

    @Autowired
    private ServiceTypeService serviceTypeService;

    @GetMapping("list")
    public Result list() {
        return serviceTypeService.listServiceType();
    }
}
