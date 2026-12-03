package com.sqx.modules.prescription.domain.vo;

import com.sqx.modules.prescription.entity.Prescription;
import com.sqx.modules.prescription.entity.PrescriptionMedicine;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

/**
 * @author chengming
 * @since 2025/1/23
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class PrescriptionVO extends Prescription {

    @ApiModelProperty("药品列表")
    private List<PrescriptionMedicine> prescriptionMedicineList;

    @ApiModelProperty("患者姓名")
    private String sufferName;

    @ApiModelProperty("患者年龄")
    private String sufferAge;

    @ApiModelProperty("患者性别 1男 2女")
    private Integer sufferSex;

    @ApiModelProperty("医院id")
    private Long hospitalId;

    @ApiModelProperty("医院名称")
    private String hospitalName;

    @ApiModelProperty("科室id")
    private Long departmentId;

    @ApiModelProperty("科室名称")
    private String departmentName;

    @ApiModelProperty("医生姓名")
    private String doctorName;
}
