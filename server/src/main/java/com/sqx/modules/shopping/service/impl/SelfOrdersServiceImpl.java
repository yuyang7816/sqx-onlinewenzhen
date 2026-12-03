package com.sqx.modules.shopping.service.impl;

import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.sqx.common.utils.DateUtils;
import com.sqx.modules.app.entity.UserEntity;
import com.sqx.modules.app.entity.UserMoney;
import com.sqx.modules.app.entity.UserMoneyDetails;
import com.sqx.modules.app.service.UserMoneyDetailsService;
import com.sqx.modules.app.service.UserMoneyService;
import com.sqx.modules.app.service.UserService;
import com.sqx.modules.common.service.CommonInfoService;
import com.sqx.modules.shopping.dao.*;
import com.sqx.modules.shopping.entity.*;
import com.sqx.modules.shopping.service.*;
import com.sqx.modules.shopping.utils.DateUtil;
import com.sqx.modules.shopping.utils.Result;
import com.sqx.modules.shopping.utils.ResultUtil;
import com.sqx.modules.utils.AmountCalUtils;
import com.sqx.modules.utils.excel.ExcelData;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import javax.persistence.criteria.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.UnknownHostException;
import java.text.SimpleDateFormat;
import java.util.*;

@Service
public class SelfOrdersServiceImpl implements OrdersService {
    @Autowired
    private OrdersRepository ordersRepository;
    @Autowired
    private OrdersJpaRepository jpaRepository;
    @Autowired
    private OrdersRelationService ordersRelationService;
    @Autowired
    private GoodsService goodsService;
    @Autowired
    private SelfAliPayService selfAliPayService;
    @Autowired
    private SelfWXService selfWXService;
    @Autowired
    private CommonInfoService commonRepository;
    @Autowired
    private SelfOrdersRemindJpaRepository selfOrdersRemindJpaRepository;
    @Autowired
    private SelfGoodsVirtualService selfGoodsVirtualService;
    @Autowired
    private OrdersRelationJpaRepository ordersRelationJpaRepository;
    @Autowired
    private UserService userService;
    @Autowired
    private GoodsTypeJpaRepository goodsJpaTypeRepository;
    @Autowired
    private SelfGoodsSkuService skuService;
    @Autowired
    private UserMoneyService userMoneyService;
    @Autowired
    private UserMoneyDetailsService userMoneyDetailsService;




    /**
     * 订单列表
     * @param page
     * @param size
     * @param orderNum
     * @param status
     * @return
     */
    @Override
    public Result findAll(Integer page, Integer size, String orderNum, String status, String title,String mobile) {
        //根据时间排序
        Pageable pageable = PageRequest.of(page, size, Sort.by(new Sort.Order(Sort.Direction.DESC, "createAt")));
        // 构造自定义查询条件
        Specification<SelfOrders> queryCondition = new Specification<SelfOrders>() {
            @Override
            public Predicate toPredicate(Root<SelfOrders> root, CriteriaQuery<?> criteriaQuery, CriteriaBuilder criteriaBuilder) {
                List<Predicate> predicateList = new ArrayList<>();
                if (StringUtils.isNotEmpty(orderNum)) {
                    predicateList.add(criteriaBuilder.equal(root.get("orderNum"), orderNum));
                }
                if (!"0".equals(status)) {
                    predicateList.add(criteriaBuilder.equal(root.get("status"), status));
                }
                if (StringUtils.isNotEmpty(title)) {
                    predicateList.add(criteriaBuilder.like(root.get("title"), "%"+title+"%"));
                }
                if (StringUtils.isNotEmpty(mobile)) {
                    predicateList.add(criteriaBuilder.equal(root.get("mobile"), mobile));
                }
                return criteriaBuilder.and(predicateList.toArray(new Predicate[predicateList.size()]));
            }
        };
        Page<SelfOrders> all = jpaRepository.findAll(queryCondition, pageable);
        List<SelfOrders> list = all.getContent();
        List<GoodsType> allType = goodsJpaTypeRepository.findAll();
        for (SelfOrders g : list) {
            for (GoodsType goodsType : allType) {
                Long typeId = g.getType();
                if (typeId!=null && typeId.equals(goodsType.getId())){
                    g.setGoodsType(goodsType);
                }
            }
        }
        return ResultUtil.success(all);
    }

