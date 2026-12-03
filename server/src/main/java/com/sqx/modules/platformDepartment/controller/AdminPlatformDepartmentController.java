package com.sqx.modules.platformDepartment.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.platformDepartment.domain.bo.PlatformDepartmentPageBo;
import com.sqx.modules.platformDepartment.entity.PlatformDepartment;
import com.sqx.modules.platformDepartment.service.PlatformDepartmentService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * @author chengming
 * @since 2025/2/12
 */
@Api(value = "管理端-平台科室")
@RestController
@RequestMapping("admin/platformDepartment")
public class AdminPlatformDepartmentController {

    @Autowired
    private PlatformDepartmentService platformDepartmentService;

    /**
     * 保存
     */
    @ApiOperation(value = "保存")
    @PostMapping("save")
    public Result save(@RequestBody PlatformDepartment platformDepartment) {
        return platformDepartmentService.saveBody(platformDepartment);
    }

    /**
     * 列表
     */
    @ApiOperation(value = "列表")
    @PostMapping("page")
    public Result page(@RequestBody PlatformDepartmentPageBo platformDepartmentPageBo) {
        return platformDepartmentService.pageInfo(platformDepartmentPageBo);
    }

    /**
     * 更新
     */
    @ApiOperation(value = "更新")
    @PostMapping("update")
    public Result update(@RequestBody PlatformDepartment platformDepartment) {
        return platformDepartmentService.updateInfo(platformDepartment);
    }

    /**
     * 删除
     */
    @ApiOperation(value = "删除")
    @GetMapping("delete")
    public Result delete(Long id) {
        return platformDepartmentService.delete(id);
    }
}
