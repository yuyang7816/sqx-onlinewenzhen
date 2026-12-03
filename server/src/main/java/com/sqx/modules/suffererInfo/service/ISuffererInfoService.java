package com.sqx.modules.suffererInfo.service;

import com.sqx.modules.suffererInfo.entity.SuffererInfo;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.common.utils.Result;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
/**
 * 患者信息 服务类
 * @author wuChang
 * @since 2023-09-15
 */

public interface ISuffererInfoService extends IService<SuffererInfo> {
    /**
     * 新增或修改患者信息
     */
    Result saveSuffererInfo (SuffererInfo suffererInfo);

    /**
     * 获取改患者信息列表
     */
    IPage<SuffererInfo> getSuffererInfoList(Integer page, Integer limit, SuffererInfo suffererInfo);

    Result mySuffererList(Integer page, Integer limit, Long userId);

    Result doctorSufferList(Integer page, Integer limit, Long doctorId, String sufferName);
}