    @Override
    public ExcelData listExcel(String orderNum, String status, String title,String mobile) {
        // 构造自定义查询条件
        // 构造自定义查询条件
        Specification<SelfOrders> queryCondition = new Specification<SelfOrders>() {
            @Override
            public Predicate toPredicate(Root<SelfOrders> root, CriteriaQuery<?> criteriaQuery, CriteriaBuilder criteriaBuilder) {
                List<Predicate> predicateList = new ArrayList<>();
                if (StringUtils.isNotEmpty(orderNum)) {
                    predicateList.add(criteriaBuilder.equal(root.get("orderNum"), orderNum));
                }
                if (!"0".equals(status)) {
                    predicateList.add(criteriaBuilder.equal(root.get("status"), status));
                }
                if (StringUtils.isNotEmpty(title)) {
                    predicateList.add(criteriaBuilder.like(root.get("title"), "%"+title+"%"));
                }
                if (StringUtils.isNotEmpty(mobile)) {
                    predicateList.add(criteriaBuilder.equal(root.get("mobile"), mobile));
                }
                return criteriaBuilder.and(predicateList.toArray(new Predicate[predicateList.size()]));
            }
        };
        List<SelfOrders> all = jpaRepository.findAll(queryCondition);
        ExcelData data = new ExcelData();
        data.setName("订单列表");
        List<String> titles = new ArrayList();
        titles.add("商品图片");titles.add("商品标题");titles.add("商品规格");titles.add("商品个数");
        titles.add("订单备注");titles.add("订单类型");titles.add("订单号");titles.add("收货人");
        titles.add("手机号");titles.add("详细地址");titles.add("商品价格");titles.add("支付金额");
        titles.add("佣金");titles.add("退款原因");titles.add("驳回原因");titles.add("支付方式");titles.add("创建时间");
        titles.add("付款时间");titles.add("收货时间");titles.add("订单状态");
        data.setTitles(titles);
        List<List<Object>> rows = new ArrayList();
        for(SelfOrders orders:all){
            List<Object> row = new ArrayList();
            row.add(orders.getImg());row.add(orders.getTitle());row.add(StringUtils.isEmpty(orders.getDetailJson())?"无":orders.getDetailJson());row.add(orders.getNumber());
            row.add(StringUtils.isEmpty(orders.getDescrition())?"未填写":orders.getDescrition());
            //1普通订单 2拼团订单 3秒杀订单 4积分订单
            if(orders.getOrderType()==1){
                row.add("普通订单");
            }else if(orders.getOrderType()==2){
                row.add("拼团订单");
            }else if(orders.getOrderType()==3){
                row.add("秒杀订单");
            }else if(orders.getOrderType()==4){
                row.add("积分订单");
            }else{
                row.add("未知");
            }
            row.add(orders.getOrderNum());row.add(StringUtils.isEmpty(orders.getConsignee())?"":orders.getConsignee());
            row.add(StringUtils.isEmpty(orders.getMobile())?"":orders.getMobile());row.add(StringUtils.isEmpty(orders.getDetail())?"":orders.getDetail());row.add(orders.getPrice());row.add(orders.getPayMoney());
            row.add(orders.getCommissionPrice());row.add(StringUtils.isEmpty(orders.getRefund())?"":orders.getRefund());row.add(StringUtils.isEmpty(orders.getRefusedRefund())?"":orders.getRefusedRefund());
            //1app微信 2微信公众号 3微信小程序 4app支付宝 5H5支付宝 6零钱 7积分
            if(orders.getPayWay()==null) {
                row.add("未支付");
            }else if(orders.getPayWay()==1){
                row.add("app微信");
            }else if(orders.getPayWay()==2){
                row.add("微信公众号");
            }else if(orders.getPayWay()==3){
                row.add("微信小程序");
            }else if(orders.getPayWay()==4){
                row.add("app支付宝");
            }else if(orders.getPayWay()==5){
                row.add("H5支付宝");
            }else if(orders.getPayWay()==6){
                row.add("零钱");
            }else if(orders.getPayWay()==7){
                row.add("积分");
            }else{
                row.add("未知");
            }
            row.add(orders.getCreateAt());
            row.add(StringUtils.isEmpty(orders.getPayTime())?"":orders.getPayTime());
            row.add(StringUtils.isEmpty(orders.getFinishTime())?"":orders.getFinishTime());
            //1待付款 2已付款 3已发货 4已收货 5已取消 6退款中 7已退款 8拒绝退款 9拼团中 10已评价
            if(orders.getStatus()==1){
                row.add("待付款");
            }else if(orders.getStatus()==2){
                row.add("已付款");
            }else if(orders.getStatus()==3){
                row.add("已发货");
            }else if(orders.getStatus()==4){
                row.add("已收货");
            }else if(orders.getStatus()==5){
                row.add("已取消");
            }else if(orders.getStatus()==6){
                row.add("退款中");
            }else if(orders.getStatus()==7){
                row.add("已退款");
            }else if(orders.getStatus()==8){
                row.add("拒绝退款");
            }else if(orders.getStatus()==9){
                row.add("拼团中");
            }else if(orders.getStatus()==10){
                row.add("已评价");
            }else{
                row.add("未知");
            }
            rows.add(row);
        }
        data.setRows(rows);
        return data;
    }


