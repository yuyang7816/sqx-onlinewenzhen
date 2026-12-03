package com.sqx.modules.statistics.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.sqx.common.utils.Result;
import com.sqx.modules.app.dao.UserDao;
import com.sqx.modules.app.dao.UserMoneyDetailsDao;
import com.sqx.modules.app.entity.UserEntity;
import com.sqx.modules.app.entity.UserMoneyDetails;
import com.sqx.modules.follow.dao.FollowDao;
import com.sqx.modules.follow.entity.Follow;
import com.sqx.modules.indent.dao.IndentDao;
import com.sqx.modules.indent.entity.Indent;
import com.sqx.modules.statistics.domain.StartAndEndDateAo;
import com.sqx.modules.statistics.domain.bo.ChartStatisticsBO;
import com.sqx.modules.statistics.domain.vo.OrderStatisticsVO;
import com.sqx.modules.statistics.domain.bo.StatisticsBO;
import com.sqx.modules.statistics.domain.vo.OrderLineChartStatisticsVO;
import com.sqx.modules.statistics.domain.vo.UserLineChartStatisticsVO;
import com.sqx.modules.statistics.domain.vo.UserStatisticsVO;
import com.sqx.modules.statistics.domain.vo.UserTypeStatisticsVO;
import com.sqx.modules.statistics.service.StatisticsService;
import com.sqx.modules.tbCoupon.dao.TbCouponUserDao;
import com.sqx.modules.tbCoupon.entity.TbCouponUser;
import com.sqx.modules.userCertification.dao.UserCertificationDao;
import com.sqx.modules.userCertification.entity.UserCertification;
import com.sqx.modules.utils.DateUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

/**
 * @author chengming
 * @since 2025/1/6
 */
@Service
public class StatisticsServiceImpl implements StatisticsService {

    @Autowired
    private FollowDao followDao;
    @Autowired
    private IndentDao indentDao;
    @Autowired
    private TbCouponUserDao tbCouponUserDao;
    @Autowired
    private UserDao userDao;
    @Autowired
    private UserMoneyDetailsDao userMoneyDetailsDao;
    @Autowired
    private UserCertificationDao userCertificationDao;

    @Override
    public Result aggregate(Long userId) {
        // 我的关注
        CompletableFuture<Integer> followFuture = getFollowNum(userId);

        // 我的咨询 （进行中的订单）
        CompletableFuture<Integer> consultFuture = getConsultNum(userId);

        // 优惠券数量
        CompletableFuture<Integer> couponFuture = getCouponNum(userId);

        // 等待所有任务完成
        CompletableFuture.allOf(followFuture, consultFuture, couponFuture).join();

        // 获取结果
        try {
            Integer followNum = followFuture.get();
            Integer consultNum = consultFuture.get();
            Integer couponNum = couponFuture.get();

            Map<String, Integer> map = new HashMap<>();
            map.put("followNum", followNum);
            map.put("consultNum", consultNum);
            map.put("couponNum", couponNum);
            return Result.success().put("data", map);
        } catch (Exception e) {
            e.printStackTrace();
            Map<String, Integer> map = new HashMap<>();
            map.put("followNum", 0);
            map.put("consultNum", 0);
            map.put("couponNum", 0);
            return Result.success().put("data", map);
        }
    }

    @Override
    public Result userStatistics() {
        UserStatisticsVO.UserNumVO userNumVO = userNumCount();
        UserStatisticsVO.RechargeVO rechargeVO = rechargeCount();

        UserStatisticsVO vo = new UserStatisticsVO();
        vo.setUserNumVO(userNumVO);
        vo.setRechargeVO(rechargeVO);
        return Result.success().put("data", vo);
    }

