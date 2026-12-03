package com.sqx.modules.doctorTime.vo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.sqx.modules.doctorTime.entity.DoctorTime;
import lombok.Data;

import java.io.Serializable;

@Data
public class DoctorTimeVo extends DoctorTime implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 医院名称
     */
    private String hospitalName;
    /**
     * 医院等级
     */
    private String hospitalLevel;
    /**
     * 科室名称
     */
    private String departmentName;

    /**
     * 真实姓名
     */
    private String realName;

    /**
     * 手机号
     */
    private String phone;
}
