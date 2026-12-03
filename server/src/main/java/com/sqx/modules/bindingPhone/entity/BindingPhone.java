package com.sqx.modules.bindingPhone.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 *
 * 号码绑定
 *
 * @author wuChang
 * @since 2023-09-18
 */
@Data
@TableName("binding_phone")
public class BindingPhone implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 绑定id
     */
    @ApiModelProperty("绑定id")
    @TableId(value = "binding_id", type = IdType.AUTO)
    private Long bindingId;

    /**
     * 用户id
     */
    @ApiModelProperty("用户id")
    private Long userId;

    /**
     * 用户手机号
     */
    @TableField(condition = SqlCondition.LIKE)
    @ApiModelProperty("用户手机号")
    private String userPhone;

    /**
     * 医生id
     */
    @ApiModelProperty("医生id")
    private Long riderUserId;

    /**
     * 医生手机号
     */
    @TableField(condition = SqlCondition.LIKE)
    @ApiModelProperty("医生手机号")
    private String riderPhone;

    /**
     * 订单号
     */
    @TableField(condition = SqlCondition.LIKE)
    @ApiModelProperty("订单号")
    private String indentNumber;
  /**
     * 订单id
     */
    @ApiModelProperty("订单id")
    private Long indentId;

    /**
     * 虚拟隐私号码
     */
    @TableField(condition = SqlCondition.LIKE)
    @ApiModelProperty("虚拟隐私号码")
    private String secretNo;
  /**
     * 绑定关系id
     */
    @ApiModelProperty("绑定关系id")
    private String subsId;

    /**
     * 到期时间
     */
    @ApiModelProperty("到期时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime unbindingTime;
    /**
     * 到期时间
     */
    @ApiModelProperty("创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;


}
