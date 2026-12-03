package com.sqx.modules.patientInfo.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 *
 * 病情档案
 *
 * @author wuChang
 * @since 2023-09-12
 */
@Data
@TableName("patient_info")
public class PatientInfo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 信息id
     */
    @ApiModelProperty("信息id")
    @TableId(value = "patient_id", type = IdType.AUTO)
    private Long patientId;

    /**
     * 用户id
     */
    @ApiModelProperty("用户id")
    private Long userId;

    /**
     * 姓名
     */
    @ApiModelProperty("姓名")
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
     * 历史报告
     */
    @ApiModelProperty("历史报告")
    private String describeImg;

    /**
     * 创建时间
     */
    @ApiModelProperty("创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;
    /**
     * 用户手机号
     */
    @TableField(exist = false)
    private String phone;
    /**
     * 用户昵称
     */
    @TableField(exist = false)
    private String userName;


}
