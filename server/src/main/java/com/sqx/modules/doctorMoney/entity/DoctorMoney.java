package com.sqx.modules.doctorMoney.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 服务价格
 *
 * @author wuChang
 * @since 2023-09-19
 */
@Data
@TableName("doctor_money")
public class DoctorMoney implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 服务id
     */
    @ApiModelProperty("服务id")
    @TableId(value = "service_id", type = IdType.AUTO)
    private Long serviceId;

    /**
     * 价格
     */
    @ApiModelProperty("价格")
    private BigDecimal money;

    /**
     * 时长(分钟)
     */
    @ApiModelProperty("时长(分钟)")
    private Integer minute;
    /**
     * 服务类型
     */
    @ApiModelProperty("服务类型")
    private Integer serviceType;

    /**
     * 医生id
     */
    @ApiModelProperty("医生id")
    private Long userId;

    /**
     * 排序
     */
    @ApiModelProperty("排序")
    private Integer sort;

    /**
     * 创建时间
     */
    @ApiModelProperty("创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    @ApiModelProperty("服务名称")
    private String title;

    @ApiModelProperty("服务说明")
    private String remark;

    @ApiModelProperty("服务图标")
    private String img;
}
