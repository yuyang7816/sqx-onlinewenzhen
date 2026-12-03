package com.sqx.modules.app.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.common.utils.Result;
import com.sqx.modules.app.dao.UserDao;
import com.sqx.modules.app.dao.UserMoneyDetailsDao;
import com.sqx.modules.app.entity.UserEntity;
import com.sqx.modules.app.entity.UserMoneyDetails;
import com.sqx.modules.app.service.UserMoneyDetailsService;
import com.sqx.modules.app.service.UserService;
import com.sqx.modules.indent.dao.IndentDao;
import com.sqx.modules.indent.entity.Indent;
import com.sqx.modules.indent.service.IIndentService;
import com.sqx.modules.suffererInfo.dao.SuffererInfoDao;
import com.sqx.modules.suffererInfo.entity.SuffererInfo;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;

@Service
public class UserMoneyDetailsServiceImpl extends ServiceImpl<UserMoneyDetailsDao, UserMoneyDetails> implements UserMoneyDetailsService {
    @Autowired
    private UserMoneyDetailsDao userMoneyDetailsDao;
    @Autowired
    private IndentDao indentDao;
    @Autowired
    private UserDao userDao;
    @Autowired
    private SuffererInfoDao suffererInfoDao;

    @Override
    public IPage<UserMoneyDetails> queryUserMoneyDetails(Integer page, Integer limit,UserMoneyDetails userMoneyDetails) {
        Page<UserMoneyDetails> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
            pages.setSize(-1);
        }

        IPage<UserMoneyDetails> userMoneyDetailsIPage = baseMapper.selectPage(pages, new QueryWrapper<>(userMoneyDetails).orderByDesc("create_time"));
        if (CollectionUtils.isNotEmpty(userMoneyDetailsIPage.getRecords())) {
            for (UserMoneyDetails record : userMoneyDetailsIPage.getRecords()) {
                Indent indent = indentDao.selectById(record.getRelationId());
                UserEntity userEntity = userDao.selectById(indent.getUserId());
                SuffererInfo suffererInfo = suffererInfoDao.selectById(indent.getSuffererInfoId());

                record.setUserInfo(userEntity);
                record.setSuffererInfo(suffererInfo);
            }
        }

        return userMoneyDetailsIPage;
    }

    @Override
    public Double monthIncome(String date, Long userId) {
        return baseMapper.monthIncome(date,userId);
    }

    @Override
    public IPage<HashMap<String, Object>> getRankingList(Integer page, Integer limit,Integer classify) {
        Page<HashMap<String, Object>> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
            pages.setSize(-1);
        }
        return userMoneyDetailsDao.getRankingList(pages,classify);



    }

    @Override
    public IPage<HashMap<String,Object>> getAgentProfitList(Long userId, Integer page, Integer limit) {

        Page<HashMap<String,Object>> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
            pages.setSize(-1);
        }
        return userMoneyDetailsDao.getAgentProfitList(pages,userId);
    }

    @Override
    public BigDecimal getIncome(Long userId, LocalDateTime dateTime) {

        return baseMapper.getIncome(userId,dateTime);

    }


}
