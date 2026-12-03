package com.sqx.modules.indent.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.common.utils.Result;
import com.sqx.modules.indent.entity.Indent;
import com.sqx.modules.indent.vo.IndentVo;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;

/**
 * 订单表 服务类
 * @author wuChang
 * @since 2023-09-12
 */

public interface IIndentService extends IService<Indent> {
    /**
     * 检测是否能下单
     * @param indent
     * @return
     */
    Result checkDoctor(Indent indent);

    /**
     * 新增或修改订单表
     */
    Result saveIndent (Indent indent);


    Result indentCallback(Long indentId, BigDecimal indentMoney, int classify);

    IPage<IndentVo> getMyIndentList(Integer page, Integer limit, Long userId, Integer indentStatus, Long suffererInfoId);

    List<Indent> getFinishOrder();

    Result cancelIndent(Long userId, Long indentId);

    void setCommission(Indent indent, Integer classify);

    IndentVo getIndentInfo(Long indentId);

    IPage<IndentVo> getAdminIndentList(Integer page, Integer limit, String startTime, String endTime, IndentVo indentVo);

    IPage<IndentVo> getRiderIndentList(Integer page, Integer limit,Long riderUserId,Long userId, Integer indentStatus);

    /**
     * 完成订单
     * @param userId 用户id
     * @param indentId 订单id
     * @param auto 是否自动完成
     */
    Result finishIndent(Long userId, Long indentId, Boolean auto);

    Result startIndent(Long userId, Long indentId);

    IPage<Indent> getPatientList(Integer page, Integer limit, Long userId);

    List<HashMap<String,Object>> getHopeInfo(Long riderUserId);

    HashMap<String,Object> getHopeTips(Long riderUserId);

    IPage<Indent> getTodayIndent(Integer page, Integer limit, Long riderUserId);

    HashMap<String,Object> getTodayIndentCount(Long riderUserId);

    HashMap<String,Object> getMyStatistics(Long riderUserId);

    HashMap<String,Object> yesterdayData(Long userId);

    Boolean updateHopeDateTime(Long userId, Long indentId, String hopeDateTime);

    Result getAdminTakeIndentList(Integer page, Integer limit, Long userId);
}
