package com.sqx.modules.hospitalDepartment.db.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author chengming
 * @since 2025/7/29
 */
@Data
public class HospitalDepartment {

    @ApiModelProperty("id")
    @TableId(type = IdType.AUTO)
    private Long id;

    @ApiModelProperty("医院id")
    private Long hospitalId;

    @ApiModelProperty("科室id")
    private Long departmentId;
}
