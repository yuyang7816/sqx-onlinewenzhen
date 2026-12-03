package com.sqx.modules.vipPrivilege.domain.bo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * @author chengming
 * @since 2025/1/21
 */
@Data
public class VipPrivilegePageBo {
    private Integer page;
    private Integer limit;

    /**
     * 名称
     */
    @ApiModelProperty("名称")
    private String name;

    /**
     * 描述
     */
    @ApiModelProperty("描述")
    private String remark;

    @ApiModelProperty("1 用户特权 2医生特权")
    private Integer type;
}
