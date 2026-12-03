package com.sqx.modules.patientInfo.service;

import com.sqx.modules.patientInfo.entity.PatientInfo;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.common.utils.Result;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
/**
 * 病情档案 服务类
 * @author wuChang
 * @since 2023-09-12
 */

public interface IPatientInfoService extends IService<PatientInfo> {
    /**
     * 新增或修改病情档案
     */
    Result savePatientInfo (PatientInfo patientInfo);

    /**
     * 获取改病情档案列表
     */
    IPage<PatientInfo> getPatientInfoList(Integer page, Integer limit, PatientInfo patientInfo);

    Result deletePatientInfo(Long userId, Long patientId);
}
