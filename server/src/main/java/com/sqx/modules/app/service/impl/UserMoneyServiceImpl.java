package com.sqx.modules.app.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.common.utils.DateUtils;
import com.sqx.common.utils.PageUtils;
import com.sqx.common.utils.Result;
import com.sqx.modules.app.dao.*;
import com.sqx.modules.app.entity.*;
import com.sqx.modules.app.service.*;
import com.sqx.modules.common.service.CommonInfoService;
import com.sqx.modules.indent.entity.Indent;
import com.sqx.modules.indent.service.IIndentService;
import com.sqx.modules.message.entity.MessageInfo;
import com.sqx.modules.message.service.MessageService;

import com.sqx.modules.pay.entity.PayClassify;
import com.sqx.modules.pay.service.PayClassifyService;
import com.sqx.modules.tbCoupon.entity.TbCoupon;
import com.sqx.modules.tbCoupon.service.TbCouponService;
import com.sqx.modules.tbCoupon.service.TbCouponUserService;
import jodd.util.StringUtil;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.catalina.User;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.concurrent.locks.ReentrantReadWriteLock;

@Service
@Slf4j
public class UserMoneyServiceImpl extends ServiceImpl<UserMoneyDao, UserMoney> implements UserMoneyService {
    @Autowired
    private UserMoneyDetailsDao userMoneyDetailsDao;

    @Autowired
    private TbCouponUserService couponUserService;
    @Autowired
    private TbCouponService tbCouponService;
    @Autowired
    private UserMoneyDetailsService userMoneyDetailsService;
    @Autowired
    private PayClassifyService payClassifyService;
    @Autowired
    private UserService userService;
    @Autowired
    private UserMoneyService userMoneyService;
    @Autowired
    private CommonInfoService commonInfoService;
    @Autowired
    private IIndentService indentService;
    @Autowired
    private MessageService messageService;
    private ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock(true);


    @Override
    public void updateMoney(int i, Long userId, BigDecimal money) {
        baseMapper.updateMayMoney(i, userId, money);
    }

    @Override
    public void updateSafetyMoney(int i, Long userId, BigDecimal money) {
        baseMapper.updateSafetyMoney(i, userId, money);
    }

    @Override
    public UserMoney selectUserMoneyByUserId(Long userId) {
        UserMoney userMoney = baseMapper.selectOne(new QueryWrapper<UserMoney>().eq("user_id", userId));
        if (userMoney == null) {
            userMoney = new UserMoney();
            userMoney.setMoney(BigDecimal.ZERO);
            userMoney.setUserId(userId);
            userMoney.setSafetyMoney(BigDecimal.ZERO);
            baseMapper.insert(userMoney);
        }
        return baseMapper.selectOne(new QueryWrapper<UserMoney>().eq("user_id", userId));
    }

    @Override
    public void updateSafetyMoneyWay(Long id, Integer safetyMoneyWay, String orderNo) {
        UserMoney userMoney = new UserMoney();
        userMoney.setId(id);
        userMoney.setSafetyMoneyWay(safetyMoneyWay);
        userMoney.setOrderNo(orderNo);
        baseMapper.updateById(userMoney);
    }



    @Override
    public PageUtils balanceDetailed(Long userId, Page<UserMoneyDetails> pages) {
        return new PageUtils(userMoneyDetailsDao.selectPage(pages, new QueryWrapper<UserMoneyDetails>().eq("user_id", userId).orderByDesc("create_time ")));
    }

    @Override
    public Result profitDetailed(Long userId, IPage ipage) {
        //收益明细
        return null;
    }


