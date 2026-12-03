package com.sqx.modules.app.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import net.bytebuddy.asm.Advice;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;


/**
 * 用户
 */
@Data
@TableName("tb_user")
public class UserEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 用户id
     */
    @ApiModelProperty("用户id")
    @TableId(value = "user_id", type = IdType.AUTO)
    private Long userId;

    /**
     * 用户名
     */
    @ApiModelProperty("用户名")
    private String userName;

    /**
     * 手机号
     */
    @ApiModelProperty("手机号")
    private String phone;

    /**
     * 头像
     */
    @ApiModelProperty("头像")
    private String avatar;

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
     * 微信小程序openId
     */
    @ApiModelProperty("微信小程序openId")
    private String openId;

    /**
     * 微信AppOpenId
     */
    @ApiModelProperty("微信AppOpenId")
    private String wxOpenId;

    /**
     * 公众号openId
     */
    @ApiModelProperty("公众号openId")
    private String accountOpenId;

    /**
     * 师傅小程序openId
     */
    @ApiModelProperty("师傅小程序openId")
    private String shopOpenId;

    /**
     * 师傅微信AppOpenId
     */
    @ApiModelProperty("师傅微信AppOpenId")
    private String shopWxOpenId;

    /**
     * 师傅公众号openId
     */
    @ApiModelProperty("师傅公众号openId")
    private String shopAccountOpenId;

    /**
     * 密码
     */
    @ApiModelProperty("密码")
    private String password;

    /**
     * 加密盐
     */
    @ApiModelProperty("加密盐")
    private String salt;

    /**
     * 保证金缴纳金额
     */
    @ApiModelProperty("保证金缴纳金额")
    private BigDecimal safetyMoney;

 /**
     * 是否已缴纳保证金0 否 1是
     */
    @ApiModelProperty("是否已缴纳保证金0 否 1是")
    private Integer isSafetyMoney;

    /**
     * 收益
     */
    @ApiModelProperty("收益")
    private BigDecimal balance;

    /**
     * 创建时间
     */
    @ApiModelProperty("创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @ApiModelProperty("更新时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;

    /**
     * 苹果id
     */
    @ApiModelProperty("苹果id")
    private String appleId;

    /**
     * 手机类型 1安卓 2ios
     */
    @ApiModelProperty("手机类型 1安卓 2ios")
    private Integer sysPhone;

    /**
     * 状态 1正常 2禁用
     */
    @ApiModelProperty("状态 1正常 2禁用")
    private Integer status;

    /**
     * 来源
     */
    @ApiModelProperty("来源")
    private String platform;

    /**
     * 邀请码
     */
    @ApiModelProperty("邀请码")
    private String invitationCode;

    /**
     * 邀请人邀请码
     */
    @ApiModelProperty("邀请人邀请码")
    private String inviterCode;

    /**
     * app消息推送
     */
    @ApiModelProperty("app消息推送")
    private String clientid;

    /**
     * 支付宝名称
     */
    @ApiModelProperty("支付宝名称")
    private String zhiFuBaoName;

    /**
     * 支付宝账号
     */
    @ApiModelProperty("支付宝账号")
    private String zhiFuBao;

    /**
     * 是否认证0否 1是
     */
    @ApiModelProperty("是否认证0否 1是")
    private Integer isAuthentication;

    /**
     * 微信二维码
     */
    @ApiModelProperty("微信二维码")
    private String wxImg;

    /**
     * 佣金
     */
    @ApiModelProperty("佣金")
    private BigDecimal rate;

    /**
     * 直属佣金
     */
    @ApiModelProperty("直属佣金")
    private BigDecimal zhiRate;

    /**
     * 用户类型1用户 2医生
     */
    @ApiModelProperty("用户类型1用户 2医生")
    private Integer userType;

    /**
     * 非直属佣金
     */
    @ApiModelProperty("非直属佣金")
    private BigDecimal feiRate;

    /**
     * 评分
     */
    @ApiModelProperty("评分")
    private String finalScore;

    /**
     * 是否是新人 1是 0否
     */
    @ApiModelProperty("是否是新人 1是 0否")
    private Integer isNewPeople;


    /**
     * 接单状态:0下线 1上线
     */
    @ApiModelProperty("接单状态:0下线 1上线")
    private Integer shopState;
    /**
     * 是否是会员 0否 1是
     */
    @ApiModelProperty("是否是会员 0否 1是")
    private Integer isVip;

    /**
     * 是否是会员 0否 1是
     */
    @ApiModelProperty("是否是会员 0否 1是")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime vipExpireTime;
}
