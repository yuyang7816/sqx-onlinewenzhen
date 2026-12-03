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
public class VipPrivilegeSaveBo {
    /**
     * 名称
     */
    @ApiModelProperty("名称")
    @NotBlank(message = "名称不能为空")
    private String name;

    /**
     * 描述
     */
    @ApiModelProperty("描述")
    @NotBlank(message = "描述不能为空")
    private String remark;

    /**
     * 图标
     */
    @ApiModelProperty("图标")
    @NotBlank(message = "图标不能为空")
    private String icon;

    @ApiModelProperty("1用户特权 2医生特权")
    @NotNull(message = "特权类型不能为空")
    private Integer type;
}
