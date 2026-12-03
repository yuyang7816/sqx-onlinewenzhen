package com.sqx.modules.division.service;

import com.sqx.common.utils.Result;
import com.sqx.modules.division.entity.AdministrativeDivision;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author Administrator
* @description 针对表【administrative_division(国内行政区划)】的数据库操作Service
* @createDate 2025-01-15 15:34:54
*/
public interface AdministrativeDivisionService extends IService<AdministrativeDivision> {

    Result listCityByInitials(String initials);
}
