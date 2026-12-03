package com.sqx.modules.pay.service;

import com.sqx.common.utils.Result;
import javax.servlet.http.HttpServletRequest;


/**
 * @author fang
 * @date 2020/2/26
 */
public interface WxService {



    Result payOrder(Long indentId, Integer classify, HttpServletRequest request) throws Exception;

    String payBack(String resXml,Integer type);

    boolean refund(String ordersNo);

    Result buyVip(Long userId, Long vipId, Integer classify, HttpServletRequest request) throws Exception;

    Result payMoney(Long userId, Long payClassifyId, Integer classify,HttpServletRequest request) throws Exception;
}