    @Override
    public Result paySafetyMoney(Long userId) {
        reentrantReadWriteLock.writeLock().lock();
        try {
            UserEntity userEntity = userService.selectUserById(userId);
            if (userEntity.getIsSafetyMoney() != null && userEntity.getIsSafetyMoney() == 1) {
                return Result.error("当前账号已经缴纳过保证金了！");
            }
            UserMoney userMoney = userMoneyService.selectUserMoneyByUserId(userId);
            String value = commonInfoService.findOne(271).getValue();
            BigDecimal money = new BigDecimal(value);
            if (userMoney.getMoney().doubleValue() < money.doubleValue()) {
                return Result.error("当前账号金额不足！");
            }
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            String time = sdf.format(new Date());
            userMoneyService.updateMoney(2, userId, money);
            UserMoneyDetails userMoneyDetails = new UserMoneyDetails();
            userMoneyDetails.setUserId(userId);
            userMoneyDetails.setUserType(1);
            userMoneyDetails.setTitle("[保证金]缴纳保证金");
            userMoneyDetails.setContent("缴纳保证金，扣除：" + money);
            userMoneyDetails.setType(2);
            userMoneyDetails.setMoney(money);
            userMoneyDetails.setCreateTime(time);
            userMoneyDetailsService.save(userMoneyDetails);

            userMoneyService.updateSafetyMoney(1, userId, money);
            userMoneyDetails = new UserMoneyDetails();
            userMoneyDetails.setClassify(4);
            userMoneyDetails.setUserId(userId);
            userMoneyDetails.setUserType(2);
            userMoneyDetails.setTitle("[保证金]缴纳保证金");
            userMoneyDetails.setContent("缴纳保证金，保证金增加：" + money);
            userMoneyDetails.setType(1);
            userMoneyDetails.setMoney(money);
            userMoneyDetails.setCreateTime(time);
            userMoneyDetailsService.save(userMoneyDetails);
            userEntity.setIsSafetyMoney(1);
            userService.updateById(userEntity);
            return Result.success();
        } catch (Exception e) {
            e.printStackTrace();
            log.error("缴纳保证金异常：" + e.getMessage(), e);
        } finally {
            reentrantReadWriteLock.writeLock().unlock();
        }
        return Result.error("系统繁忙，请稍后再试！");
    }

    @Override
    public Result payOrder(Long userId, Long indentId) {
        reentrantReadWriteLock.writeLock().lock();
        try {
            return payOrders(userId, indentId);
        } catch (Exception e) {
            e.printStackTrace();
            log.error("支付订单异常：" + e.getMessage(), e);
        } finally {
            reentrantReadWriteLock.writeLock().unlock();
        }
        return Result.error("系统繁忙，请稍后再试！");


    }

    @Override
    public void payMoneyCallBack(Long userId, Long helpClassifyId, Integer classify) {
        PayClassify payClassify = payClassifyService.getById(helpClassifyId);
        //调用处理接口
        baseMapper.updateMayMoney(1, userId, payClassify.getPrice());
        //赠送优惠券
        if (payClassify.getCouponId() != null) {
            TbCoupon tbCoupon = tbCouponService.getById(payClassify.getCouponId());
            if (tbCoupon != null) {
                for (int i = 0; i < payClassify.getGiveNum(); i++) {
                    couponUserService.giveCoupon(tbCoupon, userId);
                }
                UserMoneyDetails userMoneyDetails = new UserMoneyDetails();
                userMoneyDetails.setUserId(userId);
                String title = "";
                if (classify == 1 || classify == 2 || classify == 3) {
                    //微信
                    title = "微信";
                } else {
                    //支付宝
                    title = "支付宝";
                }
                userMoneyDetails.setTitle(title + "充值成功");
                userMoneyDetails.setContent(title + "充值成功:" + payClassify.getPrice() + "赠送优惠券【" + tbCoupon.getCouponName() + "】共" + payClassify.getGiveNum() + "张");
                userMoneyDetails.setType(1);
                userMoneyDetails.setClassify(1);
                userMoneyDetails.setUserType(1);
                userMoneyDetails.setMoney(payClassify.getPrice());
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                userMoneyDetails.setCreateTime(sdf.format(new Date()));
                userMoneyDetailsService.save(userMoneyDetails);
            }
        }
    }


