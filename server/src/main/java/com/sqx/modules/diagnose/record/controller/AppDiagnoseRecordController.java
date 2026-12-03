package com.sqx.modules.diagnose.record.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.app.annotation.Login;
import com.sqx.modules.diagnose.record.domain.DiagnoseRecordInfoBo;
import com.sqx.modules.diagnose.record.domain.DiagnoseRecordPageBo;
import com.sqx.modules.diagnose.record.domain.DiagnoseRecordSaveBo;
import com.sqx.modules.diagnose.record.domain.DiagnoseRecordUpdateBo;
import com.sqx.modules.diagnose.record.service.DiagnoseRecordService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * @author chengming
 * @since 2025/1/7
 */
@Api(value = "快速问诊记录-用户端", tags = {"快速问诊记录-用户端"})
@RestController
@RequestMapping("/app/diagnose/record")
public class AppDiagnoseRecordController {
    @Autowired
    private DiagnoseRecordService diagnoseRecordService;

    /**
     * 保存
     */
    @ApiOperation("保存")
    @Login
    @PostMapping("save")
    public Result save(@RequestAttribute("userId") Long userId, @RequestBody DiagnoseRecordSaveBo diagnoseRecordSaveBo) {
        diagnoseRecordSaveBo.setUserId(userId);
        return diagnoseRecordService.saveInfo(diagnoseRecordSaveBo);
    }

    /**
     * 更新
     */
    @ApiOperation("更新")
    @PostMapping("update")
    public Result update(@RequestBody DiagnoseRecordUpdateBo diagnoseRecordUpdateBo) {
        return diagnoseRecordService.updateInfo(diagnoseRecordUpdateBo);
    }

    /**
     * 列表
     */
    @ApiOperation("列表")
    @Login
    @PostMapping("page")
    public Result page(@RequestAttribute("userId") Long userId, @RequestBody DiagnoseRecordPageBo diagnoseRecordPageBo) {
        diagnoseRecordPageBo.setUserId(userId);
        return diagnoseRecordService.pageInfo(diagnoseRecordPageBo);
    }

    /**
     * 信息
     */
    @ApiOperation("信息")
    @PostMapping("info")
    public Result info(@RequestBody DiagnoseRecordInfoBo diagnoseRecordInfoBo) {
        return diagnoseRecordService.info(diagnoseRecordInfoBo);
    }

    /**
     * 删除
     */
    @ApiOperation("删除")
    @PostMapping("delete")
    public Result delete(@RequestBody DiagnoseRecordInfoBo diagnoseRecordInfoBo) {
        return diagnoseRecordService.delete(diagnoseRecordInfoBo);
    }
}
