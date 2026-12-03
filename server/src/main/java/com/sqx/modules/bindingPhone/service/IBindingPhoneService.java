package com.sqx.modules.bindingPhone.service;

import com.sqx.modules.bindingPhone.entity.BindingPhone;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.common.utils.Result;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
/**
 * 号码绑定 服务类
 * @author wuChang
 * @since 2023-09-18
 */

public interface IBindingPhoneService extends IService<BindingPhone> {

    /**
     * 获取改号码绑定列表
     */
    IPage<BindingPhone> getBindingPhoneList(Integer page, Integer limit, BindingPhone bindingPhone);

    Result bindAxbPhone(Long indentId);

    Result unbindPhone(Long indentId);

    Result getDoctorPhone(Long userId, Long indentId);
}
