package com.sqx.modules.platformDepartment.service;

import com.sqx.common.utils.Result;
import com.sqx.modules.platformDepartment.domain.bo.PlatformDepartmentPageBo;
import com.sqx.modules.platformDepartment.entity.PlatformDepartment;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author Administrator
* @description 针对表【platform_department(平台科室)】的数据库操作Service
* @createDate 2025-02-12 14:29:02
*/
public interface PlatformDepartmentService extends IService<PlatformDepartment> {

    Result saveBody(PlatformDepartment platformDepartment);

    Result pageInfo(PlatformDepartmentPageBo platformDepartmentPageBo);

    Result updateInfo(PlatformDepartment platformDepartment);

    Result delete(Long id);
}
