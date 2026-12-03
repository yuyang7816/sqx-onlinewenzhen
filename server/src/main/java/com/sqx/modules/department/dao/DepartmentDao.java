package com.sqx.modules.department.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.modules.department.entity.Department;
import com.sqx.modules.department.vo.DepartmentOut;
import com.sqx.modules.hospital.bo.HospitalListByDepartmentIdGetBo;
import com.sqx.modules.hospital.vo.HospitalVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author wuchang
 * @since 2022-11-02
 */
@Mapper
public interface DepartmentDao extends BaseMapper<Department> {

    List<DepartmentOut> departmentExcelOut(@Param("startTime") String startTime, @Param("endTime") String endTime, @Param("department") Department department);

    List<Department> firstDepartmentList(@Param("hospitalId") Long hospitalId);

    List<Department> secondDepartmentListBatch(@Param("firstDepartmentIds") List<Long> firstDepartmentIds);

    List<Long> getChildrenIds(@Param("departmentId") Long departmentId);

    IPage<HospitalVo> getHospitalList(Page<HospitalVo> initPage, @Param("params") HospitalListByDepartmentIdGetBo hospitalListByDepartmentIdGetBo);
}