    /**
     * 用户端订单列表
     * @param page
     * @param size
     * @param userId
     * @param status
     * @return
     */
    @Override
    public Result findMyList(Integer page, Integer size, String userId, String status) {
        //根据时间排序
        Pageable pageable = PageRequest.of(page, size, Sort.by(new Sort.Order(Sort.Direction.DESC, "createAt")));
        // 构造自定义查询条件
        Specification<SelfOrders> queryCondition = new Specification<SelfOrders>() {
            @Override
            public Predicate toPredicate(Root<SelfOrders> root, CriteriaQuery<?> criteriaQuery, CriteriaBuilder criteriaBuilder) {
                List<Predicate> predicateList = new ArrayList<>();
                if (StringUtils.isNotEmpty(userId)) {
                    predicateList.add(criteriaBuilder.equal(root.get("userId"), userId));
                }
                if (!"0".equals(status)) {
                    predicateList.add(criteriaBuilder.equal(root.get("status"), status));
                }
                return criteriaBuilder.and(predicateList.toArray(new Predicate[predicateList.size()]));
            }
        };
        Page<SelfOrders> all = jpaRepository.findAll(queryCondition, pageable);
        //处理订单分销
        List<SelfOrderRelation> all1 = ordersRelationJpaRepository.findAll();
        List<GoodsType> allType = goodsJpaTypeRepository.findAll();
        for (SelfOrders o : all.getContent()) {
            List<SelfOrderRelation> relationList = new ArrayList<>();
            for (SelfOrderRelation r : all1) {
                if (o.getId().toString().equals(r.getOrderId().toString())){
                    relationList.add(r);
                }
            }
            for (GoodsType goodsType : allType) {
                Long typeId = o.getType();
                if (typeId!=null && typeId.equals(goodsType.getId())){
                    o.setGoodsType(goodsType);
                }
            }
            o.setRelationList(relationList);
        }
        return ResultUtil.success(all);
    }

    /**
     * 生成订单编号
     * @return
     */
    private String getGeneralOrder() {
        Date date=new Date();
        String newString = String.format("%0"+4+"d", (int)((Math.random()*9+1)*1000));
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
        String format = sdf.format(date);
        return format+newString;
    }

    /**
     * 保存订单
     * @param entity
     * @return
     */
    @Override
    public Result saveBody(SelfOrders entity) {
        /*
        前端传入：用户id、收货人、手机号、详细地址、商品类型、商品标题、商品图片、商品描述、商品价格、商品个数、支付金额、
        后台生成：创建时间、订单号、订单状态
         */
        entity.setCreateAt(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date())); //创建时间
        entity.setOrderNum(this.getGeneralOrder()); //订单号
        entity.setStatus(1); //订单状态待支付

        UserEntity userById = userService.getById(entity.getUserId());
        Long goodsId = entity.getGoodsId();
        SelfGoods byId = goodsService.findById(goodsId);
        if(byId.getStatus().equals(2)){
            return ResultUtil.error(-200,"商品已经下架了！");
        }

        if (!skuService.checkStock(entity.getSkuId(), entity.getNumber())){
            return ResultUtil.error(-1,entity.getTitle()+"库存不足");
        }
        skuService.lessStock(entity.getSkuId(), entity.getNumber()); //sku库存减少对应数量

