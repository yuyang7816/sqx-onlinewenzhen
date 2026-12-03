package com.sqx.modules.app.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.modules.app.entity.UserMoneyDetails;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;

@Mapper
public interface UserMoneyDetailsDao extends BaseMapper<UserMoneyDetails> {
    Double monthIncome(@Param("date") String date, @Param("userId") Long userId);

    IPage<HashMap<String, Object>> getRankingList(@Param("pages") Page<HashMap<String, Object>> pages, @Param("classify") Integer classify);

    IPage<HashMap<String, Object>> getAgentProfitList(Page<HashMap<String, Object>> pages, Long userId);

    BigDecimal getIncome(@Param("userId") Long userId, @Param("dateTime") LocalDateTime dateTime);

    BigDecimal sumInviterAmount(@Param("userId") Long userId);

    BigDecimal sumUserInviterAmount(@Param("byUserId") Long byUserId, @Param("userId") Long userId);
}
