package com.sqx.modules.prescription.domain.bo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author chengming
 * @since 2025/1/23
 */
@Data
public class PrescriptionListBo {
    private Integer page;
    private Integer limit;

    @ApiModelProperty("处方编号")
    private Long prescriptionNo;

    @ApiModelProperty("订单id")
    private Long indentId;

    @ApiModelProperty("患者姓名")
    private String sufferName;

    @ApiModelProperty("医院名称")
    private String hospitalName;

    @ApiModelProperty("科室名称")
    private String departmentName;
}
