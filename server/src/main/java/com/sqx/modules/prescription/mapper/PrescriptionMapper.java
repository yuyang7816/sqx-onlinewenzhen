package com.sqx.modules.prescription.mapper;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.modules.prescription.domain.bo.PrescriptionListBo;
import com.sqx.modules.prescription.domain.vo.PrescriptionVO;
import com.sqx.modules.prescription.entity.Prescription;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
* @author Administrator
* @description 针对表【prescription(处方)】的数据库操作Mapper
* @createDate 2025-01-23 09:27:28
* @Entity com.sqx.modules.prescription.entity.Prescription
*/
@Mapper
public interface PrescriptionMapper extends BaseMapper<Prescription> {

    PrescriptionVO getInfoByIndentId(@Param("indentId") Long indentId);

    IPage<PrescriptionVO> listInfo(Page<Prescription> initPage, @Param("param") PrescriptionListBo prescriptionListBo);

    PrescriptionVO getInfoById(@Param("id") Long id);
}




