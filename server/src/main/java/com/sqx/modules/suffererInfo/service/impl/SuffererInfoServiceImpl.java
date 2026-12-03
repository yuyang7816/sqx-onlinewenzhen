package com.sqx.modules.suffererInfo.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.common.utils.Result;
import com.sqx.modules.app.dao.UserDao;
import com.sqx.modules.suffererInfo.dao.SuffererInfoDao;
import com.sqx.modules.suffererInfo.entity.SuffererInfo;
import com.sqx.modules.suffererInfo.service.ISuffererInfoService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

/**
 * 患者信息 服务实现类
 *
 * @author wuChang
 * @since 2023-09-15
 */
@Service
public class SuffererInfoServiceImpl extends ServiceImpl<SuffererInfoDao, SuffererInfo> implements ISuffererInfoService {

    @Autowired
    private UserDao userDao;

    @Override
    public Result saveSuffererInfo(SuffererInfo suffererInfo) {
        if (suffererInfo.getInfoId() != null) {
            return Result.upStatus(baseMapper.updateById(suffererInfo));
        } else {
            suffererInfo.setCreateTime(LocalDateTime.now());
            return Result.upStatus(baseMapper.insert(suffererInfo));
        }
    }

    @Override
    public IPage<SuffererInfo> getSuffererInfoList(Integer page, Integer limit, SuffererInfo suffererInfo) {
        Page<SuffererInfo> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
            pages.setSize(-1);
        }

        QueryWrapper<SuffererInfo> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(Objects.nonNull(suffererInfo.getUserId()), SuffererInfo::getUserId, suffererInfo.getUserId())
                .like(StringUtils.isNotBlank(suffererInfo.getName()), SuffererInfo::getName, suffererInfo.getName())
                .like(StringUtils.isNotBlank(suffererInfo.getIdNumber()), SuffererInfo::getIdNumber, suffererInfo.getIdNumber())
                .orderByDesc(SuffererInfo::getCreateTime);
        return baseMapper.selectPage(pages, queryWrapper);
    }

    @Override
    public Result mySuffererList(Integer page, Integer limit, Long userId) {
        Page<SuffererInfo> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
            pages.setSize(-1);
        }

        QueryWrapper<SuffererInfo> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SuffererInfo::getUserId, userId);
        IPage<SuffererInfo> suffererInfoIPage = this.page(pages, queryWrapper);

        return Result.success().put("data", suffererInfoIPage);
    }

    @Override
    public Result doctorSufferList(Integer page, Integer limit, Long doctorId, String sufferName) {
        List<SuffererInfo> suffererInfoList = baseMapper.doctorSufferList(doctorId, sufferName);

        return Result.success().put("data", suffererInfoList);
    }
}
