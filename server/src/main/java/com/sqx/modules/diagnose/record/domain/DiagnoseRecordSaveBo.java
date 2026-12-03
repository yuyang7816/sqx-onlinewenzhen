package com.sqx.modules.diagnose.record.domain;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author chengming
 * @since 2025/1/7
 */
@Data
public class DiagnoseRecordSaveBo {

    /**
     * 用户id
     */
    @ApiModelProperty("用户id")
    private Long userId;

    /**
     * 症状
     */
    @ApiModelProperty("症状")
    private String symptom;

    /**
     * 患者信息
     */
    @ApiModelProperty("患者信息")
    private String patientInfo;
}
