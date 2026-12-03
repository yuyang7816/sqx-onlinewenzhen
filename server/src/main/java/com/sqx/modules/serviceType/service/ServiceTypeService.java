package com.sqx.modules.serviceType.service;

import com.sqx.common.utils.Result;
import com.sqx.modules.serviceType.domain.ServiceTypeUpdateBo;
import com.sqx.modules.serviceType.entity.ServiceType;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author Administrator
* @description 针对表【service_type(医生服务类型)】的数据库操作Service
* @createDate 2025-01-15 16:33:01
*/
public interface ServiceTypeService extends IService<ServiceType> {

    Result listServiceType();

    Result updateBody(ServiceTypeUpdateBo serviceTypeUpdateBo);
}
