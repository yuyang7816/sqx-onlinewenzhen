package com.sqx.modules.doctorTime.dao;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.modules.doctorTime.entity.DoctorTime;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.sqx.modules.doctorTime.vo.DoctorTimeVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 * 预约时间配置 Mapper 接口
 * </p>
 *
 * @author wuChang
 * @since 2023-09-12
 */
@Mapper
public interface DoctorTimeDao extends BaseMapper<DoctorTime> {

    IPage<DoctorTimeVo> getDoctorTimeList(@Param("pages") Page<DoctorTimeVo> pages, @Param("doctorTimeVo") DoctorTimeVo doctorTimeVo);
}
