package com.sqx.modules.pay.service;


import com.baomidou.mybatisplus.core.metadata.IPage;
import com.sqx.common.utils.Result;
import com.sqx.modules.app.entity.UserEntity;
import com.sqx.modules.pay.domain.vo.SumCashVO;
import com.sqx.modules.pay.entity.CashOut;

import java.util.HashMap;
import java.util.List;

public interface CashOutService {

    IPage<CashOut> selectCashOutList(Integer page, Integer limit, CashOut cashOut);

    int saveBody(CashOut cashOut);

    int update(CashOut cashOut);

    CashOut selectById(Long id);

    void cashOutSuccess(UserEntity userByWxId, String date, String money, String payWay, String url);

    List<CashOut> selectCashOutLimit3();

    void refundSuccess(UserEntity userByWxId, String date, String money, String url, String content);


    Double sumMoney(String time, Integer flag);

    Integer countMoney(String time, Integer flag);

    Integer stayMoney(String time, Integer flag);

    void updateMayMoney(int i, Long userId, Double money);

    Result cashMoney(Long userId, Double money,Integer classify);

    HashMap<String,Object> statisticsMoney(String time, Integer flag);

    HashMap<String,Object> payMember(String time, Integer flag);

    IPage<CashOut> selectAdminHelpProfit(Integer page, Integer limit, String startTime, String endTime, CashOut cashOut);

    SumCashVO sumCash(Long userId);

    Result doctorCashMoney(Long userId, Double money, Integer classify);
}
