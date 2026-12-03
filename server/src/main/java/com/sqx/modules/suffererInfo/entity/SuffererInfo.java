package com.sqx.modules.suffererInfo.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 *
 * 患者信息
 *
 * @author wuChang
 * @since 2023-09-15
 */
@Data
@TableName("sufferer_info")
public class SuffererInfo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 患者id
     */
    @ApiModelProperty("患者id")
    @TableId(value = "info_id", type = IdType.AUTO)
    private Long infoId;

    /**
     * 用户id
     */
    @ApiModelProperty("用户id")
    private Long userId;

    /**
     * 姓名
     */
    @TableField(condition = SqlCondition.LIKE)
    @ApiModelProperty("姓名")
    private String name;

    /**
     * 证件号
     */
    @TableField(condition = SqlCondition.LIKE)
    @ApiModelProperty("证件号")
    private String idNumber;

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
     * 体重
     */
    @ApiModelProperty("体重")
    private Double weight;

    /**
     * 血型
     */
    @ApiModelProperty("血型")
    private String bloodType;

    /**
     * 过敏史 0无 1有
     */
    @ApiModelProperty("过敏史 0无 1有")
    private Integer allergyHistory;

    /**
     * 肝功能 0异常 1正常
     */
    @ApiModelProperty("肝功能 0异常 1正常")
    private Integer liverFunction;

    /**
     * 肾功能 0异常 1正常
     */
    @ApiModelProperty("肾功能 0异常 1正常")
    private Integer renalFunction;

    /**
     * 吸烟史 0无 1有
     */
    @ApiModelProperty("吸烟史 0无 1有")
    private Integer isSmoke;

    /**
     * 饮酒史 0无 1有
     */
    @ApiModelProperty("饮酒史 0无 1有")
    private Integer isDrink;

    /**
     * 孕育史 0无 1怀孕中 2哺育中
     */
    @ApiModelProperty("孕育史 0无 1怀孕中 2哺育中")
    private Integer isPregnant;

    /**
     * 创建时间
     */
    @ApiModelProperty("创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;


}
