package com.sqx.modules.suffererInfo.dao;

import com.sqx.modules.suffererInfo.entity.SuffererInfo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 * 患者信息 Mapper 接口
 * </p>
 *
 * @author wuChang
 * @since 2023-09-15
 */
@Mapper
public interface SuffererInfoDao extends BaseMapper<SuffererInfo> {

    List<SuffererInfo> doctorSufferList(@Param("doctorId") Long doctorId, @Param("sufferName") String sufferName);
}