    @Override
    public Result orderStatistics(StatisticsBO statisticsBo) {
        List<Indent> indentList = indentDao.selectList(new QueryWrapper<>());

        // 数量
        // 总订单数
        long allNum = indentList.size();

        // 等待支付订单数
        long waitPayNum = countOrderNumByStatus(indentList, 0);

        // 待接单订单数
        long pendingNum = countOrderNumByStatus(indentList, 1);

        // 问诊中订单数
        long underwayNum = countOrderNumByStatus(indentList, 2);

        // 已完成订单数
        long completeNum = countOrderNumByStatus(indentList, 3);

        // 已取消订单数
        long cancelNum = countOrderNumByStatus(indentList, 4);

        // 金额
        // 总金额
        BigDecimal allAmount = indentList.stream()
                .map(Indent::getIndentMoney)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        // 等待支付金额
        BigDecimal waitPayAmount = sumOrderAmountByStatus(indentList, 0);

        // 待接单金额
        BigDecimal pendingAmount = sumOrderAmountByStatus(indentList, 1);

        // 问诊中金额
        BigDecimal underwayAmount = sumOrderAmountByStatus(indentList, 2);

        // 已完成金额
        BigDecimal completeAmount = sumOrderAmountByStatus(indentList, 3);

        // 已取消金额
        BigDecimal cancelAmount = sumOrderAmountByStatus(indentList, 4);

        OrderStatisticsVO.OrderVO orderVO = new OrderStatisticsVO.OrderVO();
        orderVO.setAllNum(allNum);
        orderVO.setWaitPayNum(waitPayNum);
        orderVO.setPendingNum(pendingNum);
        orderVO.setUnderwayNum(underwayNum);
        orderVO.setCompleteNum(completeNum);
        orderVO.setCancelNum(cancelNum);

        OrderStatisticsVO.AmountVO amountVO = new OrderStatisticsVO.AmountVO();
        amountVO.setAllAmount(allAmount);
        amountVO.setWaitPayAmount(waitPayAmount);
        amountVO.setPendingAmount(pendingAmount);
        amountVO.setUnderwayAmount(underwayAmount);
        amountVO.setCompleteAmount(completeAmount);
        amountVO.setCancelAmount(cancelAmount);

        OrderStatisticsVO vo = new OrderStatisticsVO();
        vo.setOrderVO(orderVO);
        vo.setAmountVO(amountVO);
        return Result.success().put("data", vo);
    }

    @Override
    public Result userTypeStatistics(StatisticsBO statisticsBo) {
        List<UserEntity> userList = userDao.selectList(new QueryWrapper<>());

        // 总用户
        long allNum = userList.size();

        // 普通用户
        long ordinaryUserNum = userList.stream()
                .filter(item -> 1 == item.getUserType())
                .count();

        // 会员用户
        long vipUserNum = userList.stream()
                .filter(item -> 1 == item.getIsVip())
                .count();

        // H5用户
        long h5UserNum = userList.stream()
                .filter(item -> "H5".equals(item.getPlatform()))
                .count();

        // APP用户
        long appUserNum = userList.stream()
                .filter(item -> "APP".equals(item.getPlatform()))
                .count();

        // 小程序用户
        long webUserNum = userList.stream()
                .filter(item -> "WEB".equals(item.getPlatform()))
                .count();

        // 医生用户
        long doctorUserNum = userList.stream()
                .filter(item -> 2 == item.getUserType())
                .count();

        UserTypeStatisticsVO vo = new UserTypeStatisticsVO();
        vo.setAllNum(allNum);
        vo.setOrdinaryUserNum(ordinaryUserNum);
        vo.setVipUserNum(vipUserNum);
        vo.setH5UserNum(h5UserNum);
        vo.setAppUserNum(appUserNum);
        vo.setWebUserNum(webUserNum);
        vo.setDoctorUserNum(doctorUserNum);

        return Result.success().put("data", vo);
    }

    @Override
    public Result orderLineChartStatistics(ChartStatisticsBO chartStatisticsBO) {
        // 日期列表
        LocalDate startDate = LocalDate.parse(chartStatisticsBO.getStartTime(), DateUtil.DATE_FORMATTER);
        LocalDate endDate = LocalDate.parse(chartStatisticsBO.getEndTime(), DateUtil.DATE_FORMATTER);
        List<String> dateList = DateUtil.getDatesBetween(startDate, endDate);

        // 订单列表
        List<Indent> indentList = indentDao.selectList(new LambdaQueryWrapper<Indent>()
                .between(Indent::getCreateTime, LocalDateTime.of(startDate, LocalTime.MIN), LocalDateTime.of(endDate, LocalTime.MAX))
        );
        Map<String, List<Indent>> indentDateMap = indentList.stream().collect(Collectors.groupingBy(item -> DateUtil.formatToDate(item.getCreateTime())));

        // 订单数量列表
        List<Long> orderNumList = new ArrayList<>(dateList.size());
        // 订单金额列表
        List<BigDecimal> orderAmountList = new ArrayList<>(dateList.size());
        List<Long> waitPayOrderNumList = new ArrayList<>(dateList.size());
        List<Long> pendingOrderNumList = new ArrayList<>(dateList.size());
        List<Long> underwayOrderNumList = new ArrayList<>(dateList.size());
        List<Long> completedOrderNumList = new ArrayList<>(dateList.size());
        List<Long> cancelOrderNumList = new ArrayList<>(dateList.size());

        for (String currDate : dateList) {
            if (indentDateMap.containsKey(currDate)) {
                List<Indent> currDateIndentList = indentDateMap.get(currDate);
                orderNumList.add((long) currDateIndentList.size());

                BigDecimal sumOrderAmount = currDateIndentList.stream()
                        .map(Indent::getIndentMoney)
                        .reduce(BigDecimal.ZERO, BigDecimal::add);
                orderAmountList.add(sumOrderAmount);

                waitPayOrderNumList.add(countOrderNumByStatus(indentList, 0));
                pendingOrderNumList.add(countOrderNumByStatus(indentList, 0));
                underwayOrderNumList.add(countOrderNumByStatus(indentList, 0));
                completedOrderNumList.add(countOrderNumByStatus(indentList, 0));
                cancelOrderNumList.add(countOrderNumByStatus(indentList, 0));
            } else {
                orderNumList.add(0L);
                orderAmountList.add(BigDecimal.ZERO);

                waitPayOrderNumList.add(0L);
                pendingOrderNumList.add(0L);
                underwayOrderNumList.add(0L);
                completedOrderNumList.add(0L);
                cancelOrderNumList.add(0L);
            }
        }

        OrderLineChartStatisticsVO vo = new OrderLineChartStatisticsVO();
        vo.setOrderNumList(orderNumList);
        vo.setOrderAmountList(orderAmountList);
        vo.setWaitPayOrderNumList(waitPayOrderNumList);
        vo.setPendingOrderNumList(pendingOrderNumList);
        vo.setUnderwayOrderNumList(underwayOrderNumList);
        vo.setCompletedOrderNumList(completedOrderNumList);
        vo.setCancelOrderNumList(cancelOrderNumList);
        vo.setDateList(dateList);
        return Result.success().put("data", vo);
    }

