package com.sqx.modules.patientInfo.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.sqx.modules.patientInfo.entity.PatientInfo;
import com.sqx.modules.patientInfo.dao.PatientInfoMapper;
import com.sqx.modules.patientInfo.service.IPatientInfoService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import com.sqx.common.utils.Result;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.springframework.beans.factory.annotation.Autowired;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;

/**
 * 病情档案 服务实现类
 *
 * @author wuChang
 * @since 2023-09-12
 */
@Service
public class PatientInfoServiceImpl extends ServiceImpl<PatientInfoMapper, PatientInfo> implements IPatientInfoService {


    @Override
    public Result savePatientInfo(PatientInfo patientInfo) {
        if (patientInfo.getPatientId() != null) {
            patientInfo.setCreateTime(LocalDateTime.now());
            return Result.upStatus(baseMapper.insert(patientInfo));
        } else {
            Integer selectCount = baseMapper.selectCount(new QueryWrapper<PatientInfo>().eq("user_id", patientInfo.getUserId()));
            if (selectCount > 0) {
                return Result.error("只能添加一个病情档案");
            }
            return Result.upStatus(baseMapper.updateById(patientInfo));
        }
    }

    @Override
    public IPage<PatientInfo> getPatientInfoList(Integer page, Integer limit, PatientInfo patientInfo) {
        Page<PatientInfo> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
            pages.setSize(-1);
        }
        return baseMapper.getPatientInfoList(pages, patientInfo);
    }

    @Override
    public Result deletePatientInfo(Long userId, Long patientId) {
        PatientInfo patientInfo = baseMapper.selectById(patientId);
        if (userId != null) {
            if (!patientInfo.getUserId().equals(userId)) {
                return Result.error("您无权操作");
            }
        }
        return Result.upStatus(baseMapper.deleteById(patientId));
    }
}
