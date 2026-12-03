package com.sqx.modules.app.form;

import com.sqx.modules.app.entity.UserEntity;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

/**
 * @author chengming
 * @since 2025/1/22
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class UserVO extends UserEntity {

    @ApiModelProperty("邀请收益")
    private BigDecimal amount;
}
