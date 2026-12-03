package com.sqx.modules.follow.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.sqx.modules.app.service.UserService;
import com.sqx.modules.follow.entity.Follow;
import com.sqx.modules.follow.dao.FollowDao;
import com.sqx.modules.follow.service.IFollowService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.modules.userCertification.service.IUserCertificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.sqx.common.utils.Result;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;

/**
 * 关注 服务实现类
 *
 * @author wuChang
 * @since 2023-09-15
 */
@Service
public class FollowServiceImpl extends ServiceImpl<FollowDao, Follow> implements IFollowService {
    @Autowired
    private IUserCertificationService certificationService;
    @Autowired
    private UserService userService;

    @Override
    public Result saveFollow(Follow follow) {
        if (follow.getUserId().equals(follow.getByUserId())) {
            return Result.error("你不能关注自己");
        }
        Follow one = baseMapper.selectOne(new QueryWrapper<>(follow));
        if (one != null) {
            return Result.upStatus(baseMapper.deleteById(one.getFollowId()));
        } else {
            follow.setCreateTime(LocalDateTime.now());
            return Result.upStatus(baseMapper.insert(follow));
        }
    }

    @Override
    public IPage<Follow> getFollowList(Integer page, Integer limit, Follow follow) {
        Page<Follow> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
            pages.setSize(-1);
        }
        IPage<Follow> selectPage = baseMapper.selectPage(pages, new QueryWrapper<>(follow).orderByDesc("create_time"));
        for (Follow record : selectPage.getRecords()) {
            record.setUserCertificationVo(userService.getDoctorInfo(null, record.getByUserId()));
        }
        return selectPage;
    }

    @Override
    public IPage<Follow> getFansList(Integer page, Integer limit, Follow follow) {
        Page<Follow> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
            pages.setSize(-1);
        }

        IPage<Follow> fansPage = baseMapper.selectPage(pages, new QueryWrapper<>(follow).orderByDesc("create_time"));

        for (Follow record : fansPage.getRecords()) {
            record.setUserEntity(userService.getById(record.getUserId()));
        }

        return fansPage;
    }
}
