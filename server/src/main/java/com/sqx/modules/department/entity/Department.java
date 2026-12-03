package com.sqx.modules.department.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 *
 * </p>
 *
 * @author wuchang
 * @since 2022-11-02
 */
@Data
public class Department implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 科室id
     */
    @ApiModelProperty("科室id")
    @TableId(value = "department_id", type = IdType.AUTO)
    private Long departmentId;

    /**
     * 医院id
     */
    @ApiModelProperty("医院id")
    private Long hospitalId;

    /**
     * 科室名称
     */
    @ApiModelProperty("科室名称")
    private String departmentName;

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
     * 是否启用(0否 1是)
     */
    @ApiModelProperty("是否启用(0否 1是)")
    private Integer isEnable;

    /**
     * 所属科室id
     */
    @ApiModelProperty("所属科室id")
    private Long parentId;

    /**
     * 描述
     */
    @ApiModelProperty("描述")
    private String remark;

    @ApiModelProperty("是否常见 1常见 2非常见")
    private Integer familiar;

    @ApiModelProperty("科室图标")
    private String img;

    @TableField(exist = false)
    private List<Department> departmentsList;

}
