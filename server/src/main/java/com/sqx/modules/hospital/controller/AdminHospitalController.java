package com.sqx.modules.hospital.controller;


import com.sqx.common.utils.Result;
import com.sqx.modules.hospital.bo.ReDepartmentBo;
import com.sqx.modules.hospital.entity.Hospital;
import com.sqx.modules.hospital.service.HospitalService;
import com.sqx.modules.hospital.vo.HospitalVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 医院管理-管理端
 * @author wuchang
 * @since 2022-11-02
 */
@RestController
@Api(value = "医院管理-管理端", tags = {"医院管理-管理端"})
@RequestMapping(value = "/admin/hospital/")
public class AdminHospitalController {
    @Autowired
    private HospitalService hospitalService;

    /**
     * 添加医院
     * @param hospital
     * @return
     */
    @ApiOperation("添加医院")
    @PostMapping("addHospital")
    public Result addHospital(Hospital hospital) {
        return hospitalService.addHospital(hospital);
    }

    /**
     * 修改医院
     * @param hospital
     * @return
     */
    @ApiOperation("修改医院")
    @PostMapping("updateHospital")
    public Result updateHospital(Hospital hospital) {
        return hospitalService.updateHospital(hospital);
    }

    /**
     * 获取医院列表
     * @param page
     * @param limit
     * @param hospitalVo
     * @return
     */
    @ApiOperation("获取医院列表")
    @GetMapping("getHospitalList")
    public Result getHospitalList(Integer page, Integer limit, HospitalVo hospitalVo) {
        return Result.success().put("data", hospitalService.getHospitalList(page, limit, hospitalVo));
    }

    @ApiOperation("地图获取医院列表")
    @GetMapping("getHospitalListWithMap")
    public Result getHospitalListWithMap(HospitalVo hospitalVo) {
        return Result.success().put("data", hospitalService.getHospitalListWithMap(hospitalVo));
    }

    /**
     * 根据医院id查询医院详情
     * @param hospitalId 医院id
     * @return
     */
    @ApiOperation("根据医院id查询医院详情")
    @GetMapping("getHospitalInfo")
    public Result getHospitalInfo(Long hospitalId) {
        return Result.success().put("data", hospitalService.getHospitalInfo(hospitalId));
    }

    /**
     * 根据id删除医院
     * @param hospitalId 医院id
     * @return
     */
    @ApiOperation("根据id删除医院")
    @GetMapping("deleteHospital")
    public Result deleteHospital(Long hospitalId){
        return hospitalService.deleteHospital(hospitalId);
    }

    @ApiOperation("关联医院科室")
    @PostMapping("reDepartment")
    public Result reDepartment(@RequestBody ReDepartmentBo reDepartmentBo) {
        hospitalService.reDepartment(reDepartmentBo);

        return Result.success();
    }
}

