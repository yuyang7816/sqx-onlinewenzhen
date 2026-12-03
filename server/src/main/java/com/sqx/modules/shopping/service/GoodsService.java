package com.sqx.modules.shopping.service;

import com.sqx.modules.shopping.entity.SelfGoods;
import com.sqx.modules.shopping.entity.SelfGoodsAttr;
import com.sqx.modules.shopping.entity.dto.CircleGoodFormDTO;
import com.sqx.modules.shopping.entity.dto.CircleGoodsDTO;
import com.sqx.modules.shopping.utils.Result;
import org.springframework.data.domain.Page;

import java.util.List;

public interface GoodsService {
    //后台管理商品列表
    Result findAll(Integer page, Integer size, String title, String type, Integer status,Integer isSelect,Integer isRecommend,String circleId,String notcircleId);

    //虚拟商品列表
    Result goodsVirtualList(Integer page, Integer size, String title, String type, Integer status);

    //用户端商品列表
    Result findAllByUser(Integer page, Integer size, String type,String brandId, String title, String sort);

    //查询
    Result findOne(Long id);

    SelfGoods findById(Long goodsId);

    //删除
    Result delete(Long id);

    Result searchBrandList(String title);

    void updateGoods(SelfGoods goods);

    //添加
    Result saveBody(SelfGoods entity);

    //修改
    Result updateBody(SelfGoods entity);

    //精选商品
    Result selectGoods(Integer page, Integer size, String sort);

    //热卖榜单
    Result selling(Integer page, Integer size, String sort);

    //每日上新
    Result news(Integer page, Integer size, String sort);

    //每日推荐
    Result recommend(Integer page, Integer size, String sort);

    //首页商品
    Result homeGoods(Integer page, Integer size);

    //添加精选好物
    Result addSelectGoods(Long id);

    //删除精选好物
    Result deleteSelectGoods(String ids);

    //后台管理添加每日推荐
    Result addRecommend(Long id);

    //后台管理删除每日推荐
    Result deleteRecommend(String ids);

    //商品销量+1
    void salesAddOne(Long id);

    //生成属性
    Result isFormatAttr(SelfGoodsAttr attr, String coverImg, String originalPrice, String price, String memberPrice);

    //单规格生成属性
    Result onlyFormatAttr(String coverImg, String originalPrice, String price, String memberPrice);

    //回显属性
    Result formatAttr(Long goodsId);

    //回显属性值
    Result findAttrValue(Long goodsId);

    //商品上下架
    Result updateStatus(Long goodsId);

    Page<SelfGoods> findByPage(Integer pageNum, Integer pageSize, String content);

    //圈子商品上架下架
    Result showCircle(CircleGoodsDTO circleGoodsDTO);


    Result queryCircleGoods(CircleGoodFormDTO circleActivityFormDTO);

    Result findByIdList(String idList);
}