    /**
     * 给用户上级分成
     *
     * @param money
     * @param userId 用户id
     * @param type   1用户购买会员 2用户发布次数 3缴纳店铺入驻费 4报名费
     */
    @Override
    public void rateParentUserMoney(BigDecimal money, Long userId,String ordersNo) {
        UserEntity userEntity = userService.getById(userId);
        BigDecimal oneRate = BigDecimal.ZERO;
        BigDecimal twoRate = BigDecimal.ZERO;
        UserEntity zhiUser = userService.queryByInvitationCode(userEntity.getInviterCode());
        if (zhiUser != null) {
            if (zhiUser.getZhiRate().doubleValue() != 0 && zhiUser.getZhiRate().doubleValue() > 0) {
                BigDecimal peiMoney = money.multiply(zhiUser.getZhiRate()).setScale(2,BigDecimal.ROUND_DOWN);
                userMoneyService.updateMoney(1, zhiUser.getUserId(), peiMoney);
                UserMoneyDetails userMoneyDetails = new UserMoneyDetails();
                userMoneyDetails.setUserId(zhiUser.getUserId());
                userMoneyDetails.setByUserId(userId);
                userMoneyDetails.setTitle("一级佣金，自营订单完成：" + ordersNo);
                userMoneyDetails.setContent("一级佣金订单完成，到账金额：" + peiMoney);
                userMoneyDetails.setType(1);
                userMoneyDetails.setClassify(1);
                userMoneyDetails.setMoney(peiMoney);
                userMoneyDetails.setCreateTime(DateUtils.format(new Date()));
                userMoneyDetailsService.save(userMoneyDetails);

                //非直属
                UserEntity feiUser = userService.queryByInvitationCode(zhiUser.getInviterCode());
                if (feiUser != null) {
                    if (feiUser.getFeiRate().doubleValue() != 0 && feiUser.getFeiRate().doubleValue() > 0) {
                        peiMoney = money.multiply(feiUser.getFeiRate()).setScale(2,BigDecimal.ROUND_DOWN);
                        userMoneyService.updateMoney(1, feiUser.getUserId(), peiMoney);
                        userMoneyDetails = new UserMoneyDetails();
                        userMoneyDetails.setUserId(feiUser.getUserId());
                        userMoneyDetails.setByUserId(userId);
                        userMoneyDetails.setTitle("二级佣金,自营订单完成：" + ordersNo);
                        userMoneyDetails.setContent("二级佣金订单完成，到账金额：" + peiMoney);
                        userMoneyDetails.setType(1);
                        userMoneyDetails.setClassify(2);
                        userMoneyDetails.setMoney(peiMoney);
                        userMoneyDetails.setCreateTime(DateUtils.format(new Date()));
                        userMoneyDetailsService.save(userMoneyDetails);
                    }
                }
            }
        }

    }

    @Transactional
    public Result payOrders(Long userId, Long indentId) {
        Indent indent = indentService.getById(indentId);
        if (indent.getIndentStatus() != 0) {
            return Result.error("订单状态已变更,请刷新后重试");
        }
        //检测是否能支付
        Result result = indentService.checkDoctor(indent);
        if (!result.get("code").equals(0)) {
            return Result.error(result.get("msg").toString());
        }
        UserMoney userMoney = baseMapper.selectOne(new QueryWrapper<UserMoney>().eq("user_id", userId));
        if (userMoney.getMoney().compareTo(indent.getIndentMoney()) >= 0) {
            userMoney.setMoney(userMoney.getMoney().subtract(indent.getIndentMoney()));
            baseMapper.updateById(userMoney);
            return indentService.indentCallback(indentId, indent.getIndentMoney(), 0);

        } else {
            return Result.error("余额不足");
        }
    }

    @Override
    public Result refundSafetMoney(Long userId) {
        reentrantReadWriteLock.writeLock().lock();
        try {
            UserEntity userEntity = userService.selectUserById(userId);
            if (userEntity.getIsSafetyMoney() == null || userEntity.getIsSafetyMoney() != 1) {
                return Result.error("当前账号未缴纳保证金！");
            }
            int count = indentService.count(new QueryWrapper<Indent>().eq("rider_user_id", userId).in("indent_status", 1, 2, 3));
            if (count > 0) {
                return Result.error("当前账户有未完成的订单，请完成后再进行退款！");
            }

            UserMoney userMoney = userMoneyService.selectUserMoneyByUserId(userId);
            BigDecimal money = userMoney.getSafetyMoney();
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            String time = sdf.format(new Date());
            userMoneyService.updateMoney(1, userId, money);
            UserMoneyDetails userMoneyDetails = new UserMoneyDetails();
            userMoneyDetails.setUserId(userId);
            userMoneyDetails.setUserType(2);
            userMoneyDetails.setTitle("[保证金]退款保证金");
            userMoneyDetails.setContent("退款保证金，增加：" + money);
            userMoneyDetails.setType(1);
            userMoneyDetails.setMoney(money);
            userMoneyDetails.setCreateTime(time);
            userMoneyDetailsService.save(userMoneyDetails);

            userMoneyService.updateSafetyMoney(2, userId, money);
            userMoneyDetails = new UserMoneyDetails();
            userMoneyDetails.setClassify(4);
            userMoneyDetails.setUserType(2);
            userMoneyDetails.setUserId(userId);
            userMoneyDetails.setTitle("[保证金]退款保证金");
            userMoneyDetails.setContent("退款保证金，保证金减少：" + money);
            userMoneyDetails.setType(2);
            userMoneyDetails.setMoney(money);
            userMoneyDetails.setCreateTime(time);
            userMoneyDetailsService.save(userMoneyDetails);

            userEntity.setIsSafetyMoney(2);
            userService.updateById(userEntity);

            return Result.success();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            reentrantReadWriteLock.writeLock().unlock();
        }
        return Result.error("系统繁忙，请稍后再试！");
    }


}
