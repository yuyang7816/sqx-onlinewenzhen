package com.sqx.modules.shopping.entity.dto;

import lombok.Data;

/**
 * @description：TODO
 * @author： qiao
 * @create： 2024/6/4 17:47
 */
@Data
public class CircleGoodsDTO {
    /*
    * 圈子id
    * */
    private Integer circleId;
    /*
    * 商品id
    * */
    private String goodIds;
    /*
    * 0下架 1上架
    * */
    private Integer circleShow;
}
