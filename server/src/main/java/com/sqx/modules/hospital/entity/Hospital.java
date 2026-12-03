package com.sqx.modules.hospital.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.SqlCondition;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 *
 * </p>
 *
 * @author www.javacoder.top
 * @since 2022-11-02
 */
@Data
public class Hospital implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 医院id
     */
    @ApiModelProperty("医院id")
    @TableId(value = "hospital_id", type = IdType.AUTO)
    private Long hospitalId;

    /**
     * 医院名称
     */
    @ApiModelProperty("医院名称")
    private String hospitalName;

    /**
     * 医院图片
     */
    @ApiModelProperty("医院图片")
    private String hospitalImg;

    /**
     * 医院等级(1:三甲)
     */
    @ApiModelProperty("医院等级(1:三甲)")
    private String hospitalLevel;
    /**
     * 医院性质
     */
    @ApiModelProperty("医院性质")
    private String hospitalNature;

    /**
     * 医院类型 (1:综合医院)
     */
    @ApiModelProperty("医院类型 (1:综合医院)")
    private String hospitalType;

    /**
     * 医院经度
     */
    @ApiModelProperty("医院经度")
    private BigDecimal hospitalLng;

    /**
     * 医院纬度
     */
    @ApiModelProperty("医院纬度")
    private BigDecimal hospitalLat;

    /**
     * 医院简介
     */
    @ApiModelProperty("医院简介")
    private String hospitalDetails;

    /**
     * 省
     */
    @ApiModelProperty("省")
    private String province;

    /**
     * 市
     */
    @ApiModelProperty("市")
    private String city;

    /**
     * 区
     */
    @ApiModelProperty("区")
    private String district;

    /**
     * 详细地址
     */
    @ApiModelProperty("详细地址")
    private String addressDetails;

    /**
     * 是否启用 (0:否 1:是)
     */
    @ApiModelProperty("是否启用 (0:否 1:是)")
    private Integer isEnable;

    /**
     * 医院logo
     */
    @ApiModelProperty("医院logo")
    private String icon;

    /**
     * 城市首字母
     */
    @ApiModelProperty("城市首字母")
    private String cityInitial;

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

    /**
     * 好评率
     */
    @ApiModelProperty("好评率")
    private double goodRate;
}
