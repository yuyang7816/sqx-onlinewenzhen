package com.sqx.modules.doctorMoney.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.sqx.modules.doctorMoney.entity.DoctorMoney;
import com.sqx.modules.doctorMoney.dao.DoctorMoneyDao;
import com.sqx.modules.doctorMoney.service.IDoctorMoneyService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import com.sqx.common.utils.Result;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * 服务价格 服务实现类
 *
 * @author wuChang
 * @since 2023-09-19
 */
@Service
public class DoctorMoneyServiceImpl extends ServiceImpl<DoctorMoneyDao, DoctorMoney> implements IDoctorMoneyService {


    @Override
    public Result saveDoctorMoney(DoctorMoney doctorMoney) {
        if (doctorMoney.getServiceId() != null) {
            return Result.upStatus(baseMapper.updateById(doctorMoney));
        } else {
            doctorMoney.setCreateTime(LocalDateTime.now());
            return Result.upStatus(baseMapper.insert(doctorMoney));
        }
    }

    @Override
    public IPage<DoctorMoney> getDoctorMoneyList(Integer page, Integer limit, DoctorMoney doctorMoney) {
        Page<DoctorMoney> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
            pages.setSize(-1);
        }
        return baseMapper.selectPage(pages, new QueryWrapper<DoctorMoney>().eq(Objects.nonNull(doctorMoney.getUserId()), "user_id", doctorMoney.getUserId()).orderByAsc("sort"));
    }
}
