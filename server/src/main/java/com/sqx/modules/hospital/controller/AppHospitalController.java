package com.sqx.modules.hospital.controller;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.common.utils.Result;
import com.sqx.modules.hospital.bo.HospitalListByDepartmentIdGetBo;
import com.sqx.modules.hospital.entity.Hospital;
import com.sqx.modules.hospital.service.HospitalService;
import com.sqx.modules.hospital.vo.HospitalVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 医院管理-用户端
 * @author wuchang
 * @since 2022-11-02
 */
@RestController
@Api(value = "医院管理-用户端", tags = {"医院管理-用户端"})
@RequestMapping(value = "/app/hospital/")
public class AppHospitalController {
    @Autowired
    private HospitalService hospitalService;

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
        hospitalVo.setIsEnable(1);
        return Result.success().put("data", hospitalService.getHospitalList(page, limit, hospitalVo));
    }

    @ApiOperation("根据科室获取医院")
    @GetMapping("getHospitalListByDepartmentId")
    public Result getHospitalListByDepartmentId(HospitalListByDepartmentIdGetBo hospitalListByDepartmentIdGetBo) {
        IPage<HospitalVo> voIPage = hospitalService.getHospitalListByDepartmentId(hospitalListByDepartmentIdGetBo);
        return Result.success().put("data", voIPage);
    }

    /**
     * 获取医院详情
     * @param hospitalId 医院id
     * @return
     */
    @ApiOperation("获取医院详情")
    @GetMapping("getHospitalInfo")
    public Result getHospitalInfo(Long hospitalId) {
        return Result.success().put("data", hospitalService.getHospitalInfo(hospitalId));
    }

    /**
     * 获取所有有医院的城市
     * @return
     */
    @ApiOperation("获取所有有医院的城市")
    @GetMapping("getCityList")
    public Result getCityList() {
        return Result.success().put("data", hospitalService.getCityList());
    }

    /**
     * 获取医院总数
     * @return
     */
    @ApiOperation("获取医院总数")
    @GetMapping("getHospitalCount")
    public Result getHospitalCount(){
        return Result.success().put("data", hospitalService.count(new QueryWrapper<Hospital>().eq("is_enable", 1)));
    }
}

