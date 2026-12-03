package com.sqx.modules.vipPrivilege.domain.bo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * @author chengming
 * @since 2025/1/21
 */
@Data
public class VipPrivilegeUpdateBo {

    @ApiModelProperty("id")
    @NotNull(message = "id不能为空")
    private Long id;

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

    /**
     * 图标
     */
    @ApiModelProperty("图标")
    private String icon;
}