        entity.setMemberPrice(byId.getMemberPrice());
        Double aDouble = AmountCalUtils.mul(entity.getPrice(), entity.getNumber());
        entity.setPayMoney(aDouble);
        if(byId.getPostagePrice()!=null){
            entity.setPayMoney(AmountCalUtils.add(BigDecimal.valueOf(entity.getPayMoney()),BigDecimal.valueOf(byId.getPostagePrice())).doubleValue());
        }
        return ResultUtil.success(jpaRepository.save(entity));
    }


    /**
     * 购物车下单
     * @param list
     * @return
     */
    @Override
    public Result saveAll(List<SelfOrders> list) {
        //多订单时支付单号一致
        String payNum = this.getGeneralOrder();
        for (int i = 0; i < list.size(); i++) {
            SelfOrders entity = list.get(i);

            SelfGoods byId = goodsService.findById(entity.getGoodsId());
            if(byId.getStatus().equals(2)){
                return ResultUtil.error(-200,"商品已经下架了！");
            }
            if (!skuService.checkStock(entity.getSkuId(), entity.getNumber())){
                return ResultUtil.error(-1,entity.getTitle()+"库存不足");
            }

            entity.setTitle(byId.getTitle());
            entity.setType(Long.valueOf(byId.getTypeId()));
            entity.setUserId(entity.getUserId());
            entity.setCreateAt(DateUtil.createTime()); //创建时间
            entity.setOrderNum(this.getGeneralOrder()); //订单号
            entity.setPayNum(payNum);
            entity.setStatus(1); //订单状态（1待付款 2已付款 3已发货 4已收货 5已取消 6退款中 7已退款 8拒绝退款 9拼团中）
            entity.setIsCart(1); //购物车订单标志

            entity.setMemberPrice(byId.getMemberPrice());
            Double aDouble = AmountCalUtils.mul(entity.getPrice(), entity.getNumber());
            entity.setPayMoney(aDouble);
            if(byId.getPostagePrice()!=null){
                entity.setPayMoney(AmountCalUtils.add(BigDecimal.valueOf(entity.getPayMoney()),BigDecimal.valueOf(byId.getPostagePrice())).doubleValue());
            }

            SelfOrders save = jpaRepository.saveAndFlush(entity);
            list.set(i, save);
            //sku库存减少对应数量
            skuService.lessStock(entity.getSkuId(), entity.getNumber());

        }
        return ResultUtil.success(list);
    }

    @Override
    public Result updateBody(SelfOrders entity) {
        Long goodsId = entity.getGoodsId();
        SelfGoods byId = goodsService.findById(goodsId);
        UserEntity userById = userService.getById(entity.getUserId());
        Double aDouble = AmountCalUtils.mul(byId.getPrice(), entity.getNumber());
        entity.setPayMoney(aDouble);
        entity.setPayMoney(AmountCalUtils.add(BigDecimal.valueOf(entity.getPayMoney()),BigDecimal.valueOf(byId.getPostagePrice())).doubleValue());
        userMoneyService.rateParentUserMoney(BigDecimal.valueOf(aDouble),entity.getUserId(),entity.getOrderNum());
        return ResultUtil.success(jpaRepository.save(entity));
    }

    @Override
    public Result findOne(Long id) {
        return ResultUtil.success(jpaRepository.findById(id).orElse(null));
    }

    @Override
    public Result delete(Long id) {
        jpaRepository.deleteById(id);
        return ResultUtil.success();
    }

    /**
     * 收入统计
     * @param data
     * @param way
     * @return
     */
    @Override
    public Result income(String data, int way) {
        switch (way){
            case 1: data = data.substring(0,4); break; //年，截取前四个
            case 2: data = data.substring(0,7); break; //月，前6
            default: break; //日，或者其他不做处理
        }
        // 构造自定义查询条件
        Specification<SelfOrders> queryCondition = new Specification<SelfOrders>() {
            @Override
            public Predicate toPredicate(Root<SelfOrders> root, CriteriaQuery<?> criteriaQuery, CriteriaBuilder criteriaBuilder) {
                List<Predicate> predicateList = new ArrayList<>();
                Path<Object> path = root.get("status");
                CriteriaBuilder.In<Object> in = criteriaBuilder.in(path);
                in.value(4);
                in.value(10);
                predicateList.add(criteriaBuilder.and(in)); //统计已收货
                return criteriaBuilder.and(predicateList.toArray(new Predicate[predicateList.size()]));
            }
        };
        List<SelfOrders> list = jpaRepository.findAll(queryCondition);
        float sum0 = 0; //总收入
        float sum1 = 0; //收入
        float pay1 = 0; //微信
        float pay2 = 0; //支付宝
        float pay3 = 0; //余额
        for (SelfOrders o : list) {
            float money = Float.parseFloat(o.getPayMoney().toString()); //付款金额
            if (StringUtils.isEmpty(o.getFinishTime())){
                continue;
            }
            sum0 += money;
            if (o.getFinishTime().contains(data)){
                sum1 += money;
                //1app微信 2微信公众号 3微信小程序 4app支付宝 5H5支付宝 6零钱
                switch (o.getPayWay()){ //根据支付方式细分
                    case 1 : pay1 += money; break;
                    case 2 : pay1 += money; break;
                    case 3 : pay1 += money; break;
                    case 4 : pay2 += money; break;
                    case 5 : pay2 += money; break;
                    case 6 : pay3 += money; break;
                    default: break;
                }
            }
        }
        Map<String, Object> map = new HashMap<>();
        map.put("sum0", sum0);
        map.put("sum1", sum1);
        map.put("pay1", pay1);
        map.put("pay2", pay2);
        map.put("pay3", pay3);
        return ResultUtil.success(map);
    }

    /**
     * 订单成交量统计
     * @param data
     * @return
     */
    @Override
    public Result statistical(String data) {
        // 构造自定义查询条件
        Specification<SelfOrders> queryCondition = new Specification<SelfOrders>() {
            @Override
            public Predicate toPredicate(Root<SelfOrders> root, CriteriaQuery<?> criteriaQuery, CriteriaBuilder criteriaBuilder) {
                List<Predicate> predicateList = new ArrayList<>();
                Path<Object> path = root.get("status");
                CriteriaBuilder.In<Object> in = criteriaBuilder.in(path);
                in.value(4);
                in.value(10);
                predicateList.add(criteriaBuilder.and(in)); //统计已收货
                return criteriaBuilder.and(predicateList.toArray(new Predicate[predicateList.size()]));
            }
        };
        List<SelfOrders> list = jpaRepository.findAll(queryCondition);
        int sum0 = 0; //年
        int sum1 = 0; //月
        int sum2 = 0; //日
        for (SelfOrders o : list) {
            if (StringUtils.isEmpty(o.getFinishTime())){
                continue;
            }
            if (o.getFinishTime().contains(data.substring(0, 4))){
                String orderTime = o.getFinishTime();
                if (orderTime.contains(data.substring(0, 4))){
                    sum0 ++;
                }
                if (orderTime.contains(data.substring(0, 7))){
                    sum1 ++;
                }
                if (orderTime.contains(data)){
                    sum2 ++;
                }
            }
        }
        Map<String, Object> map = new HashMap<>();
        map.put("sum0", sum0);
        map.put("sum1", sum1);
        map.put("sum2", sum2);
        return ResultUtil.success(map);
    }

    /**
     * 取消订单
     * @param id
     * @return
     */
    @Override
    public Result orderCancel(Long id) {
        SelfOrders orders = jpaRepository.findById(id).orElse(null);
        if (orders.getStatus() == 1){
            skuService.addStock(orders.getSkuId(), orders.getNumber());
            orders.setStatus(5); //设置为已取消
            orders = jpaRepository.save(orders);
            return ResultUtil.success(orders);
        }else {
            return ResultUtil.error(-1, "当前订单不可取消");
        }
    }

    /**
     * 发货
     * @param id
     * @param expressName
     * @param expressNumber
     * @return
     */
    @Override
    public Result express(Long id, String expressName, String expressNumber) {
        SelfOrders orders = jpaRepository.findById(id).orElse(null);
        orders.setExpressName(expressName);
        orders.setExpressNumber(expressNumber);
        orders.setStatus(3); //设置为已发货
        orders.setExpressTime(DateUtil.createTime());
        return ResultUtil.success(jpaRepository.save(orders));
    }
    /**
     * 虚拟商品发货
     * @param id
     * @return
     */
    @Override
    public Result expressVirtual(Long id) {
        SelfOrders orders = jpaRepository.findById(id).orElse(null);
        if (orders.getIsExpress() != 2){ //是否需要发货(1需要发货 2无需发货)
            return ResultUtil.error(-1, "非虚拟商品,发货失败");
        }
        //虚拟商品发货，发货成功为确认收货，否则不做变化
        SelfGoodsVirtual v = this.sendExpress(orders);
        if (v != null){
            orders.setVirtualId(v.getId()); //虚拟商品id
            orders.setExpressTime(DateUtil.createTime()); //发货时间
            orders.setStatus(4); //确认收货
            SelfOrders save = jpaRepository.save(orders);
            return ResultUtil.success(save);
        }else {
            return ResultUtil.error(-1, "虚拟商品库存不足："+orders.getTitle());
        }
    }

    /**
     * 确认收货
     * @param id
     * @return
     */
    @Override
    public Result orderConfirm(Long id) {
        //1.订单设置已收货
        SelfOrders orders = jpaRepository.findById(id).orElse(null);
        orders.setStatus(4); //4已收货
        orders.setFinishTime(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date())); //设置完成时间
        //2.订单分销
        /*List<SelfOrderRelation> list = ordersRelationService.findByOrdersId(id); //订单关联的分销列表
        for (SelfOrderRelation s : list) {
            //设置收货时间、收货七天后存入用户零钱
            s.setFinishTime(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
            ordersRelationService.updateBody(s);
        }*/
        Long userId = orders.getUserId();
        //8.商品销量+1
        goodsService.salesAddOne(orders.getGoodsId());

        userMoneyService.rateParentUserMoney(orders.getCommissionPrice(),orders.getUserId(),orders.getOrderNum());
        return ResultUtil.success(jpaRepository.save(orders));
    }


    /**
     * 零钱支付
     * @param id 订单id
     * @return
     */
    @Override
    public Result changePay(String id) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String date=sdf.format(new Date());
        String[] ids = id.split(",");
        for (String s : ids) {
            //1.获取订单、用户信息
            SelfOrders orders = jpaRepository.findById(Long.valueOf(s)).orElse(null);
            if(orders==null || orders.getStatus()!=1){
                continue;
            }
            double payMoney = orders.getPayMoney();
            UserMoney userMoney = userMoneyService.getOne(new QueryWrapper<UserMoney>().eq("user_id", orders.getUserId()));
            double money = userMoney.getMoney().doubleValue();
            if(payMoney > money){
                return ResultUtil.error(-1, "零钱余额不足");
            }else{
                UserMoneyDetails userMoneyDetails=new UserMoneyDetails();
                userMoneyDetails.setUserId(orders.getUserId());
                userMoneyDetails.setTitle("[购买商品]标题："+orders.getTitle());
                userMoneyDetails.setContent("金额支付："+payMoney);
                userMoneyDetails.setType(2);
                userMoneyDetails.setState(2);
                userMoneyDetails.setMoney(BigDecimal.valueOf(payMoney));
                userMoneyDetails.setCreateTime(DateUtils.format(new Date()));
                userMoneyDetailsService.save(userMoneyDetails);
                userMoneyService.updateMoney(2,orders.getUserId(),BigDecimal.valueOf(payMoney));
            }
            //订单分销
            this.fenXiao(orders);
            //4.支付成功处理订单
            orders.setPayWay(6); //支付方式（1app微信 2微信公众号 3微信小程序 4app支付宝 5H5支付宝 6零钱）
            orders.setPayTime(DateUtil.createTime()); //设置支付时间
            orders.setStatus(2); //订单状态（1待付款 2已付款 3已发货 4已收货 5已取消 6退款中 7已退款 8拒绝退款 9拼团中）
            //虚拟商品处理
            /*if (orders.getOrderType() == 1) { //普通订单
                if (orders.getIsExpress() == 2){ //是否需要发货(1需要发货 2无需发货)
                    //虚拟商品发货，发货成功为确认收货，否则不做变化
                    SelfGoodsVirtual v = this.sendExpress(orders);
                    if (v != null){
                        orders.setVirtualId(v.getId()); //虚拟商品id
                        orders.setExpressTime(DateUtil.createTime()); //发货时间
                        orders.setStatus(4); //确认收货
                    }
                }else if (orders.getIsExpress() == 3){ //核销订单
                    orders.setStatus(3); //待收货、待使用
                }
            }*/
            jpaRepository.save(orders);

            //公众号消息通知
            //userService.orderPay(orders.getUserId(), orders.getOrderNum(),orders.getPayMoney().toString(),orders.getCreateAt());
        }
        return ResultUtil.success();
    }


    /**
     * 订单分销处理
     */
    @Override
    public void fenXiao(SelfOrders o) {
//        //订单用户id
//        Long userId = o.getUserId();
//        //支付的金额
//        Double payMoney = o.getPayMoney();
//        userMoneyService.divideMoneyByRate(BigDecimal.valueOf(payMoney),userId,14);
    }


    /**
     * 检测支付
     * @param id
     * @return
     */
    @Override
    public Result checkPay(Long id) {
        SelfOrders one = jpaRepository.getOne(id);
        if (one.getStatus() == 2){
            return ResultUtil.success(one);
        }
        return ResultUtil.error(-1, "未支付");
    }

    @Override
    public SelfOrders findByOrderNum(String orderNum) {
        return jpaRepository.findByOrderNum(orderNum);
    }


    //处理虚拟商品
    @Override
    public SelfGoodsVirtual sendExpress(SelfOrders orders){
        //发送虚拟商品
        SelfGoodsVirtual v = selfGoodsVirtualService.sendGoods(orders.getGoodsId());
        if (v != null) { //有商品
            return v;
        }else { //无商品时,后台管理发送发货提醒
            SelfOrderRemind r = new SelfOrderRemind();
            r.setOrdersId(orders.getId());
            r.setCreateTime(DateUtil.createTime());
            r.setStatus(1);
            selfOrdersRemindJpaRepository.save(r);
            return null;
        }
    }

    /**
     * 发起退款
     * @param id
     * @param refund
     * @return
     */
    @Override
    public Result refund(Long id, String refund) {
        SelfOrders orders = jpaRepository.findById(id).orElse(null);
        if (orders.getIsExpress() == 2){
            return ResultUtil.error(-1, "虚拟商品不支持退款");
        }
        orders.setRefund(refund);
        orders.setOldStatus(orders.getStatus());
        orders.setStatus(6); //6退款中
        return ResultUtil.success(jpaRepository.save(orders));
    }

    /**
     * 确认退款
     * @param id
     * @return
     */
    @Override
    public Result refundMoney(Long id) {
        boolean refund = true;
        //1.获取订单
        SelfOrders orders = jpaRepository.findById(id).orElse(null);
        Integer payWay = orders.getPayWay();
        //2.零钱支付退款
        /*if (payWay == 2){
            //3.支付宝退款
            refund = selfAliPayService.refund(id);
        }else if (payWay == 1){
            //4.微信退款
            refund = selfWXService.refund(id);
        }*/

        if (payWay == 6){ //支付方式（1app微信 2微信公众号 3微信小程序 4app支付宝 5H5支付宝 6零钱）
            userMoneyService.updateMoney(1,orders.getUserId(),BigDecimal.valueOf(orders.getPayMoney()));
            UserMoneyDetails userMoneyDetails=new UserMoneyDetails();
            userMoneyDetails.setUserId(orders.getUserId());
            userMoneyDetails.setTitle("[商品退款]标题："+orders.getTitle());
            userMoneyDetails.setContent("自营商城退款，金额："+orders.getPayMoney());
            userMoneyDetails.setType(1);
            userMoneyDetails.setState(2);
            userMoneyDetails.setMoney(BigDecimal.valueOf(orders.getPayMoney()));
            userMoneyDetails.setCreateTime(DateUtils.format(new Date()));
            userMoneyDetailsService.save(userMoneyDetails);
        }else if (payWay == 4 || payWay == 5 || payWay == 8){ //支付方式（1app微信 2微信公众号 3微信小程序 4app支付宝 5H5支付宝 6零钱 7积分 8支付宝网站）
            //3.支付宝退款
            refund = selfAliPayService.refund(id);
        }else if (payWay == 1 || payWay == 2 || payWay == 3){
            //4.微信退款
            refund = selfWXService.refund(id);
        }else {
            return ResultUtil.error(-1,"支付方式有误");
        }
        skuService.addStock(orders.getSkuId(), orders.getNumber());

        //6.处理订单已退款
        if (refund){
            orders.setStatus(7); //已退款
            jpaRepository.save(orders);
            return ResultUtil.success();
        }else {
            return ResultUtil.error(-1,"退款失败");
        }
    }

    /**
     * 拒绝退款
     * @param ordersId
     * @param refusedRefund
     * @return
     */
    @Override
    public Result refusedRefund(Long ordersId, String refusedRefund) {
        SelfOrders order = jpaRepository.getOne(ordersId);
        if(order.getOldStatus()!=null){
            order.setStatus(order.getOldStatus());
        }else{
            order.setStatus(3);
        }
        order.setRefusedRefund(refusedRefund);
        order = jpaRepository.save(order);
        return ResultUtil.success(order);
    }

    @Override
    public Result pendingOrder() {
        return ResultUtil.success(ordersRepository.pendingOrder());
    }

    @Override
    public Result remind(Long ordersId) {
        SelfOrderRemind remind = selfOrdersRemindJpaRepository.findByOrdersId(ordersId);
        if (remind != null){
            if (remind.getStatus() == 1){
                return ResultUtil.error(0, "已经提醒发货");
            }else {
                remind.setStatus(1);
                selfOrdersRemindJpaRepository.save(remind);
            }
        }else{
            SelfOrderRemind r = new SelfOrderRemind();
            r.setOrdersId(ordersId);
            r.setCreateTime(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
            r.setStatus(1);
            selfOrdersRemindJpaRepository.save(r);
        }
        return ResultUtil.success();
    }

    @Override
    public Result remindOrder() {
        // 构造自定义查询条件
        Specification<SelfOrderRemind> queryCondition = new Specification<SelfOrderRemind>() {
            @Override
            public Predicate toPredicate(Root<SelfOrderRemind> root, CriteriaQuery<?> criteriaQuery, CriteriaBuilder criteriaBuilder) {
                List<Predicate> predicateList = new ArrayList<>();
                predicateList.add(criteriaBuilder.equal(root.get("status"), 1));
                return criteriaBuilder.and(predicateList.toArray(new Predicate[predicateList.size()]));
            }
        };
        List<SelfOrderRemind> all = selfOrdersRemindJpaRepository.findAll(queryCondition);
        for (SelfOrderRemind r : all) {
            r.setStatus(2);
            selfOrdersRemindJpaRepository.save(r);
        }
        return ResultUtil.success(all.size());
    }

    @Override
    public List<SelfOrders> findByPayNum(String payNum) {
        return jpaRepository.findByPayNum(payNum);
    }

    /**
     * 订单数量统计
     * @param userId
     * @return
     */
    @Override
    public Result count(Long userId) {
        Map<String, Object> map = new HashMap<>();
        int count1 = 0;
        int count2 = 0;
        int count3 = 0;
        int count4 = 0;
        int count5 = 0;
        int count6 = 0;
        int count7 = 0;
        int count8 = 0;
        //订单状态（1待付款 2已付款 3已发货 4已收货 5已取消 6退款中 7已退款 8拒绝退款 9拼团中 10已评价）
        List<SelfOrders> list = ordersRepository.findByUserId(userId);
        for (SelfOrders o : list) {
            switch (o.getStatus()){
                case 1: count1++; break;
                case 2: count2++; break;
                case 3: count3++; break;
                case 4: count4++; break;
                case 5: count5++; break;
                case 6: count6++; break;
                case 7: count7++; break;
                case 8: count8++; break;
            }
        }
        map.put("count1", count1); //待付款
        map.put("count2", count2); //代发货
        map.put("count3", count3); //待收货
        map.put("count4", count4); //待评价
        map.put("count5", count5); //已取消
        map.put("count6", count6); //6退款中
        map.put("count7", count7); //7已退款
        map.put("count8", count8); //8拒绝退款
        return ResultUtil.success(map);
    }

    @Override
    public Result findExpress(String expressNumber) {
        String appCode = commonRepository.findOne(94).getValue();
        String host = "https://wuliu.market.alicloudapi.com";// 【1】请求地址 支持http 和 https 及 WEBSOCKET
        String path = "/kdi";  // 【2】后缀
        String appcode = appCode; // 【3】开通服务后 买家中心-查看AppCode
        String no = expressNumber;// 【4】请求参数，详见文档描述
        String type = ""; //  【4】请求参数，不知道可不填 95%能自动识别
        String urlSend = host + path + "?no=" + no +"&type="+type;  // 【5】拼接请求链接
        try {
            URL url = new URL(urlSend);
            HttpURLConnection httpURLCon = (HttpURLConnection) url.openConnection();
            httpURLCon .setRequestProperty("Authorization", "APPCODE " + appcode);// 格式Authorization:APPCODE (中间是英文空格)
            int httpCode = httpURLCon.getResponseCode();
            if (httpCode == 200) {
                String json = read(httpURLCon.getInputStream());
                return ResultUtil.success(JSON.parseObject(json));
            } else {
                Map<String, List<String>> map = httpURLCon.getHeaderFields();
                String error = map.get("X-Ca-Error-Message").get(0);
                if (httpCode == 400 && error.equals("Invalid AppCode `not exists`")) {
                    System.out.println("AppCode错误 ");
                } else if (httpCode == 400 && error.equals("Invalid Url")) {
                    System.out.println("请求的 Method、Path 或者环境错误");
                } else if (httpCode == 400 && error.equals("Invalid Param Location")) {
                    System.out.println("参数错误");
                } else if (httpCode == 403 && error.equals("Unauthorized")) {
                    System.out.println("服务未被授权（或URL和Path不正确）");
                } else if (httpCode == 403 && error.equals("Quota Exhausted")) {
                    System.out.println("套餐包次数用完 ");
                } else {
                    System.out.println("参数名错误 或 其他错误");
                    System.out.println(error);
                }
            }
        } catch (MalformedURLException e) {
            System.out.println("URL格式错误");
        } catch (UnknownHostException e) {
            System.out.println("URL地址错误");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return ResultUtil.error(-1, "查询失败");
    }

    /*
     * 读取返回结果
     */
    private static String read(InputStream is) throws IOException {
        StringBuffer sb = new StringBuffer();
        BufferedReader br = new BufferedReader(new InputStreamReader(is));
        String line = null;
        while ((line = br.readLine()) != null) {
            line = new String(line.getBytes(), "utf-8");
            sb.append(line);
        }
        br.close();
        return sb.toString();
    }
}
