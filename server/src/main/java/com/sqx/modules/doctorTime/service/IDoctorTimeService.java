package com.sqx.modules.doctorTime.service;

import com.sqx.modules.doctorTime.entity.DoctorTime;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.common.utils.Result;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.modules.doctorTime.vo.DoctorTimeVo;

import java.util.List;

/**
 * 预约时间配置 服务类
 * @author wuChang
 * @since 2023-09-12
 */

public interface IDoctorTimeService extends IService<DoctorTime> {
    /**
     * 新增或修改预约时间配置
     */
    Result saveDoctorTime (DoctorTime doctorTime);

    /**
     * 获取预约时间配置列表
     */
    IPage<DoctorTimeVo> getDoctorTimeList(Integer page, Integer limit, DoctorTimeVo doctorTimeVo);

    /**
     * 获取时间表及是否过期和占用
     * @param riderUserId 医生id
     * @param dateTime 要查询的日期
     * @return
     */
    List<DoctorTime> getTimeList(Long riderUserId, String dateTime);
}
