package com.sqx.modules.userCertification.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 实名认证
 *
 * @author wuChang
 * @since 2023-09-08
 */
@Data
@TableName("user_certification")
public class UserCertification implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 用户实名认证id
     */
    @ApiModelProperty("用户实名认证id")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 用户id
     */
    @ApiModelProperty("用户id")
    private Long userId;

    /**
     * 真实头像
     */
    @ApiModelProperty("真实头像")
    private String realAvatar;

    /**
     * 认证姓名
     */
    @ApiModelProperty("认证姓名")
    private String realName;

    /**
     * 证件号码
     */
    @ApiModelProperty("证件号码")
    private String idNumber;

    /**
     * 性别 1男 2女
     */
    @ApiModelProperty("性别 1男 2女")
    private Integer sex;

    /**
     * 职称
     */
    @ApiModelProperty("职称")
    private String title;

    /**
     * 医师执业证书编号
     */
    @ApiModelProperty("医师执业证书编号")
    private String certificateNumber;

    /**
     * 所属科室id
     */
    @ApiModelProperty("所属科室id")
    private Long departmentId;

    /**
     * 医院id
     */
    @ApiModelProperty("医院id")
    private Long hospitalId;

    /**
     * 自我介绍
     */
    @ApiModelProperty("自我介绍")
    private String selfIntroduction;

    /**
     * 身份证正面图片
     */
    @ApiModelProperty("身份证正面图片")
    private String idCardFront;

    /**
     * 身份证背面图片
     */
    @ApiModelProperty("身份证背面图片")
    private String idCardBack;

    /**
     * 执业证书图片
     */
    @ApiModelProperty("执业证书图片")
    private String certificateImage;

    /**
     * 创建时间
     */
    @ApiModelProperty("创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    /**
     * 审核时间
     */
    @ApiModelProperty("审核时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime examineTime;

    /**
     * 审核备注
     */
    @ApiModelProperty("审核备注")
    private String examineRemarks;

    /**
     * 状态 0待审核 1审核通过 2审核未通过
     */
    @ApiModelProperty("状态 0待审核 1审核通过 2审核未通过")
    private Integer status;

    @ApiModelProperty("城市")
    private String city;

    /**
     * 审核人手机号
     */
    @ApiModelProperty("审核备注")
    @TableField(exist = false)
    private String phone;

    /**
     * 审核人昵称
     */
    @ApiModelProperty("审核备注")
    @TableField(exist = false)
    private String userName;

    /**
     * 科室名称
     */
    @ApiModelProperty("科室名称")
    @TableField(exist = false)
    private String departmentName;
    /**
     * 医院名称
     */
    @ApiModelProperty("医院名称")
    @TableField(exist = false)
    private String hospitalName;
}
