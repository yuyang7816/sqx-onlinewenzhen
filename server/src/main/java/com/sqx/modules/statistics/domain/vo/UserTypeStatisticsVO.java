package com.sqx.modules.statistics.domain.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author chengming
 * @since 2025/1/20
 */
@Data
public class UserTypeStatisticsVO {

    // 总用户
    @ApiModelProperty("总用户")
    private Long allNum;

    // 普通用户
    @ApiModelProperty("普通用户")
    private Long ordinaryUserNum;

    // 会员用户
    @ApiModelProperty("会员用户")
    private Long vipUserNum;

    // H5用户
    @ApiModelProperty("H5用户")
    private Long h5UserNum;

    // APP用户
    @ApiModelProperty("APP用户")
    private Long appUserNum;

    // 小程序用户
    @ApiModelProperty("小程序用户")
    private Long webUserNum;

    // 医生用户
    @ApiModelProperty("医生用户")
    private Long doctorUserNum;
}
