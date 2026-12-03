package com.sqx.modules.hospital.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.common.utils.Result;
import com.sqx.modules.hospital.bo.HospitalListByDepartmentIdGetBo;
import com.sqx.modules.hospital.bo.ReDepartmentBo;
import com.sqx.modules.hospital.entity.Hospital;
import com.sqx.modules.hospital.entity.LetterCity;
import com.sqx.modules.hospital.vo.HospitalVo;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author wuchang
 * @since 2022-11-02
 */
public interface HospitalService extends IService<Hospital> {

    Result addHospital(Hospital hospital);

    Result updateHospital(Hospital hospital);

    IPage<HospitalVo> getHospitalList(Integer page, Integer limit,  HospitalVo hospitalVo);

    HospitalVo getHospitalInfo(Long hospitalId);

    Result deleteHospital(Long hospitalId);

    List<LetterCity> getCityList();

    List<HospitalVo> getHospitalListWithMap(HospitalVo hospitalVo);

    void reDepartment(ReDepartmentBo reDepartmentBo);

    IPage<HospitalVo> getHospitalListByDepartmentId(HospitalListByDepartmentIdGetBo hospitalListByDepartmentIdGetBo);
}
