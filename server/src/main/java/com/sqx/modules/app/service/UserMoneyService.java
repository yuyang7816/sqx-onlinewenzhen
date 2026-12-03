package com.sqx.modules.app.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.common.utils.PageUtils;
import com.sqx.common.utils.Result;
import com.sqx.modules.app.entity.UserMoney;
import com.sqx.modules.app.entity.UserMoneyDetails;
import org.springframework.web.bind.annotation.RequestAttribute;

import java.math.BigDecimal;

public interface UserMoneyService extends IService<UserMoney> {

    UserMoney selectUserMoneyByUserId(Long userId);

    void updateSafetyMoneyWay(Long id,Integer safetyMoneyWay,String orderNo);

    void updateMoney(int i, Long userId, BigDecimal money);

    void updateSafetyMoney(int i, Long userId, BigDecimal money);



    PageUtils balanceDetailed(@RequestAttribute Long userId, Page<UserMoneyDetails> ipage);

    Result profitDetailed(@RequestAttribute Long userId, IPage ipage);

    Result refundSafetMoney(Long userId);

    Result paySafetyMoney(Long userId);

    Result payOrder(Long userId, Long indentId);

    void payMoneyCallBack(Long userId,Long  helpClassifyId,Integer classify);

    void rateParentUserMoney(BigDecimal money, Long userId ,String ordersNo);
}
