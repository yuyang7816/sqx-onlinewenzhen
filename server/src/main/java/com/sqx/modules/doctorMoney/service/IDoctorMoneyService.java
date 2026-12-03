package com.sqx.modules.doctorMoney.service;

import com.sqx.modules.doctorMoney.entity.DoctorMoney;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.common.utils.Result;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
/**
 * 服务价格 服务类
 * @author wuChang
 * @since 2023-09-19
 */

public interface IDoctorMoneyService extends IService<DoctorMoney> {
    /**
     * 新增或修改服务价格
     */
    Result saveDoctorMoney (DoctorMoney doctorMoney);

    /**
     * 获取改服务价格列表
     */
    IPage<DoctorMoney> getDoctorMoneyList(Integer page, Integer limit, DoctorMoney doctorMoney);
}
