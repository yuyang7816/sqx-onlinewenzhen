package com.sqx.modules.vipPrivilege.controller;

import com.aliyun.tea.Validation;
import com.sqx.common.utils.Result;
import com.sqx.modules.vipPrivilege.domain.bo.VipPrivilegePageBo;
import com.sqx.modules.vipPrivilege.domain.bo.VipPrivilegeSaveBo;
import com.sqx.modules.vipPrivilege.domain.bo.VipPrivilegeUpdateBo;
import com.sqx.modules.vipPrivilege.entity.VipPrivilege;
import com.sqx.modules.vipPrivilege.service.VipPrivilegeService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.NotNull;

/**
 * @author chengming
 * @since 2025/1/21
 */
@Api(value = "管理端-会员特权", tags = {"管理端-会员特权"})
@RestController
@RequestMapping("/admin/vipPrivilege")
public class AdminVipPrivilegeController {

    @Autowired
    private VipPrivilegeService vipPrivilegeService;

    /**
     * 新增
     */
    @ApiOperation("新增")
    @PostMapping("save")
    public Result save(@RequestBody @Validated VipPrivilegeSaveBo vipPrivilegeSaveBo) {
        return vipPrivilegeService.saveInfo(vipPrivilegeSaveBo);
    }

    /**
     * 更新
     */
    @ApiOperation("更新")
    @PostMapping("update")
    public Result save(@RequestBody @Validated VipPrivilegeUpdateBo vipPrivilegeUpdateBo) {
        return vipPrivilegeService.updateInfo(vipPrivilegeUpdateBo);
    }

    /**
     * 信息
     */
    @ApiOperation("信息")
    @GetMapping("info")
    public Result info(@Validated @NotNull(message = "id不能为空") Long id) {
        return vipPrivilegeService.info(id);
    }

    /**
     * 列表
     */
    @ApiOperation("列表")
    @PostMapping("page")
    public Result page(@RequestBody @Validated VipPrivilegePageBo vipPrivilegePageBo) {
        return vipPrivilegeService.pageInfo(vipPrivilegePageBo);
    }

    /**
     * 列表（不分页）
     */
    @ApiOperation("列表（不分页）")
    @PostMapping("list")
    public Result list(@RequestBody @Validated VipPrivilegePageBo vipPrivilegePageBo) {
        return vipPrivilegeService.listInfo(vipPrivilegePageBo);
    }

    /**
     * 删除
     */
    @ApiOperation("删除")
    @GetMapping("delete")
    public Result delete(@Validated @NotNull(message = "id不能为空") Long id) {
        return vipPrivilegeService.delete(id);
    }
}
