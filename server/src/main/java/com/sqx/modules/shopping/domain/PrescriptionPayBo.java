package com.sqx.modules.shopping.domain;

import com.sqx.modules.shopping.entity.SelfGoods;
import com.sqx.modules.shopping.entity.SelfOrders;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author chengming
 * @since 2025/2/10
 */
@Data
public class PrescriptionPayBo {

    /**
     * 商品列表
     */
    private List<SelfOrders> selfOrdersList;

    /**
     * 医生id
     */
    private Long doctorId;

    /**
     * 金额
     */
    private BigDecimal amount;

    /**
     * 用户id
     */
    private Long userId;

    /**
     * 支付类型 1: app 2/4: 公众号/h5 3:小程序
     */
    private Integer tradeType;

    /**
     * 地址id
     */
    private Long addressId;
}
