package com.sqx.modules.indent.entity;

import com.baomidou.mybatisplus.annotation.FieldStrategy;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.sqx.modules.app.entity.UserEntity;
import com.sqx.modules.evaluate.entity.SysEvaluate;
import com.sqx.modules.suffererInfo.entity.SuffererInfo;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 订单表
 *
 * @author wuChang
 * @since 2023-09-12
 */
@Data
public class Indent implements Serializable {

    private static final long serialVersionUID = 1L;


    /**
     * 订单id
     */
    @ApiModelProperty("订单id")
    @TableId(value = "indent_id", type = IdType.AUTO)
    private Long indentId;

    /**
     * 用户id
     */
    @ApiModelProperty("用户id")
    private Long userId;
    /**
     * 上级抽佣金额
     */
    @ApiModelProperty("上级抽佣金额")
    @TableField(updateStrategy = FieldStrategy.IGNORED)
    private BigDecimal userScaleMoney;
    /**
     * 上级id
     */
    @ApiModelProperty("上级id")
    @TableField(updateStrategy = FieldStrategy.IGNORED)
    private Long userScaleUserId;
    /**
     * 上上级抽佣金额
     */
    @ApiModelProperty("上上级抽佣金额")
    @TableField(updateStrategy = FieldStrategy.IGNORED)
    private BigDecimal userTwoMoney;
    /**
     * 上上级id
     */
    @ApiModelProperty("上上级id")
    @TableField(updateStrategy = FieldStrategy.IGNORED)
    private Long userTwoUserId;
    /**
     * 医生id
     */
    @ApiModelProperty("医生id")
    private Long riderUserId;
    /**
     * 医生收入
     */
    @ApiModelProperty("医生收入")
    private BigDecimal riderMoney;
    /**
     * 医院id
     */
    @ApiModelProperty("医院id")
    private Long hospitalId;
    /**
     * 科室id
     */
    @ApiModelProperty("科室id")
    private Long departmentId;

    /**
     * 订单号
     */
    @ApiModelProperty("订单号")
    private String indentNumber;

    /**
     * 订单类型 1图文 2电话
     */
    @ApiModelProperty("订单类型 1图文 2电话")
    private Integer indentType;

    /**
     * 真实姓名
     */
    @ApiModelProperty("真实姓名")
    private String realName;

    /**
     * 性别 1男 2女
     */
    @ApiModelProperty("性别 1男 2女")
    private Integer sex;

    /**
     * 年龄
     */
    @ApiModelProperty("年龄")
    private Integer age;

    /**
     * 病情描述
     */
    @ApiModelProperty("病情描述")
    private String describeRemark;

    /**
     * 历史报告图片
     */
    @ApiModelProperty("历史报告图片")
    private String describeImg;
    /**
     * 预约时间
     */
    @ApiModelProperty("预约时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime hopeDateTime;

    /**
     * 优惠券id
     */
    @ApiModelProperty("优惠券id")
    private Long couponId;

    /**
     * 优惠券金额
     */
    @ApiModelProperty("优惠券金额")
    private BigDecimal couponMoney;

    /**
     * 订单基础价格
     */
    @ApiModelProperty("订单基础价格")
    private BigDecimal baseMoney;

    /**
     * 订单基础价格
     */
    @ApiModelProperty("服务id")
    private Long serviceId;

    /**
     * 减免金额
     */
    @ApiModelProperty("减免金额")
    private BigDecimal discountMoney;

    /**
     * 最终支付金额
     */
    @ApiModelProperty("最终支付金额")
    private BigDecimal indentMoney;
    /**
     * 平台收入
     */
    @ApiModelProperty("平台收入")
    private BigDecimal platformMoney;

    /**
     * 是否已支付0否 1是
     */
    @ApiModelProperty("是否已支付0否 1是")
    private Integer isPay;

    /**
     * 支付方式 0余额 1微信 2支付宝
     */
    @ApiModelProperty("支付方式 0余额 1微信 2支付宝")
    private Integer payWay;

    /**
     * 创建时间
     */
    @ApiModelProperty("创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    /**
     * 支付时间
     */
    @ApiModelProperty("支付时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime payTime;

    /**
     * 订单状态 0待支付 1待接单 2问诊中 3已完成 4已取消
     */
    @ApiModelProperty("订单状态 0待支付 1待接单 2问诊中 3已完成 4已取消")
    private Integer indentStatus;

    /**
     * 有效时间(单位:小时)
     */
    @ApiModelProperty("有效时间(单位:小时)")
    private Integer effectiveTime;
    /**
     * 沟通次数
     */
    @ApiModelProperty("沟通次数")
    private Integer connectCount;
    /**
     * 剩余沟通次数
     */
    @ApiModelProperty("剩余沟通次数")
    private Integer residueCount;
    /**
     * 是否是会员订单0否 1是
     */
    @ApiModelProperty("是否是会员订单0否 1是")
    private Integer isVip;

    @ApiModelProperty("本单是否开会员 1是 2否")
    private Integer openVip;

    @ApiModelProperty("会员id")
    private Long vipId;

    @ApiModelProperty("患者id")
    private Long suffererInfoId;

    @ApiModelProperty("患者信息")
    @TableField(exist = false)
    private SuffererInfo suffererInfo;

    @ApiModelProperty("订单评价")
    @TableField(exist = false)
    private SysEvaluate evaluate;

    @ApiModelProperty("用户信息")
    @TableField(exist = false)
    private UserEntity userInfo;
}
