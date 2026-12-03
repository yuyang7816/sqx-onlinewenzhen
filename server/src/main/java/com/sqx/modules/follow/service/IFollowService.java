package com.sqx.modules.follow.service;

import com.sqx.modules.follow.entity.Follow;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.common.utils.Result;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
/**
 * 关注 服务类
 * @author wuChang
 * @since 2023-09-15
 */

public interface IFollowService extends IService<Follow> {
    /**
     * 新增或修改关注
     */
    Result saveFollow (Follow follow);

    /**
     * 获取改关注列表
     */
    IPage<Follow> getFollowList(Integer page, Integer limit, Follow follow);

    IPage<Follow> getFansList(Integer page, Integer limit, Follow follow);
}
