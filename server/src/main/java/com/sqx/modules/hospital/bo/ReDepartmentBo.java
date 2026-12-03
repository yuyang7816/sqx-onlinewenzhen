package com.sqx.modules.hospital.bo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * @author chengming
 * @since 2025/7/29
 */
@Data
public class ReDepartmentBo {

    @ApiModelProperty("医院id")
    @NotNull(message = "医院id不能为空")
    private Long hospitalId;

    @ApiModelProperty("科室id列表")
    private List<Long> departmentIdList;
}
