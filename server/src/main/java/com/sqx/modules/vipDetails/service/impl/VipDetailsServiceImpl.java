package com.sqx.modules.vipDetails.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.common.utils.DateUtils;
import com.sqx.common.utils.Result;
import com.sqx.modules.app.entity.UserEntity;
import com.sqx.modules.app.entity.UserMoney;
import com.sqx.modules.app.entity.UserMoneyDetails;
import com.sqx.modules.app.service.UserMoneyDetailsService;
import com.sqx.modules.app.service.UserMoneyService;
import com.sqx.modules.app.service.UserService;
import com.sqx.modules.message.entity.MessageInfo;
import com.sqx.modules.message.service.MessageService;
import com.sqx.modules.pay.controller.app.AliPayController;
import com.sqx.modules.pay.service.WxService;
import com.sqx.modules.vipDetails.dao.VipDetailsDao;
import com.sqx.modules.vipDetails.entity.VipDetails;
import com.sqx.modules.vipDetails.service.IVipDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.servlet.http.HttpServletRequest;
import java.time.LocalDateTime;
import java.util.Date;

/**
 * vip配置 服务实现类
 *
 * @author wuChang
 * @since 2023-09-14
 */
@Service
public class VipDetailsServiceImpl extends ServiceImpl<VipDetailsDao, VipDetails> implements IVipDetailsService {
    @Autowired
    private MessageService messageService;
    @Autowired
    private UserService userService;
    @Autowired
    private UserMoneyDetailsService moneyDetailsService;
    @Autowired
    private UserMoneyService userMoneyService;
    @Autowired
    private WxService wxService;
    @Autowired
    private AliPayController aliPayController;
    @Override
    public Result saveVipDetails(VipDetails vipDetails) {
        if (vipDetails.getId() == null) {
            return Result.upStatus(baseMapper.insert(vipDetails));
        } else {
            return Result.upStatus(baseMapper.updateById(vipDetails));
        }
    }

    @Override
    public IPage<VipDetails> getVipDetailsList(Integer page, Integer limit, VipDetails vipDetails) {
        Page<VipDetails> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
            pages.setSize(-1);
        }
        return baseMapper.selectPage(pages, new QueryWrapper<>(vipDetails).orderByAsc("sort"));
    }

    @Override
    public Result deleteVipDetails(Long id) {
        baseMapper.deleteById(id);
        return Result.success();
    }

    @Override
    public Result giveUserVip(Long userId, Integer num) {
        UserEntity userEntity = userService.getById(userId);
        if (userEntity.getVipExpireTime() != null) {
            if (LocalDateTime.now().isAfter(userEntity.getVipExpireTime())) {
                userEntity.setVipExpireTime(LocalDateTime.now().plusDays(num));
            } else {
                userEntity.setVipExpireTime(userEntity.getVipExpireTime().plusDays(num));
            }
        } else {
            userEntity.setVipExpireTime(LocalDateTime.now().plusDays(num));
        }
        userEntity.setIsVip(1);
        userService.updateById(userEntity);
        MessageInfo messageInfo = new MessageInfo();
        messageInfo.setUserId(userId.toString());
        messageInfo.setTitle("赠送会员");
        messageInfo.setContent("系统赠送您会员" + "共" + num + "天");
        messageInfo.setUserName(userEntity.getUserName());
        messageInfo.setUserId(String.valueOf(userEntity.getUserId()));
        messageInfo.setCreateAt(DateUtils.format(new Date(), DateUtils.DATE_TIME_PATTERN));
        messageInfo.setState("5");
        messageInfo.setStatus(5);
        messageInfo.setIsSee("0");
        messageService.saveBody(messageInfo);
        return Result.success();

    }


    /**
     * @param userId   用户id
     * @param vipId  会员id
     * @param classify 支付类型
     */
    @Override
    public Result vipCallback(Long userId, Long vipId, Integer classify) {
        VipDetails vipDetails = baseMapper.selectById(vipId);
        UserEntity userEntity = userService.getById(userId);
        userEntity.setIsVip(1);
        if (userEntity.getVipExpireTime() != null) {
            if (LocalDateTime.now().isAfter(userEntity.getVipExpireTime())) {
                userEntity.setVipExpireTime(LocalDateTime.now().plusMonths(vipDetails.getVipMonthCount()));
            } else {
                userEntity.setVipExpireTime(userEntity.getVipExpireTime().plusMonths(vipDetails.getVipMonthCount()));
            }
        } else {
            userEntity.setVipExpireTime(LocalDateTime.now().plusMonths(vipDetails.getVipMonthCount()));
        }
        userService.updateById(userEntity);
        String title = "";
        if (classify == 0) {
            //余额
            title = "余额";
        } else if (classify == 1 || classify == 2 || classify == 3) {
            //微信
            title = "微信";
        } else {
            //支付宝
            title = "支付宝";
        }
        UserMoneyDetails moneyDetails = new UserMoneyDetails();
        moneyDetails.setTitle(title + "购买会员《" + vipDetails.getVipName() + "》");
        moneyDetails.setMoney(vipDetails.getMoney());
        moneyDetails.setUserId(userId);
        moneyDetails.setClassify(4);
        moneyDetails.setType(2);
        moneyDetails.setState(2);
        moneyDetails.setUserType(1);
        moneyDetails.setContent(title + "购买会员《" + vipDetails.getVipName() + "》花费:" + vipDetails.getMoney() + "元");
        moneyDetails.setCreateTime(DateUtils.format(new Date()));
        return moneyDetailsService.save(moneyDetails) ? Result.success() : Result.error();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Result balancePay(Long userId, Long id) {
        VipDetails vipDetails = baseMapper.selectById(id);
        if (vipDetails == null) {
            return Result.error("当前会员类型不存在!");
        }
        UserMoney wallet = userMoneyService.selectUserMoneyByUserId(userId);
        if (wallet.getMoney().compareTo(vipDetails.getMoney()) >= 0) {
            userMoneyService.updateMoney(2, userId, vipDetails.getMoney());
            vipCallback(userId, vipDetails.getId(), 0);
            return Result.success("购买成功!");
        } else {
            return Result.error("你的余额不足,请充值后重试!");
        }
    }

    @Override
    public Result userBuyVip(Long userId, Long id, Integer classify, HttpServletRequest request) throws Exception {
        VipDetails vipDetails = baseMapper.selectById(id);
        if (vipDetails == null) {
            return Result.error("当前会员类型不存在!");
        }
        if (classify == 0) {
            //余额
            return balancePay(userId, id);
        } else if (classify == 1 || classify == 2 || classify == 3) {
            //微信
            return wxService.buyVip(userId, vipDetails.getId(), classify,request);
        } else if (classify == 4 || classify == 5) {
            //支付宝支付
            return aliPayController.buyVip(userId, vipDetails.getId(), classify);
        } else {
            return Result.error("支付方式错误!");
        }
    }
}
