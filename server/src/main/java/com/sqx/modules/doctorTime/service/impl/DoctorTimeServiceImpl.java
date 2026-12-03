package com.sqx.modules.doctorTime.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.sqx.modules.doctorTime.entity.DoctorTime;
import com.sqx.modules.doctorTime.dao.DoctorTimeDao;
import com.sqx.modules.doctorTime.service.IDoctorTimeService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.modules.doctorTime.vo.DoctorTimeVo;
import com.sqx.modules.indent.dao.IndentDao;
import com.sqx.modules.indent.entity.Indent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.sqx.common.utils.Result;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

/**
 * 预约时间配置 服务实现类
 *
 * @author wuChang
 * @since 2023-09-12
 */
@Service
public class DoctorTimeServiceImpl extends ServiceImpl<DoctorTimeDao, DoctorTime> implements IDoctorTimeService {
    @Autowired
    private IndentDao indentDao;

    @Override
    public Result saveDoctorTime(DoctorTime doctorTime) {
        QueryWrapper<DoctorTime> queryWrapper = new QueryWrapper<DoctorTime>().eq("option_time", doctorTime.getOptionTime()).eq("user_id", doctorTime.getUserId());

        if (doctorTime.getTimeId() != null) {
            queryWrapper.ne("time_id", doctorTime.getTimeId());
        }
        Integer count = baseMapper.selectCount(queryWrapper);
        if (count>0){
            return Result.error("当前时间已存在");
        }

        if (doctorTime.getTimeId() == null) {
            doctorTime.setCreateTime(LocalDateTime.now());
            return Result.upStatus(baseMapper.insert(doctorTime));
        } else {
            return Result.upStatus(baseMapper.updateById(doctorTime));
        }
    }

    @Override
    public IPage<DoctorTimeVo> getDoctorTimeList(Integer page, Integer limit, DoctorTimeVo doctorTimeVo) {
        Page<DoctorTimeVo> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
            pages.setSize(-1);
        }
        return baseMapper.getDoctorTimeList(pages, doctorTimeVo);
    }

    /**
     * 获取时间表及是否过期和占用
     * @param riderUserId 医生id
     * @param dateTime 要查询的日期
     * @return
     */
    @Override
    public List<DoctorTime> getTimeList(Long riderUserId, String dateTime) {
        List<DoctorTime> timeList = baseMapper.selectList(new QueryWrapper<DoctorTime>().eq("user_id", riderUserId).orderByAsc("sort"));
        String[] split = dateTime.split("-");
        //要查询的是日期
        LocalDate localDate = LocalDate.of(Integer.parseInt(split[0]), Integer.parseInt(split[1]), Integer.parseInt(split[2]));

        for (DoctorTime doctorTime : timeList) {
            LocalDateTime localDateTime = localDate.atTime(doctorTime.getOptionTime());

            if (localDateTime.isBefore(LocalDateTime.now())) {
                doctorTime.setIsExpire(1);
            }
            Indent indent = indentDao.getMakeTime(riderUserId, doctorTime.getOptionTime(), localDate);
            if (indent != null) {
                doctorTime.setIsMake(1);
            }
        }
        return timeList;
    }
}
