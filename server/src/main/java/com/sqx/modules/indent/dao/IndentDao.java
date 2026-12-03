package com.sqx.modules.indent.dao;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.modules.indent.entity.Indent;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.sqx.modules.indent.vo.IndentVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.List;

/**
 * <p>
 * 订单表 Mapper 接口
 * </p>
 *
 * @author wuChang
 * @since 2023-09-12
 */
@Mapper
public interface IndentDao extends BaseMapper<Indent> {

    IPage<IndentVo> getMyIndentList(@Param("pages") Page<IndentVo> pages, @Param("userId") Long userId, @Param("indentStatus") Integer indentStatus, @Param("suffererInfoId") Long suffererInfoId);

    List<Indent> getFinishOrder();

    IndentVo getIndentInfo(@Param("indentId") Long indentId);

    IPage<IndentVo> getAdminIndentList(@Param("pages") Page<IndentVo> pages, @Param("startTime") String startTime, @Param("endTime") String endTime, @Param("indentVo") IndentVo indentVo);

    IPage<IndentVo> getRiderIndentList(@Param("pages") Page<IndentVo> pages, @Param("riderUserId") Long riderUserId, @Param("userId") Long userId, @Param("indentStatus") Integer indentStatus);

    int updateRiderBalance(BigDecimal balance, Long userId);

    int getResidueCount(@Param("userId") Long userId, @Param("riderUserId") Long riderUserId);

    Indent getEarliestIndent(@Param("userId") Long userId, @Param("focusedUserId") Long focusedUserId);

    HashMap<String, Object> getDateIndentCount(@Param("date") LocalDateTime date, @Param("riderUserId") Long riderUserId);

    Indent getHopeDate(@Param("riderUserId") Long riderUserId);

    IPage<Indent> getTodayIndent(@Param("pages") Page<Indent> pages, @Param("riderUserId") Long riderUserId);

    int getTodayCount(@Param("riderUserId") Long riderUserId, @Param("indentStatus") int indentStatus);

    Indent getMakeTime(@Param("riderUserId") Long riderUserId, @Param("localTime") LocalTime localTime, @Param("localDate") LocalDate localDate);
}
