package com.sqx.modules.platformDepartment.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

/**
 * 平台科室
 * @TableName platform_department
 */
@TableName(value ="platform_department")
@Data
public class PlatformDepartment implements Serializable {
    /**
     * 科室id
     */
    @TableId(type = IdType.AUTO)
    private Long departmentId;

    /**
     * 科室名称
     */
    private String departmentName;

    /**
     * 排序
     */
    private Integer sort;

    /**
     * 描述
     */
    private String remark;

    /**
     * 是否常见 1常见 2非常见
     */
    private Integer familiar;

    /**
     * 科室图标
     */
    private String img;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}