    @Override
    public Result userLineChartStatistics(ChartStatisticsBO chartStatisticsBO) {
        // 日期列表
        LocalDate startDate = LocalDate.parse(chartStatisticsBO.getStartTime(), DateUtil.DATE_FORMATTER);
        LocalDate endDate = LocalDate.parse(chartStatisticsBO.getEndTime(), DateUtil.DATE_FORMATTER);
        List<String> dateList = DateUtil.getDatesBetween(startDate, endDate);

        // 用户列表
        List<UserEntity> userList = userDao.selectList(new LambdaQueryWrapper<UserEntity>()
                .between(UserEntity::getCreateTime, LocalDateTime.of(startDate, LocalTime.MIN), LocalDateTime.of(endDate, LocalTime.MAX))
        );
        Map<String, List<UserEntity>> userDateMap = userList.stream().collect(Collectors.groupingBy(item -> DateUtil.formatToDate(item.getCreateTime())));

        // 医生列表
        List<UserCertification> userCertificationList = userCertificationDao.selectList(new LambdaQueryWrapper<UserCertification>()
                .eq(UserCertification::getStatus, 1)
                .between(UserCertification::getExamineTime, LocalDateTime.of(startDate, LocalTime.MIN), LocalDateTime.of(endDate, LocalTime.MAX))
        );
        Map<String, List<UserCertification>> userCertificationDateMap = userCertificationList.stream().collect(Collectors.groupingBy(item -> DateUtil.formatToDate(item.getExamineTime())));

        // 新增用户数列表
        List<Long> userNumList = new ArrayList<>();

        // 新增医生数列表
        List<Long> doctorNumList = new ArrayList<>();

        for (String currDate : dateList) {
            if (userDateMap.containsKey(currDate)) {
                List<UserEntity> currDateUserList = userDateMap.get(currDate);
                userNumList.add((long) currDateUserList.size());
            } else {
                userNumList.add(0L);
            }

            if (userCertificationDateMap.containsKey(currDate)) {
                List<UserCertification> currDateUserCertificationList = userCertificationDateMap.get(currDate);
                doctorNumList.add((long) currDateUserCertificationList.size());
            } else {
                doctorNumList.add(0L);
            }
        }

        UserLineChartStatisticsVO vo = new UserLineChartStatisticsVO();
        vo.setUserNumList(userNumList);
        vo.setDoctorNumList(doctorNumList);
        vo.setDateList(dateList);

        return Result.success().put("data", vo);
    }

    /**
     * 获取起始时间和结束时间
     * @param statisticsType 统计类型
     * @return
     */
    private StartAndEndDateAo getStartAndEndDate(Integer statisticsType) {
        LocalDate endDate = LocalDate.now();
        LocalDate startDate = null;

        // 周
        if (4 == statisticsType) {
            startDate = endDate.minusDays(6);
        }

        // 月
        if (2 == statisticsType) {
            startDate = endDate.minusDays(29);
        }

        StartAndEndDateAo ao = new StartAndEndDateAo();
        ao.setStartDate(startDate);
        ao.setEndDate(endDate);
        return ao;
    }

