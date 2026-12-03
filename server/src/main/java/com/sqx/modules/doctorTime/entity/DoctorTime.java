package com.sqx.modules.doctorTime.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.LocalTime;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.sqx.modules.userCertification.vo.UserCertificationVo;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 预约时间配置
 *
 * @author wuChang
 * @since 2023-09-12
 */
@Data
@TableName("doctor_time")
public class DoctorTime implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 时间id
     */
    @ApiModelProperty("时间id")
    @TableId(value = "time_id", type = IdType.AUTO)
    private Long timeId;

    /**
     * 医生userId
     */
    @ApiModelProperty("医生userId")
    private Long userId;
    /**
     * 排序
     */
    private int sort;
    /**
     * 时间选项
     */
    @ApiModelProperty("时间选项")
    @JsonFormat(pattern = "HH:mm:ss")
    private LocalTime optionTime;

    /**
     * 创建时间
     */
    @ApiModelProperty("创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    /**
     * 是否已被预约0否 1是
     */
    @TableField(exist = false)
    private int isMake;
    /**
     * 是否已过期(小于当前时间)0否 1是
     */
    @TableField(exist = false)
    private int isExpire;

}
