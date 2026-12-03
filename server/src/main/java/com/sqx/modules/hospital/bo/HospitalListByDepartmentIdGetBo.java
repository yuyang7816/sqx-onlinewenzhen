package com.sqx.modules.hospital.bo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @author chengming
 * @since 2025/8/1
 */
@Data
public class HospitalListByDepartmentIdGetBo {

    private Integer page;

    private Integer limit;

    @ApiModelProperty("科室id")
    private Long departmentId;

    @ApiModelProperty("城市")
    private String city;

    @ApiModelProperty("医院等级")
    private String hospitalLevel;

    @ApiModelProperty("医院类型 (1:综合医院)")
    private String hospitalType;

    @ApiModelProperty("医院名称")
    private String hospitalName;

    @ApiModelProperty(value = "科室id列表", hidden = true)
    private List<Long> departmentIds;

    private String search;
}