    /**
     * 根据状态统计订单金额
     * @param indentList 订单列表
     * @param status 订单状态 0待支付 1待接单 2问诊中 3已完成 4已取消
     * @return 订单金额
     */
    private BigDecimal sumOrderAmountByStatus(List<Indent> indentList, int status) {
        return indentList.stream()
                .filter(item -> status == item.getIndentStatus())
                .map(Indent::getIndentMoney)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    /**
     * 根据状态统计订单数量
     * @param indentList 订单列表
     * @param status 订单状态 0待支付 1待接单 2问诊中 3已完成 4已取消
     * @return 订单数量
     */
    private long countOrderNumByStatus(List<Indent> indentList, int status) {
        return indentList.stream()
                .filter(item -> status == item.getIndentStatus())
                .count();
    }

    private UserStatisticsVO.RechargeVO rechargeCount() {
        List<UserMoneyDetails> userMoneyDetailsList = userMoneyDetailsDao.selectList(new LambdaQueryWrapper<UserMoneyDetails>()
                .eq(UserMoneyDetails::getType, 1)
                .eq(UserMoneyDetails::getClassify, 1)
        );

        // 总充值金额
        BigDecimal allAmount = userMoneyDetailsList.stream()
                .map(UserMoneyDetails::getMoney)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        // 本日充值金额
        BigDecimal todayAmount = userMoneyDetailsList.stream()
                .filter(item -> DateUtil.parse(item.getCreateTime()).isAfter(DateUtil.startOfToday()))
                .map(UserMoneyDetails::getMoney)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        // 本月充值金额
        BigDecimal monthAmount = userMoneyDetailsList.stream()
                .filter(item -> DateUtil.parse(item.getCreateTime()).isAfter(DateUtil.firstDayOfMonth()))
                .map(UserMoneyDetails::getMoney)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        // 本年充值金额
        BigDecimal yearAmount = userMoneyDetailsList.stream()
                .filter(item -> DateUtil.parse(item.getCreateTime()).isAfter(DateUtil.firstDayOfYear()))
                .map(UserMoneyDetails::getMoney)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        UserStatisticsVO.RechargeVO rechargeVO = new UserStatisticsVO.RechargeVO();
        rechargeVO.setAllAmount(allAmount);
        rechargeVO.setTodayAmount(todayAmount);
        rechargeVO.setMonthAmount(monthAmount);
        rechargeVO.setYearAmount(yearAmount);

        return rechargeVO;
    }

    private UserStatisticsVO.UserNumVO userNumCount() {
        // 总用户数
        List<UserEntity> userList = userDao.selectList(new QueryWrapper<>());

        // 本日新增用户数
        long todayIncrNumCount = userList.stream()
                .filter(item -> item.getCreateTime().isAfter(DateUtil.startOfToday()))
                .count();

        // 本月新增用户数
        long monthIncrNumCount = userList.stream()
                .filter(item -> item.getCreateTime().isAfter(DateUtil.firstDayOfMonth()))
                .count();

        // 本年新增用户数
        long yearIncrNumCount = userList.stream()
                .filter(item -> item.getCreateTime().isAfter(DateUtil.firstDayOfYear()))
                .count();

        UserStatisticsVO.UserNumVO userNumVO = new UserStatisticsVO.UserNumVO();
        userNumVO.setAllNum((long) userList.size());
        userNumVO.setTodayIncrNum(todayIncrNumCount);
        userNumVO.setMonthIncrNum(monthIncrNumCount);
        userNumVO.setYearIncrNum(yearIncrNumCount);

        return userNumVO;
    }

    private CompletableFuture<Integer> getCouponNum(Long userId) {
        return CompletableFuture.supplyAsync(() ->
                tbCouponUserDao.selectCount(new LambdaQueryWrapper<TbCouponUser>()
                        .eq(TbCouponUser::getUserId, userId)
                        .eq(TbCouponUser::getStatus, 0)
                ));
    }

    private CompletableFuture<Integer> getConsultNum(Long userId) {
        return CompletableFuture.supplyAsync(() ->
                indentDao.selectCount(new LambdaQueryWrapper<Indent>()
                        .eq(Indent::getUserId, userId)
                        .eq(Indent::getIndentStatus, 2)
                ));
    }

    private CompletableFuture<Integer> getFollowNum(Long userId) {
        return CompletableFuture.supplyAsync(() ->
                followDao.selectCount(new LambdaQueryWrapper<Follow>().eq(Follow::getUserId, userId))
        );
    }
}
