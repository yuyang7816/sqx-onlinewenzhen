package com.sqx.modules.diagnose.record.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.diagnose.record.domain.DiagnoseRecordInfoBo;
import com.sqx.modules.diagnose.record.domain.DiagnoseRecordPageBo;
import com.sqx.modules.diagnose.record.domain.DiagnoseRecordSaveBo;
import com.sqx.modules.diagnose.record.domain.DiagnoseRecordUpdateBo;
import com.sqx.modules.diagnose.record.service.DiagnoseRecordService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author chengming
 * @since 2025/1/7
 */
@Api(value = "快速问诊记录-管理端", tags = {"快速问诊记录-管理端"})
@RestController
@RequestMapping("/diagnose/record")
public class DiagnoseRecordController {
    @Autowired
    private DiagnoseRecordService diagnoseRecordService;

    /**
     * 保存
     */
    @ApiOperation("保存")
    @PostMapping("save")
    public Result save(@RequestBody DiagnoseRecordSaveBo diagnoseRecordSaveBo) {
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
    @PostMapping("page")
    public Result page(@RequestBody DiagnoseRecordPageBo diagnoseRecordPageBo) {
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
