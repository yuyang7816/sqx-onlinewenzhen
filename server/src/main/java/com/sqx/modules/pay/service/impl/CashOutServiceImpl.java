package com.sqx.modules.pay.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.common.exception.SqxException;
import com.sqx.common.utils.Result;
import com.sqx.modules.app.dao.UserDao;
import com.sqx.modules.app.dao.UserMoneyDao;
import com.sqx.modules.app.entity.UserEntity;
import com.sqx.modules.app.entity.UserMoney;
import com.sqx.modules.app.entity.UserMoneyDetails;
import com.sqx.modules.app.service.UserMoneyDetailsService;
import com.sqx.modules.app.service.UserMoneyService;
import com.sqx.modules.app.service.UserService;
import com.sqx.modules.common.entity.CommonInfo;
import com.sqx.modules.common.service.CommonInfoService;
import com.sqx.modules.message.dao.MessageInfoDao;
import com.sqx.modules.message.entity.MessageInfo;
import com.sqx.modules.pay.dao.CashOutDao;
import com.sqx.modules.pay.domain.vo.SumCashVO;
import com.sqx.modules.pay.entity.CashOut;
import com.sqx.modules.pay.service.CashOutService;
import com.sqx.modules.utils.AmountCalUtils;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import weixin.popular.api.MessageAPI;
import weixin.popular.bean.message.templatemessage.TemplateMessage;
import weixin.popular.bean.message.templatemessage.TemplateMessageItem;
import weixin.popular.bean.message.templatemessage.TemplateMessageResult;
import weixin.popular.support.TokenManager;

import javax.websocket.SendResult;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.*;

/**
 * 提现申请记录
 */
@Service
public class CashOutServiceImpl extends ServiceImpl<CashOutDao, CashOut> implements CashOutService {

    /**
     * 提现申请记录
     */
    @Autowired
    private CashOutDao cashOutDao;
    /**
     * 通用配置
     */
    @Autowired
    private CommonInfoService commonInfoService;
    /**
     * app用户
     */
    @Autowired
    private UserService userService;
    @Autowired
    private MessageInfoDao messageInfoDao;
    @Autowired
    private UserMoneyService userMoneyService;
    @Autowired
    private UserMoneyDetailsService userMoneyDetailsService;
    @Autowired
    private UserDao userDao;
    @Autowired
    private UserMoneyDao userMoneyDao;



