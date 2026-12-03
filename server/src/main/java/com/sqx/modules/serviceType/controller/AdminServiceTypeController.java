package com.sqx.modules.serviceType.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.serviceType.domain.ServiceTypeUpdateBo;
import com.sqx.modules.serviceType.service.ServiceTypeService;
import io.swagger.annotations.Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * @author chengming
 * @since 2025/1/15
 */
@Api(value = "管理端-服务类型", tags = {"管理端-服务类型"})
@RestController
@RequestMapping("/admin/serviceType")
public class AdminServiceTypeController {

    @Autowired
    private ServiceTypeService serviceTypeService;

    @GetMapping("list")
    public Result list() {
        return serviceTypeService.listServiceType();
    }

    @PostMapping("update")
    public Result update(@RequestBody ServiceTypeUpdateBo serviceTypeUpdateBo) {
        return serviceTypeService.updateBody(serviceTypeUpdateBo);
    }
}
