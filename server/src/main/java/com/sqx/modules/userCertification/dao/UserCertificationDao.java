package com.sqx.modules.userCertification.dao;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.modules.userCertification.entity.UserCertification;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.sqx.modules.userCertification.vo.UserCertificationVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author wuChang
 * @since 2023-09-08
 */
@Mapper
public interface UserCertificationDao extends BaseMapper<UserCertification> {

    IPage<UserCertification> getUserCertificationList(@Param("pages") Page<UserCertification> pages, @Param("userCertification") UserCertification userCertification);

    IPage<UserCertificationVo> getDoctorList(@Param("pages") Page<UserCertificationVo> pages, @Param("vipRate") Double vipRate, @Param("hospitalId") Long hospitalId, @Param("departmentIds") List<Long> departmentIds, @Param("evaluate") Integer evaluate, @Param("city") String city, @Param("sortByPrice") Integer sortByPrice, @Param("searchValue") String searchValue);

    UserCertificationVo getDoctorInfo(Double vipRate, @Param("riderUserId") Long riderUserId);

    List<UserCertificationVo> getListByDepartmentName(@Param("departmentName") String departmentName);

    UserCertificationVo getMyUserCertification(@Param("userId") Long userId);

    UserCertificationVo getDoctorDetails(@Param("doctorUserId") Long doctorUserId);
}
