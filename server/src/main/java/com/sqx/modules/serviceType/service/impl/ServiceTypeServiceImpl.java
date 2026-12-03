package com.sqx.modules.serviceType.service.impl;

import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.common.utils.Result;
import com.sqx.modules.serviceType.domain.ServiceTypeUpdateBo;
import com.sqx.modules.serviceType.entity.ServiceType;
import com.sqx.modules.serviceType.service.ServiceTypeService;
import com.sqx.modules.serviceType.mapper.ServiceTypeMapper;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

/**
* @author Administrator
* @description 针对表【service_type(医生服务类型)】的数据库操作Service实现
* @createDate 2025-01-15 16:33:01
*/
@Service
public class ServiceTypeServiceImpl extends ServiceImpl<ServiceTypeMapper, ServiceType>
    implements ServiceTypeService{

    @Override
    public Result listServiceType() {
        List<ServiceType> list = this.list();

        return Result.success().put("data", list);
    }

    @Override
    public Result updateBody(ServiceTypeUpdateBo serviceTypeUpdateBo) {
        this.update(new ServiceType(), new LambdaUpdateWrapper<ServiceType>()
                .eq(ServiceType::getId, serviceTypeUpdateBo.getId())
                .set(StringUtils.isNotBlank(serviceTypeUpdateBo.getName()), ServiceType::getName, serviceTypeUpdateBo.getName())
                .set(StringUtils.isNotBlank(serviceTypeUpdateBo.getRemark()), ServiceType::getRemark, serviceTypeUpdateBo.getRemark())
                .set(StringUtils.isNotBlank(serviceTypeUpdateBo.getImg()), ServiceType::getImg, serviceTypeUpdateBo.getImg())
                .set(Objects.nonNull(serviceTypeUpdateBo.getDefaultAmount()), ServiceType::getDefaultAmount, serviceTypeUpdateBo.getDefaultAmount())
                .set(Objects.nonNull(serviceTypeUpdateBo.getDefaultMinute()), ServiceType::getDefaultMinute, serviceTypeUpdateBo.getDefaultMinute())
        );

        return Result.success();
    }
}




