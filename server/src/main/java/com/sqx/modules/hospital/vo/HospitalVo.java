package com.sqx.modules.hospital.vo;

import com.sqx.modules.department.entity.Department;
import com.sqx.modules.hospital.entity.Hospital;
import com.sqx.modules.userCertification.entity.UserCertification;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Data
public class HospitalVo extends Hospital implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 医生人数
     */
    private Integer doctorCount;
    /**
     * 好评率
     */
    private Integer goodProportion;
    /**
     * 科室名称
     */
    private String departmentName;
    /**
     * 搜索
     */
    private String search;

    /**
     * 医生信息列表
     */
    private List<UserCertification> userCertificationList;

    @ApiModelProperty("医院科室列表")
    private List<Department> departmentList;

    @ApiModelProperty("医院科室id列表, 前端需要")
    private List<Long> departmentIdList;
}
