package com.sqx.modules.prescription.domain.bo;

import com.sqx.modules.prescription.entity.PrescriptionMedicine;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @author chengming
 * @since 2025/1/23
 */
@Data
public class PrescriptionSaveBo {

    /**
     * 订单id
     */
    @ApiModelProperty("订单id")
    private Long indentId;

    /**
     * 处方备注
     */
    @ApiModelProperty("处方备注")
    private String remark;

    @ApiModelProperty("药品列表")
    private List<PrescriptionMedicine> prescriptionMedicineList;
}
