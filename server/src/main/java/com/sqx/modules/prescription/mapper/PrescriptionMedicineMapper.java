package com.sqx.modules.prescription.mapper;

import com.sqx.modules.prescription.entity.PrescriptionMedicine;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
* @author Administrator
* @description 针对表【prescription_medicine(处方药品)】的数据库操作Mapper
* @createDate 2025-01-23 09:33:56
* @Entity com.sqx.modules.prescription.entity.PrescriptionMedicine
*/
@Mapper
public interface PrescriptionMedicineMapper extends BaseMapper<PrescriptionMedicine> {

}




