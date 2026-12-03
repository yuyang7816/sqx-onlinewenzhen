package com.sqx.modules.serviceType.mapper;

import com.sqx.modules.serviceType.entity.ServiceType;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
* @author Administrator
* @description 针对表【service_type(医生服务类型)】的数据库操作Mapper
* @createDate 2025-01-15 16:33:01
* @Entity com.sqx.modules.serviceType.entity.ServiceType
*/
@Mapper
public interface ServiceTypeMapper extends BaseMapper<ServiceType> {

}




