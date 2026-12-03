package com.sqx.modules.prescription.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.prescription.domain.bo.PrescriptionListBo;
import com.sqx.modules.prescription.domain.bo.PrescriptionSaveBo;
import com.sqx.modules.prescription.service.PrescriptionService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * @author chengming
 * @since 2025/1/23
 */
@Api(value = "用户端-处方", tags = {"用户端-处方"})
@RestController
@RequestMapping("/app/prescription")
public class AppPrescriptionController {
    @Autowired
    private PrescriptionService prescriptionService;

    /**
     * 开处方
     */
    @ApiOperation("开处方")
    @PostMapping("save")
    public Result save(@RequestBody @Validated PrescriptionSaveBo prescriptionSaveBo) {
        return prescriptionService.saveInfo(prescriptionSaveBo);
    }

    @ApiOperation("根据订单id查看处方信息")
    @GetMapping("getInfoByIndentId")
    public Result getInfoByIndentId(Long indentId) {
        return prescriptionService.getInfoByIndentId(indentId);
    }

    @ApiOperation("处方列表")
    @GetMapping("list")
    public Result list(PrescriptionListBo prescriptionListBo) {
        return prescriptionService.listInfo(prescriptionListBo);
    }

    @ApiOperation("生成pdf")
    @GetMapping("createPdf")
    public Result createPdf(Long id) {
        return Result.success().put("data", prescriptionService.createPdf(id));
    }
}
