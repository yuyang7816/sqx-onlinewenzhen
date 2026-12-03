package com.sqx.modules.prescription.service;

import com.sqx.common.utils.Result;
import com.sqx.modules.prescription.domain.bo.PrescriptionListBo;
import com.sqx.modules.prescription.domain.bo.PrescriptionSaveBo;
import com.sqx.modules.prescription.entity.Prescription;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author Administrator
* @description 针对表【prescription(处方)】的数据库操作Service
* @createDate 2025-01-23 09:27:28
*/
public interface PrescriptionService extends IService<Prescription> {

    Result saveInfo(PrescriptionSaveBo prescriptionSaveBo);

    Result getInfoByIndentId(Long indentId);

    Result listInfo(PrescriptionListBo prescriptionListBo);

    String createPdf(Long id);
}