    @Override
    public IPage<CashOut> selectCashOutList(Integer page, Integer limit, CashOut cashOut) {
        Page<CashOut> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
            pages.setSize(-1);
        }
        return baseMapper.selectPage(pages, new QueryWrapper<>(cashOut).orderByDesc("create_at"));
    }


    @Override
    public CashOut selectById(Long id) {
        return cashOutDao.selectById(id);
    }

    @Override
    public int saveBody(CashOut cashOut) {
        return cashOutDao.insert(cashOut);
    }


    @Override
    public int update(CashOut cashOut) {
        return cashOutDao.updateById(cashOut);
    }


    @Override
    public void cashOutSuccess(UserEntity userByWxId, String date, String money, String payWay, String url) {
        if(userByWxId!=null){
            MessageInfo messageInfo = new MessageInfo();
            messageInfo.setState(String.valueOf(5));
            messageInfo.setContent("您好，您的提现转账成功，请注意查收！提现金额【" + money + "元】！支付宝收款账号 " + payWay + "感谢您的使用！如有疑问请在公众号中发送您的问题联系客服");
            messageInfo.setTitle("提现成功通知");
            messageInfo.setUserName(userByWxId.getUserName());
            messageInfo.setUserId(String.valueOf(userByWxId.getUserId()));
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            Date now = new Date();
            messageInfo.setCreateAt(sdf.format(now));
            messageInfo.setIsSee("0");
            messageInfoDao.insert(messageInfo);
            if (userByWxId.getClientid() != null) {
                userService.pushToSingle("提现成功通知", "您好，您的提现转账成功，请注意查收！提现金额【" + money + "元】！支付宝收款账号 " + payWay + "感谢您的使用！如有疑问请在公众号中发送您的问题联系客服", userByWxId.getClientid());
            }
            CommonInfo three = commonInfoService.findOne(39);
            String apkey = "";
            if (three != null) {
                apkey = three.getValue();
            }
            if(StringUtils.isNotBlank(userByWxId.getOpenId())){
                LinkedHashMap<String, TemplateMessageItem> data = new LinkedHashMap<>();
                data.put("first", new TemplateMessageItem("您好，您的提现转账成功，请注意查收", "#d71345"));
                data.put("keyword1", new TemplateMessageItem(money + " 元", "#d71345"));
                data.put("keyword2", new TemplateMessageItem(date, "#d71345"));
                data.put("remark", new TemplateMessageItem("支付宝收款账号 " + payWay + "感谢您的使用！如有疑问请在公众号中发送您的问题联系客服", null));
                sendWxMessage(apkey, data, userByWxId.getOpenId(), url);
            }
        }

    }

    /**
     * 退款成功通知
     *
     * @param
     * @param date
     * @param money
     * @param url
     */
    @Override
    public void refundSuccess(UserEntity userByWxId, String date, String money, String url, String content) {
        MessageInfo messageInfo = new MessageInfo();
        messageInfo.setState(String.valueOf(5));
        messageInfo.setContent(content);
        messageInfo.setTitle("提现失败提醒");
        messageInfo.setUserName(userByWxId.getUserName());
        messageInfo.setUserId(String.valueOf(userByWxId.getUserId()));
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date now = new Date();
        messageInfo.setCreateAt(sdf.format(now));
        messageInfo.setIsSee("0");
        messageInfoDao.insert(messageInfo);
        if (userByWxId.getClientid() != null) {
            userService.pushToSingle("提现失败提醒", content, userByWxId.getClientid());
        }
        CommonInfo three = commonInfoService.findOne(77);
        String apkey = "";
        if (three != null) {
            apkey = three.getValue();
        }
        if(StringUtils.isNotBlank(userByWxId.getOpenId())){
            LinkedHashMap<String, TemplateMessageItem> data = new LinkedHashMap<>();
            data.put("first", new TemplateMessageItem("您好，您发起的提现失败了", "#d71345"));
            data.put("keyword1", new TemplateMessageItem(money + " 元", "#d71345"));
            data.put("keyword2", new TemplateMessageItem(date, "#d71345"));
            data.put("keyword3", new TemplateMessageItem(content, "#d71345"));
            data.put("remark", new TemplateMessageItem("请您按照失败原因修改相关信息后，重新提现！", null));
            sendWxMessage(apkey, data, userByWxId.getOpenId(), url);
        }

    }

    @Override
    public Double sumMoney(String time, Integer flag) {
        return cashOutDao.sumMoney(time, flag);
    }

    @Override
    public Integer countMoney(String time, Integer flag) {
        return cashOutDao.countMoney(time, flag);
    }

    @Override
    public Integer stayMoney(String time, Integer flag) {
        return cashOutDao.stayMoney(time, flag);
    }

    @Override
    public void updateMayMoney(int i, Long userId, Double money) {
        cashOutDao.updateMayMoney(i, userId, money);
    }


    @Override
    public List<CashOut> selectCashOutLimit3() {
        return cashOutDao.selectCashOutLimit3();
    }

    private void sendWxMessage(String templateId, LinkedHashMap<String, TemplateMessageItem> data, String openid, String url) {
        TemplateMessage templateMessage = new TemplateMessage();
        templateMessage.setTouser(openid);
        templateMessage.setTemplate_id(templateId);
        templateMessage.setData(data);
        templateMessage.setUrl(url);
        TemplateMessageResult templateMessageResult = MessageAPI.messageTemplateSend(getWxToken(), templateMessage);
        if (templateMessageResult.isSuccess()) {
            new SendResult();
        } else {
            new SendResult();
        }
    }

    private String getWxToken() {
        try {
            //微信appid
            CommonInfo one = commonInfoService.findOne(5);
            return TokenManager.getToken(one.getValue());
        } catch (Exception e) {
            throw new RuntimeException("GET_ACCESS_TOKEN_FAIL");
        }
    }


    @Override
    @Transactional
    public Result cashMoney(Long userId, Double money,Integer classify) {
        // 提现日
        List<Integer> days = new ArrayList<>();
        days.add(7);
        days.add(14);
        days.add(28);

        int dayOfMonth = LocalDate.now().getDayOfMonth();
        if (!days.contains(dayOfMonth)) {
            throw new SqxException("今天不是提现日， 请在每月的7、14、28日提现");
        }

        if(classify==null){
            classify=1;
        }
        if (money == null || money <= 0.00) {
            return Result.error("请不要输入小于0的数字,请输入正确的提现金额！");
        }
        //最低提现金额
        CommonInfo one = commonInfoService.findOne(112);
        if (one != null && money < Double.parseDouble(one.getValue())) {
            return Result.error("输入金额不满足最低提现金额，请重新输入！");
        }
        //最高提现金额
        CommonInfo one2 = commonInfoService.findOne(153);
        if (one2 != null && money > Double.parseDouble(one2.getValue())) {
            return Result.error(-100, "输入金额过大，不能大于" + one2.getValue() + "，请重新输入！");
        }
        UserEntity userEntity = userService.selectUserById(userId);
        if(classify==2 || classify==3){
            String value = commonInfoService.findOne(244).getValue();
            if("2".equals(value)){
                if(StringUtils.isEmpty(userEntity.getWxImg())){
                    return Result.error("请绑定微信提现收款码！");
                }
            }

        }
        CommonInfo one3 = commonInfoService.findOne(154);
        //手续费
        CommonInfo one1 = commonInfoService.findOne(152);

        //计算提现金额所需要的手续费  小于0.01 的按0.01来算
        Double mul = AmountCalUtils.mul(money, Double.parseDouble(one1.getValue()));
        if (mul < 0.01) {
            mul = 0.01;
        }
        //查询账户的余额
        UserEntity userInfo = userService.getById(userId);
//        UserMoney userMoney = userMoneyService.selectUserMoneyByUserId(userId);
        if(money>userInfo.getBalance().doubleValue()){
            return Result.error("金额不足，请输入正确的金额！");
        }
        //提现判断金额是否足够
        Double moneySum = AmountCalUtils.add(new BigDecimal(money), new BigDecimal(mul)).doubleValue(); //金额=提现金额+手续费
        Double moneySub = AmountCalUtils.sub(new BigDecimal(money), new BigDecimal(mul)).doubleValue(); //金额=提现金额+手续费
        if ((userInfo.getBalance()).compareTo(BigDecimal.valueOf(moneySum)) > -1) { //用户金额足够
            //扣除可提现金额直接在数据库进行操作
            //增加金额操作记录
            Double moneys=AmountCalUtils.divide(money,Double.parseDouble(one3.getValue()));
//            userMoneyService.updateMoney(2,userId,BigDecimal.valueOf(moneySum));

            userDao.decrBalance(userId, BigDecimal.valueOf(moneySum));

            UserMoneyDetails userMoneyDetails = new UserMoneyDetails();
            userMoneyDetails.setUserId(userId);
            userMoneyDetails.setUserType(2);
            userMoneyDetails.setTitle("提现：" + moneys);

            userMoneyDetails.setType(2);
            userMoneyDetails.setMoney(new BigDecimal(moneySum));
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            userMoneyDetails.setCreateTime(sdf.format(new Date()));

            CashOut cashOut = new CashOut();
            cashOut.setState(0);
            cashOut.setClassify(classify);
            if(classify==2 || classify==3){
                cashOut.setWxImg(userEntity.getWxImg());
                userMoneyDetails.setContent("微信提现：" + moneys + "，扣除："+moneySum+"，手续费：" + mul );
            }else{
                userMoneyDetails.setContent("支付宝提现：" + moneys + "，扣除："+moneySum+"，手续费：" + mul );
            }
            cashOut.setZhifubao(userEntity.getZhiFuBao());
            cashOut.setZhifubaoName(userEntity.getZhiFuBaoName());
            cashOut.setMoney(moneys.toString());
            cashOut.setCreateAt(sdf.format(new Date()));
            cashOut.setUserId(userEntity.getUserId());
            cashOut.setRate(moneySum);
            cashOut.setOrderNumber(String.valueOf(System.currentTimeMillis()));
            baseMapper.insert(cashOut);
            userMoneyDetailsService.save(userMoneyDetails);
            //扣除金额直接在数据库进行操作
            return Result.success("提现成功，将在三个工作日内到账，请耐心等待！");
        }else{
            //扣除可提现金额直接在数据库进行操作
            //增加金额操作记录
            Double moneys=AmountCalUtils.divide(moneySub,Double.parseDouble(one3.getValue()));

            userDao.decrBalance(userId, BigDecimal.valueOf(money));

            UserMoneyDetails userMoneyDetails = new UserMoneyDetails();
            userMoneyDetails.setUserId(userId);
            userMoneyDetails.setUserType(2);
            userMoneyDetails.setTitle("提现：" + moneys);
            userMoneyDetails.setContent("支付宝提现：" + moneys + "，扣除："+money+"，手续费：" + mul );
            userMoneyDetails.setType(2);
            userMoneyDetails.setMoney(new BigDecimal(money));
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            userMoneyDetails.setCreateTime(sdf.format(new Date()));
            userMoneyDetailsService.save(userMoneyDetails);
            CashOut cashOut = new CashOut();
            cashOut.setState(0);
            cashOut.setClassify(classify);
            if(classify==2 || classify==3){
                cashOut.setWxImg(userEntity.getWxImg());
                userMoneyDetails.setContent("微信提现：" + moneys + "，扣除："+moneySum+"，手续费：" + mul );
            }else{
                userMoneyDetails.setContent("支付宝提现：" + moneys + "，扣除："+moneySum+"，手续费：" + mul );
            }
            cashOut.setZhifubao(userEntity.getZhiFuBao());
            cashOut.setZhifubaoName(userEntity.getZhiFuBaoName());
            cashOut.setMoney(moneys.toString());
            cashOut.setCreateAt(sdf.format(new Date()));
            cashOut.setUserId(userEntity.getUserId());
            cashOut.setRate(money);
            cashOut.setOrderNumber(String.valueOf(System.currentTimeMillis()));
            baseMapper.insert(cashOut);
            return Result.success("提现成功，将在三个工作日内到账，请耐心等待！");
        }
    }

    @Override
    public HashMap<String, Object> statisticsMoney(String time, Integer flag) {
        HashMap<String, Object> hashMap = new HashMap<>();
        //总提现金额
        BigDecimal allMoney = cashOutDao.sumCashMoney(time, flag, null, null);
        //支付宝提现金额
        BigDecimal zfbAllMoney = cashOutDao.sumCashMoney(time, flag, null, 1);
        //微信提现金额
        BigDecimal wxAllMoney = cashOutDao.sumCashMoney(time, flag, null, 2);
        //待提现金额
        BigDecimal waitMoney = cashOutDao.sumCashMoney(time, flag, 0, null);
        //支付宝待提现金额
        BigDecimal zfbWaitMoney = cashOutDao.sumCashMoney(time, flag, 0, 1);
        //微信待提现金额
        BigDecimal wxWaitMoney = cashOutDao.sumCashMoney(time, flag, 0, 2);
        //同意提现金额
        BigDecimal traverseMoney = cashOutDao.sumCashMoney(time, flag, 1, null);
        //支付宝同意提现金额
        BigDecimal zfbTraverseMoney = cashOutDao.sumCashMoney(time, flag, 1, 1);
        //微信同意提现金额
        BigDecimal wxTraverseMoney = cashOutDao.sumCashMoney(time, flag, 1, 2);
        //驳回提现金额
        BigDecimal refuseMoney = cashOutDao.sumCashMoney(time, flag, -1, null);
        //支付宝驳回提现金额
        BigDecimal zfbRefuseMoney = cashOutDao.sumCashMoney(time, flag, -1, 1);
        //微信驳回提现金额
        BigDecimal wxRefuseMoney = cashOutDao.sumCashMoney(time, flag, -1, 2);

        //总提现次数
        BigDecimal allCount = cashOutDao.sumCashMoneyCount(time, flag, null, null);
        //支付宝提现次数
        BigDecimal zfbAllCount = cashOutDao.sumCashMoneyCount(time, flag, null, 1);
        //微信提现次数
        BigDecimal wxAllCount = cashOutDao.sumCashMoneyCount(time, flag, null, 2);
        //待提现次数
        BigDecimal waitCount = cashOutDao.sumCashMoneyCount(time, flag, 0, null);
        //支付宝待提现次数
        BigDecimal zfbWaitCount = cashOutDao.sumCashMoneyCount(time, flag, 0, 1);
        //微信待提现次数
        BigDecimal wxWaitCount = cashOutDao.sumCashMoneyCount(time, flag, 0, 2);
        //同意提现次数
        BigDecimal traverseCount = cashOutDao.sumCashMoneyCount(time, flag, 1, null);
        //支付宝同意提现次数
        BigDecimal zfbTraverseCount = cashOutDao.sumCashMoneyCount(time, flag, 1, 1);
        //微信同意提现次数
        BigDecimal wxTraverseCount = cashOutDao.sumCashMoneyCount(time, flag, 1, 2);
        //驳回提现次数
        BigDecimal refuseCount = cashOutDao.sumCashMoneyCount(time, flag, -1, null);
        //支付宝驳回提现次数
        BigDecimal zfbRefuseCount = cashOutDao.sumCashMoneyCount(time, flag, -1, 1);
        //微信驳回提现次数
        BigDecimal wxRefuseCount = cashOutDao.sumCashMoneyCount(time, flag, -1, 2);


        hashMap.put("allCount", allCount);
        hashMap.put("zfbAllCount", zfbAllCount);
        hashMap.put("wxAllCount", wxAllCount);
        hashMap.put("waitCount", waitCount);
        hashMap.put("zfbWaitCount", zfbWaitCount);
        hashMap.put("wxWaitCount", wxWaitCount);
        hashMap.put("traverseCount", traverseCount);
        hashMap.put("zfbTraverseCount", zfbTraverseCount);
        hashMap.put("wxTraverseCount", wxTraverseCount);
        hashMap.put("refuseCount", refuseCount);
        hashMap.put("zfbRefuseCount", zfbRefuseCount);
        hashMap.put("wxRefuseCount", wxRefuseCount);


        hashMap.put("allMoney", allMoney);
        hashMap.put("zfbAllMoney", zfbAllMoney);
        hashMap.put("wxAllMoney", wxAllMoney);
        hashMap.put("waitMoney", waitMoney);
        hashMap.put("zfbWaitMoney", zfbWaitMoney);
        hashMap.put("wxWaitMoney", wxWaitMoney);
        hashMap.put("traverseMoney", traverseMoney);
        hashMap.put("zfbTraverseMoney", zfbTraverseMoney);
        hashMap.put("wxTraverseMoney", wxTraverseMoney);
        hashMap.put("refuseMoney", refuseMoney);
        hashMap.put("zfbRefuseMoney", zfbRefuseMoney);
        hashMap.put("wxRefuseMoney", wxRefuseMoney);
        return hashMap;
    }

    @Override
    public HashMap<String, Object> payMember(String time, Integer flag) {
        HashMap<String, Object> hashMap = new HashMap<>();
        //微信app
        BigDecimal wxApp = baseMapper.getRechargeWay(time, flag, 1);
        //微信公众号
        BigDecimal wxOfficial = baseMapper.getRechargeWay(time, flag, 2);
        //微信小程序
        BigDecimal wxCourse = baseMapper.getRechargeWay(time, flag, 3);
        //支付宝app
        BigDecimal zfbApp = baseMapper.getRechargeWay(time, flag, 4);
        //支付宝H5
        BigDecimal zfbH5 = baseMapper.getRechargeWay(time, flag, 5);

        BigDecimal allMoney = wxApp.add(wxOfficial).add(wxCourse).add(zfbApp).add(zfbH5);
        hashMap.put("wxApp", wxApp);
        hashMap.put("wxOfficial", wxOfficial);
        hashMap.put("wxCourse", wxCourse);
        hashMap.put("zfbApp", zfbApp);
        hashMap.put("zfbH5", zfbH5);
        hashMap.put("allMoney", allMoney);
        return hashMap;
    }

    @Override
    public IPage<CashOut> selectAdminHelpProfit(Integer page, Integer limit, String startTime, String endTime, CashOut cashOut) {
        Page<CashOut> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
            pages.setSize(-1);
        }
        return baseMapper.selectAdminHelpProfit(pages,startTime,endTime,cashOut);
    }

    @Override
    public SumCashVO sumCash(Long userId) {
        UserMoney userMoney = userMoneyService.getOne(new LambdaQueryWrapper<UserMoney>().eq(UserMoney::getUserId, userId));
        BigDecimal withdrawingAmount = baseMapper.sumCashByState(userId, 0);
        BigDecimal withdrawedAmount = baseMapper.sumCashByState(userId, 1);
        BigDecimal serviceCharge = withdrawedAmount.multiply(BigDecimal.valueOf(0.01)).add(withdrawingAmount.multiply(BigDecimal.valueOf(0.01)));

        SumCashVO vo = new SumCashVO();
        vo.setWithdrawingAmount(withdrawingAmount);
        vo.setWithdrawedAmount(withdrawedAmount);
        vo.setCurrAmount(userMoney.getMoney());
        vo.setAccAmount(withdrawedAmount.add(withdrawingAmount).add(userMoney.getMoney()).add(serviceCharge));

        return vo;
    }

    @Override
    public Result doctorCashMoney(Long userId, Double money, Integer classify) {
        // 提现日
        List<Integer> days = new ArrayList<>();
        days.add(7);
        days.add(14);
        days.add(28);

        int dayOfMonth = LocalDate.now().getDayOfMonth();
        if (!days.contains(dayOfMonth)) {
            throw new SqxException("今天不是提现日， 请在每月的7、14、28日提现");
        }

        if (Objects.isNull(classify)) {
            throw new SqxException("请选择提现方式");
        }

        if (money == null || money <= 0.00) {
            return Result.error("请不要输入小于0的数字,请输入正确的提现金额！");
        }

        //最低提现金额
        CommonInfo one = commonInfoService.findOne(112);
        if (one != null && money < Double.parseDouble(one.getValue())) {
            return Result.error("输入金额不满足最低提现金额，请重新输入！");
        }
        //最高提现金额
        CommonInfo one2 = commonInfoService.findOne(153);
        if (one2 != null && money > Double.parseDouble(one2.getValue())) {
            return Result.error(-100, "输入金额过大，不能大于" + one2.getValue() + "，请重新输入！");
        }

        CommonInfo one3 = commonInfoService.findOne(154);
        //手续费率
        CommonInfo feeRate = commonInfoService.findOne(152);

        // 手续费
        double fee = AmountCalUtils.mul(money, Double.parseDouble(feeRate.getValue()));
        if (fee < 0.01) {
            fee = 0.01;
        }

        UserEntity userEntity = userService.selectUserById(userId);
        UserMoney userMoney = userMoneyService.selectUserMoneyByUserId(userId);
        if (Objects.isNull(userMoney)) {
            throw new SqxException("钱包不存在");
        }

        if (money > userMoney.getMoney().doubleValue()) {
            return Result.error("金额不足");
        }

        // 扣除金额
        double deductAmount = AmountCalUtils.add(new BigDecimal(money), new BigDecimal(fee)).doubleValue();
        // 实际到账金额
        double accountAmount = AmountCalUtils.sub(new BigDecimal(money), new BigDecimal(fee)).doubleValue();

        if ((userMoney.getMoney()).compareTo(BigDecimal.valueOf(deductAmount)) > -1) { //用户金额足够
            //扣除可提现金额直接在数据库进行操作
            //增加金额操作记录
            Double moneys=AmountCalUtils.divide(money,Double.parseDouble(one3.getValue()));
//            userMoneyService.updateMoney(2,userId,BigDecimal.valueOf(moneySum));

            userMoneyDao.decr(userId, BigDecimal.valueOf(deductAmount));

            UserMoneyDetails userMoneyDetails = new UserMoneyDetails();
            userMoneyDetails.setUserId(userId);
            userMoneyDetails.setUserType(2);
            userMoneyDetails.setTitle("提现：" + moneys);

            userMoneyDetails.setType(2);
            userMoneyDetails.setMoney(new BigDecimal(deductAmount));
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            userMoneyDetails.setCreateTime(sdf.format(new Date()));

            CashOut cashOut = new CashOut();
            cashOut.setState(0);
            cashOut.setClassify(classify);
            if(classify==2 || classify==3){
                cashOut.setWxImg(userEntity.getWxImg());
                userMoneyDetails.setContent("微信提现：" + moneys + "，扣除："+deductAmount+"，手续费：" + fee );
            }else{
                userMoneyDetails.setContent("支付宝提现：" + moneys + "，扣除："+deductAmount+"，手续费：" + fee );
            }
            cashOut.setZhifubao(userEntity.getZhiFuBao());
            cashOut.setZhifubaoName(userEntity.getZhiFuBaoName());
            cashOut.setMoney(moneys.toString());
            cashOut.setCreateAt(sdf.format(new Date()));
            cashOut.setUserId(userEntity.getUserId());
            cashOut.setRate(fee);
            cashOut.setOrderNumber(String.valueOf(System.currentTimeMillis()));
            baseMapper.insert(cashOut);
            userMoneyDetailsService.save(userMoneyDetails);
            //扣除金额直接在数据库进行操作
            return Result.success("提现成功，将在三个工作日内到账，请耐心等待！");
        }else{
            //扣除可提现金额直接在数据库进行操作
            //增加金额操作记录
            Double moneys=AmountCalUtils.divide(accountAmount,Double.parseDouble(one3.getValue()));

            userMoneyDao.decr(userId, BigDecimal.valueOf(money));

            UserMoneyDetails userMoneyDetails = new UserMoneyDetails();
            userMoneyDetails.setUserId(userId);
            userMoneyDetails.setUserType(2);
            userMoneyDetails.setTitle("提现：" + moneys);
            userMoneyDetails.setContent("支付宝提现：" + moneys + "，扣除："+money+"，手续费：" + fee );
            userMoneyDetails.setType(2);
            userMoneyDetails.setMoney(new BigDecimal(money));
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            userMoneyDetails.setCreateTime(sdf.format(new Date()));
            userMoneyDetailsService.save(userMoneyDetails);
            CashOut cashOut = new CashOut();
            cashOut.setState(0);
            cashOut.setClassify(classify);
            if(classify==2 || classify==3){
                cashOut.setWxImg(userEntity.getWxImg());
                userMoneyDetails.setContent("微信提现：" + moneys + "，扣除："+accountAmount+"，手续费：" + fee );
            }else{
                userMoneyDetails.setContent("支付宝提现：" + moneys + "，扣除："+accountAmount+"，手续费：" + fee );
            }
            cashOut.setZhifubao(userEntity.getZhiFuBao());
            cashOut.setZhifubaoName(userEntity.getZhiFuBaoName());
            cashOut.setMoney(moneys.toString());
            cashOut.setCreateAt(sdf.format(new Date()));
            cashOut.setUserId(userEntity.getUserId());
            cashOut.setRate(money);
            cashOut.setOrderNumber(String.valueOf(System.currentTimeMillis()));
            baseMapper.insert(cashOut);
            return Result.success("提现成功，将在三个工作日内到账，请耐心等待！");
        }
    }
}
