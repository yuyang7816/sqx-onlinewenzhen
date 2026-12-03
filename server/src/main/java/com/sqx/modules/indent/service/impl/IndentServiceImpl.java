package com.sqx.modules.indent.service.impl;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.common.exception.SqxException;
import com.sqx.common.utils.DateUtils;
import com.sqx.common.utils.Result;
import com.sqx.modules.app.dao.UserMoneyDao;
import com.sqx.modules.app.entity.UserEntity;
import com.sqx.modules.app.entity.UserMoneyDetails;
import com.sqx.modules.app.service.UserMoneyDetailsService;
import com.sqx.modules.app.service.UserMoneyService;
import com.sqx.modules.app.service.UserService;
import com.sqx.modules.bindingPhone.service.IBindingPhoneService;
import com.sqx.modules.chat.dao.ChatConversationDao;
import com.sqx.modules.chat.entity.ChatConversation;
import com.sqx.modules.common.entity.CommonInfo;
import com.sqx.modules.common.service.CommonInfoService;
import com.sqx.modules.department.entity.Department;
import com.sqx.modules.department.service.DepartmentService;
import com.sqx.modules.doctorMoney.entity.DoctorMoney;
import com.sqx.modules.doctorMoney.service.IDoctorMoneyService;
import com.sqx.modules.evaluate.dao.SysEvaluateDao;
import com.sqx.modules.evaluate.entity.SysEvaluate;
import com.sqx.modules.evaluate.service.SysEvaluateService;
import com.sqx.modules.follow.entity.Follow;
import com.sqx.modules.follow.service.IFollowService;
import com.sqx.modules.hospital.service.HospitalService;
import com.sqx.modules.indent.dao.IndentDao;
import com.sqx.modules.indent.entity.Indent;
import com.sqx.modules.indent.service.IIndentService;
import com.sqx.modules.indent.vo.IndentVo;
import com.sqx.modules.pay.controller.app.AliPayController;
import com.sqx.modules.pay.service.WxService;
import com.sqx.modules.prescription.entity.Prescription;
import com.sqx.modules.prescription.mapper.PrescriptionMapper;
import com.sqx.modules.serviceType.entity.ServiceType;
import com.sqx.modules.serviceType.service.ServiceTypeService;
import com.sqx.modules.suffererInfo.dao.SuffererInfoDao;
import com.sqx.modules.suffererInfo.entity.SuffererInfo;
import com.sqx.modules.tbCoupon.entity.TbCouponUser;
import com.sqx.modules.tbCoupon.service.TbCouponUserService;
import com.sqx.modules.userCertification.dao.UserCertificationDao;
import com.sqx.modules.userCertification.entity.UserCertification;
import com.sqx.modules.userCertification.service.IUserCertificationService;
import com.sqx.modules.utils.DateUtil;
import com.sqx.modules.vipDetails.dao.VipDetailsDao;
import com.sqx.modules.vipDetails.entity.VipDetails;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/**
 * 订单表 服务实现类
 *
 * @author wuChang
 * @since 2023-09-12
 */
@Slf4j
@Service
public class IndentServiceImpl extends ServiceImpl<IndentDao, Indent> implements IIndentService {
    @Autowired
    private TbCouponUserService couponUserService;
    @Autowired
    private UserService userService;
    @Autowired
    private IUserCertificationService certificationService;
    @Autowired
    private UserMoneyDetailsService moneyDetailsService;
    @Autowired
    private HospitalService hospitalService;
    @Autowired
    private DepartmentService departmentService;
    @Autowired
    private CommonInfoService commonInfoService;
    @Autowired
    private UserMoneyService userMoneyService;
    @Autowired
    private WxService wxService;
    @Autowired
    private AliPayController aliPayController;
    @Autowired
    private IBindingPhoneService bindingPhoneService;
    @Autowired
    private IDoctorMoneyService doctorMoneyService;
    @Autowired
    private SysEvaluateService evaluateService;
    @Autowired
    private IFollowService followService;
    @Autowired
    private SuffererInfoDao suffererInfoDao;
    @Autowired
    private VipDetailsDao vipDetailsDao;
    @Autowired
    private SysEvaluateDao sysEvaluateDao;
    @Autowired
    private UserCertificationDao userCertificationDao;
    @Autowired
    private ChatConversationDao chatConversationDao;
    @Autowired
    private PrescriptionMapper prescriptionMapper;
    @Autowired
    private UserMoneyDao userMoneyDao;
    @Autowired
    private ServiceTypeService serviceTypeService;

    private final ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock(true);


    @Override
    public Result saveIndent(Indent indent) {

        UserEntity userEntity = userService.getById(indent.getUserId());
        UserCertification certification = certificationService.getOne(new QueryWrapper<UserCertification>().eq("user_id", indent.getRiderUserId()));
        //检测是否能下单
        Result result = checkDoctor(indent);
        if (!result.get("code").equals(0)) {
            return Result.error(result.get("msg").toString());
        }
        //初始化
        indent.setDiscountMoney(BigDecimal.ZERO);
        indent.setIndentMoney(BigDecimal.ZERO);
        indent.setCouponMoney(BigDecimal.ZERO);
        indent.setCreateTime(LocalDateTime.now());
        indent.setIsPay(0);
        indent.setIndentStatus(0);
        indent.setIndentNumber(generateOrder());
        indent.setHospitalId(certification.getHospitalId());
        indent.setIsVip(0);
        indent.setDepartmentId(certification.getDepartmentId());
        DoctorMoney doctorMoney = doctorMoneyService.getById(indent.getServiceId());
        if (doctorMoney == null) {
            return Result.error("所选价格不存在,请刷新后重试!");
        }
        indent.setBaseMoney(doctorMoney.getMoney());
        BigDecimal discountMoney = BigDecimal.ZERO;
        //如果是会员订单
        if (userEntity.getIsVip() == 1 || 1 == indent.getOpenVip()) {
            indent.setIsVip(1);
            CommonInfo vipRate = commonInfoService.findOne(350);
            //减免金额
            discountMoney = indent.getBaseMoney().multiply(BigDecimal.ONE.subtract(new BigDecimal(vipRate.getValue())));

        }
        indent.setDiscountMoney(discountMoney);
        indent.setIndentMoney(indent.getBaseMoney().subtract(discountMoney));

        //图文问诊有效时长
        ServiceType serviceType = serviceTypeService.getById(doctorMoney.getServiceType());
        if (Objects.isNull(serviceType)) {
            throw new SqxException("服务类型不存在");
        }

        indent.setEffectiveTime(serviceType.getDefaultMinute());

//        if (indent.getIndentType() == 1) {
//            ServiceType serviceType = serviceTypeService.getById(indent.getServiceId());
//            if (Objects.isNull(serviceType)) {
//                throw new SqxException("服务类型不存在");
//            }
//
////            CommonInfo imageTextCount = commonInfoService.findOne(348);
//            indent.setEffectiveTime(serviceType.getDefaultMinute());
//            //电话咨询有效时长
//        } else if (indent.getIndentType() == 2 || 3 == indent.getIndentType() || 4 == indent.getIndentType()) {
//            CommonInfo phoneCount = commonInfoService.findOne(349);
//            indent.setEffectiveTime(Integer.valueOf(phoneCount.getValue()));
//        } else {
//            return Result.error("参数错误");
//        }
        indent.setConnectCount(doctorMoney.getMinute());
        indent.setResidueCount(indent.getConnectCount());
        //优惠券判断
        if (indent.getCouponId() != null) {
            TbCouponUser tbCouponUser = couponUserService.getById(indent.getCouponId());
            if (tbCouponUser == null) {
                return Result.error("你未持有当前优惠券");
            }
            if (tbCouponUser.getStatus() == 1) {
                return Result.error("当前优惠券已使用");
            }
            if (tbCouponUser.getStatus() == 2) {
                return Result.error("当前优惠券已失效");
            }
            //如果订单金额大于优惠券最小订单金额
            if (indent.getBaseMoney().compareTo(tbCouponUser.getMinMoney()) >= 0) {
                indent.setCouponMoney(tbCouponUser.getMoney());
                tbCouponUser.setStatus(1);
                tbCouponUser.setEmployTime(new Date());
                couponUserService.updateById(tbCouponUser);
            } else {
                return Result.error("订单金额不满足最低满减金额");
            }
        }


        BigDecimal indentMoney = indent.getBaseMoney().subtract(indent.getDiscountMoney()).subtract(indent.getCouponMoney());
        if (indentMoney.compareTo(BigDecimal.ZERO) <= 0) {
            indentMoney = new BigDecimal("0.01");
        }

        if (1 == indent.getOpenVip()) {
            VipDetails vipDetails = vipDetailsDao.selectById(indent.getVipId());
            if (Objects.isNull(vipDetails)) {
                throw new SqxException("会员参数有误");
            }

            indentMoney = indentMoney.add(vipDetails.getMoney());
        }

        indent.setIndentMoney(indentMoney);
        UserEntity riderUser = userService.getById(indent.getRiderUserId());
        indent.setRiderMoney(indent.getIndentMoney().multiply(riderUser.getRate()).setScale(2, RoundingMode.HALF_UP));

        // 平台金额
        BigDecimal platformMoney = indentMoney.subtract(indent.getRiderMoney());

        //写入上级
        updateIndentRateMoney(indent, indent.getUserId(), platformMoney);

        baseMapper.insert(indent);
        return Result.success().put("data", indent);
    }

    @Override
    public Result indentCallback(Long indentId, BigDecimal indentMoney, int classify) {
        indentMoney = indentMoney.setScale(2, BigDecimal.ROUND_HALF_UP);
        Indent indent = baseMapper.selectById(indentId);
        indent.setIndentStatus(1);
        indent.setIsPay(1);
        indent.setPayTime(LocalDateTime.now());
        // 本单是否开会员
        if (1 == indent.getOpenVip()) {
            UpdateWrapper<UserEntity> updateWrapper = new UpdateWrapper<>();
            updateWrapper.lambda()
                    .eq(UserEntity::getUserId,indent.getUserId())
                    .set(UserEntity::getIsVip, 1);
            UserEntity userEntity = userService.getById(indent.getUserId());
            if (Objects.isNull(userEntity)) {
                throw new SqxException("用户信息不存在");
            }

            VipDetails vipDetails = vipDetailsDao.selectById(indent.getVipId());
            if (Objects.isNull(vipDetails)) {
                throw new SqxException("会员信息不存在");
            }

            if (1 == userEntity.getIsVip() && userEntity.getVipExpireTime().isAfter(LocalDateTime.now())) {
                // 如果用户已经是会员，续费
                updateWrapper.lambda().set(UserEntity::getVipExpireTime, userEntity.getVipExpireTime().plusMonths(vipDetails.getVipMonthCount()));
            } else {
                updateWrapper.lambda().set(UserEntity::getVipExpireTime, LocalDateTime.now().plusMonths(vipDetails.getVipMonthCount()));
            }

            userService.update(new UserEntity(), updateWrapper);
        }

        String title;
        if (classify == 0) {
            indent.setPayWay(0);
            title = "余额";
        } else if (classify == 1 | classify == 2 | classify == 3) {
            indent.setPayWay(1);
            title = "微信";
        } else {
            indent.setPayWay(2);
            title = "支付宝";
        }
        baseMapper.updateById(indent);

        UserMoneyDetails userMoneyDetails = new UserMoneyDetails();
        userMoneyDetails.setMoney(indentMoney);
        userMoneyDetails.setUserType(1);
        userMoneyDetails.setUserId(indent.getUserId());
        userMoneyDetails.setTitle("支付订单号:" + indent.getIndentNumber());
        userMoneyDetails.setClassify(2);
        userMoneyDetails.setType(2);
        userMoneyDetails.setContent(title + "支付订单号" + indent.getIndentNumber() + "成功,支付金额" + indentMoney + "元");
        userMoneyDetails.setCreateTime(DateUtils.format(new Date()));
        return moneyDetailsService.save(userMoneyDetails) ? Result.success() : Result.error();
    }

    @Override
    public IPage<IndentVo> getMyIndentList(Integer page, Integer limit, Long userId, Integer indentStatus, Long suffererInfoId) {
        Page<IndentVo> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
            pages.setSize(-1);
        }

        IPage<IndentVo> myIndentList = baseMapper.getMyIndentList(pages, userId, indentStatus, suffererInfoId);
        for (IndentVo vo : myIndentList.getRecords()) {
            if (Objects.nonNull(vo.getSuffererInfoId())) {
                SuffererInfo suffererInfo = suffererInfoDao.selectById(vo.getSuffererInfoId());
                if (Objects.isNull(suffererInfo)) {
                    continue;
                }

                vo.setSuffererInfo(suffererInfo);
            }

            // 是否已开处方
            Integer count = prescriptionMapper.selectCount(new LambdaQueryWrapper<Prescription>().eq(Prescription::getIndentId, vo.getIndentId()));
            vo.setPrescriptionFlag(0 < count);
        }

        return myIndentList;
    }

    @Override
    public List<Indent> getFinishOrder() {
        return baseMapper.getFinishOrder();

    }

    @Override
    public Result cancelIndent(Long userId, Long indentId) {
        reentrantReadWriteLock.writeLock().lock();
        try {
            return cancelTransactIndent(userId, indentId);
        } catch (Exception e) {
            e.printStackTrace();
            log.error("修改订单异常：" + e.getMessage(), e);
        } finally {
            reentrantReadWriteLock.writeLock().unlock();
        }
        return Result.error("系统繁忙，请稍后再试！");
    }

    @Override
    public Result finishIndent(Long userId, Long indentId, Boolean auto) {
        reentrantReadWriteLock.writeLock().lock();
        try {
            return finishTransactionalIndent(userId, indentId, auto);
        } catch (Exception e) {
            e.printStackTrace();
            log.error("修改订单异常：" + e.getMessage(), e);
        } finally {
            reentrantReadWriteLock.writeLock().unlock();
        }
        return Result.error("系统繁忙，请稍后再试！");
    }

    @Override
    public Result startIndent(Long userId, Long indentId) {
        Indent indent = baseMapper.selectById(indentId);
        if (indent == null) {
            return Result.error("订单不存在");
        }
        if (indent.getIndentStatus() != 1) {
            return Result.error("订单状态已变更,请刷新后重试");
        }
        if (!indent.getRiderUserId().equals(userId)) {
            return Result.error("您无权操作当前订单");
        }
        indent.setIndentStatus(2);
        return Result.upStatus(baseMapper.updateById(indent));

    }

    @Override
    public IPage<Indent> getPatientList(Integer page, Integer limit, Long userId) {
        Page<Indent> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
            pages.setSize(-1);
        }

        IPage<Indent> indentPage = baseMapper.selectPage(pages, new QueryWrapper<Indent>().eq("rider_user_id", userId).in("indent_status", 1, 2, 3).groupBy("sufferer_info_id"));
        for (Indent indent : indentPage.getRecords()) {
            // 用户信息
            UserEntity userEntity = userService.getById(indent.getUserId());
            indent.setUserInfo(userEntity);

            // 患者信息
            SuffererInfo suffererInfo = suffererInfoDao.selectById(indent.getSuffererInfoId());
            indent.setSuffererInfo(suffererInfo);

            // 评价
            SysEvaluate evaluate = getEvaluateByIndentNumber(indent.getIndentNumber());
            indent.setEvaluate(evaluate);
        }

        return indentPage;
    }

    /**
     * 获取订单评价等级
     * @param indentNumber
     * @return
     */
    private SysEvaluate getEvaluateByIndentNumber(String indentNumber) {
        SysEvaluate sysEvaluate = sysEvaluateDao.selectOne(new LambdaUpdateWrapper<SysEvaluate>()
                .eq(SysEvaluate::getIndentNumber, indentNumber)
        );

        return sysEvaluate;
    }

    @Override
    public List<HashMap<String, Object>> getHopeInfo(Long riderUserId) {
        ArrayList<HashMap<String, Object>> arrayList = new ArrayList<>();
        HashMap<String, Object> nowData = baseMapper.getDateIndentCount(LocalDateTime.now(), riderUserId);
        HashMap<String, Object> tomorrowData = baseMapper.getDateIndentCount(LocalDateTime.now().plusDays(1), riderUserId);
        HashMap<String, Object> acquiredData = baseMapper.getDateIndentCount(LocalDateTime.now().plusDays(2), riderUserId);
        arrayList.add(nowData);
        arrayList.add(tomorrowData);
        arrayList.add(acquiredData);
        return arrayList;
    }

    @Override
    public HashMap<String, Object> getHopeTips(Long riderUserId) {
        HashMap<String, Object> hashMap = new HashMap<>();
        HashMap<String, Object> nowData = baseMapper.getDateIndentCount(LocalDateTime.now(), riderUserId);
        //获取预约时间最近的订单
        Indent indent = baseMapper.getHopeDate(riderUserId);
        if (indent != null) {
            DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            DoctorMoney doctorMoney = doctorMoneyService.getById(indent.getServiceId());
            //今日预约数
            hashMap.put("hopeCount", nowData.get("num"));
            //预约时间
            hashMap.put("hopeTime", indent.getHopeDateTime().format(fmt));
            //订单类型 1图文 2电话
            hashMap.put("indentType", indent.getIndentType());
            //时长(分钟)|次数
            hashMap.put("minute", doctorMoney.getMinute());
            //下单人姓名
            hashMap.put("realName", indent.getRealName());
        }
        return hashMap;
    }

    @Override
    public IPage<Indent> getTodayIndent(Integer page, Integer limit, Long riderUserId) {
        Page<Indent> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
            pages.setSize(-1);
        }

        IPage<Indent> todayIndent = baseMapper.getTodayIndent(pages, riderUserId);
        if (CollectionUtils.isNotEmpty(todayIndent.getRecords())) {
            for (Indent indent : todayIndent.getRecords()) {
                // 患者信息
                SuffererInfo suffererInfo = suffererInfoDao.selectById(indent.getSuffererInfoId());
                indent.setSuffererInfo(suffererInfo);

                // 用户信息
                UserEntity userEntity = userService.getById(indent.getUserId());
                indent.setUserInfo(userEntity);
            }
        }

        return todayIndent;
    }

    @Override
    public HashMap<String, Object> getTodayIndentCount(Long riderUserId) {
        HashMap<String, Object> hashMap = new HashMap<>();
        int waitCount = baseMapper.getTodayCount(riderUserId, 1);
        int progress = baseMapper.getTodayCount(riderUserId, 2);
        int complete = baseMapper.getTodayCount(riderUserId, 3);
        hashMap.put("waitCount", waitCount);
        hashMap.put("progress", progress);
        hashMap.put("complete", complete);

        return hashMap;


    }

    @Override
    public HashMap<String, Object> getMyStatistics(Long riderUserId) {
        HashMap<String, Object> hashMap = new HashMap<>();
        int patientCount = baseMapper.selectCount(new QueryWrapper<Indent>().select("DISTINCT sufferer_info_id").eq("rider_user_id", riderUserId).in("indent_status", 1, 2, 3));
        int evaluateCount = evaluateService.count(new QueryWrapper<SysEvaluate>().eq("rider_user_id", riderUserId));
        int followCount = followService.count(new QueryWrapper<Follow>().eq("by_user_id", riderUserId));
        hashMap.put("patientCount", patientCount);
        hashMap.put("evaluateCount", evaluateCount);
        hashMap.put("followCount", followCount);
        return hashMap;


    }

    @Override
    public HashMap<String, Object> yesterdayData(Long userId) {

        HashMap<String, Object> hashMap = new HashMap<>();
        int goodCount = evaluateService.evaluateCount(userId, LocalDateTime.now().plusDays(-1), 1);
        int badCount = evaluateService.evaluateCount(userId, LocalDateTime.now().plusDays(-1), 2);
        BigDecimal money = moneyDetailsService.getIncome(userId, LocalDateTime.now().plusDays(-1));

        hashMap.put("goodCount", goodCount);
        hashMap.put("badCount", badCount);
        hashMap.put("money", money);

        return hashMap;


    }

    @Override
    public Boolean updateHopeDateTime(Long userId, Long indentId, String hopeDateTime) {
        Indent indent = this.getById(indentId);
        if (Objects.isNull(indent)) {
            throw new SqxException("订单信息不存在");
        }

        // 只有待接单时才能修改预约时间
        if (1 != indent.getIndentStatus()) {
            throw new SqxException("当前状态不能修改预约时间");
        }

        if (LocalDateTime.now().isAfter(DateUtil.parse(hopeDateTime))) {
            throw new SqxException("预约时间不能早于当前时间");
        }

        boolean update = this.update(new Indent(), new LambdaUpdateWrapper<Indent>()
                .eq(Indent::getIndentId, indentId)
                .set(Indent::getHopeDateTime, hopeDateTime)
        );

        return update;
    }

    @Override
    public Result getAdminTakeIndentList(Integer page, Integer limit, Long userId) {
        Page<Indent> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
            pages.setSize(-1);
        }

        QueryWrapper<Indent> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Indent::getRiderUserId, userId);
        IPage<Indent> indentIPage = this.page(pages, queryWrapper);

        return Result.success().put("data", indentIPage);
    }


    @Transactional
    public Result finishTransactionalIndent(Long userId, Long indentId, Boolean auto) {
        Indent indent = baseMapper.selectById(indentId);
        if (userId != null && !indent.getUserId().equals(userId) && !indent.getRiderUserId().equals(userId)) {
            return Result.error("您无权操作");
        }
        if (indent.getIndentStatus() != 2) {
            return Result.error("订单状态已变更,请刷新后重试");
        }

        // 只有图文的需要自动结束
        if (auto) {
            if (Objects.isNull(indent.getServiceId())) {
                log.error("订单服务不存在, 订单id: {}", indent.getIndentId());
                return Result.error();
            }

            DoctorMoney doctorMoney = doctorMoneyService.getById(indent.getServiceId());
            if (Objects.isNull(doctorMoney)) {
                log.error("医生服务不存在: 订单id: {}", indent.getIndentId());
                return Result.error();
            }

            if (!doctorMoney.getTitle().contains("图文")) {
                log.error("{}不自动完成", doctorMoney.getTitle());
                return Result.error();
            }
        }

        indent.setIndentStatus(3);
        //发送分成到钱包
        setCommission(indent, 1);

        BigDecimal platformMoney = indent.getIndentMoney().subtract(indent.getRiderMoney());
        if (indent.getUserScaleMoney() != null) {
            platformMoney = platformMoney.subtract(indent.getUserScaleMoney());
        }
        if (indent.getUserTwoMoney() != null) {
            platformMoney = platformMoney.subtract(indent.getUserTwoMoney());
        }
        indent.setPlatformMoney(platformMoney);

        UserEntity riderUser = userService.getById(indent.getRiderUserId());
        BigDecimal balance = riderUser.getBalance().add(indent.getRiderMoney());
        baseMapper.updateRiderBalance(balance, indent.getRiderUserId());

        // 加钱到医生钱包
        userMoneyDao.incr(indent.getRiderUserId(), balance);

        //将接单明细添加到钱包明细表里
        UserMoneyDetails userMoneyDetails = new UserMoneyDetails();
        userMoneyDetails.setMoney(indent.getRiderMoney());
        userMoneyDetails.setUserId(indent.getRiderUserId());
        userMoneyDetails.setUserType(2);
        userMoneyDetails.setTitle("完成订单号:" + indent.getIndentNumber() + ",收入" + indent.getRiderMoney());
        userMoneyDetails.setContent("付款金额:" + indent.getIndentMoney() + "元,本单收入:" + indent.getRiderMoney() + "元,平台服务费" + platformMoney + "元");
        userMoneyDetails.setClassify(2);
        userMoneyDetails.setType(1);
        userMoneyDetails.setRelationId(indentId);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        userMoneyDetails.setCreateTime(simpleDateFormat.format(new Date()));
        moneyDetailsService.save(userMoneyDetails);
        //解绑虚拟手机
//        bindingPhoneService.unbindPhone(indentId);

        // 修改聊天室状态
        chatConversationDao.update(new ChatConversation(), new LambdaUpdateWrapper<ChatConversation>()
                .eq(ChatConversation::getChatConversationId, indentId)
                .set(ChatConversation::getStatus, 2)
        );

        return Result.upStatus(baseMapper.updateById(indent));
    }

    /**
     * 计算用户上级收益
     *
     * @param indent   订单
     * @param classify 1订单分成 2订单退款
     */
    @Override
    public void setCommission(Indent indent, Integer classify) {
        //计算用户上级收益
        UserEntity userParent = userService.getOne(new QueryWrapper<UserEntity>().eq("user_id", indent.getUserScaleUserId()));
        if (userParent != null) {
            this.setIndentMoneyDetails(userParent, indent, indent.getUserScaleMoney(), 1, classify);
            UserEntity userParentParent = userService.getOne(new QueryWrapper<UserEntity>().eq("user_id", indent.getUserTwoUserId()));
            if (userParentParent != null) {
                this.setIndentMoneyDetails(userParentParent, indent, indent.getUserTwoMoney(), 2, classify);
            }
        }
    }

    /**
     * @param userEntity 用户id
     * @param indent     订单
     * @param type       1一级用户 2二级用户 3一级师傅 4二级师傅
     * @param classify   1订单分成 2订单退款
     */
    private void setIndentMoneyDetails(UserEntity userEntity, Indent indent, BigDecimal money, Integer type, Integer classify) {
        String title;
        //增加余额
        BigDecimal moneyDetails;
        if (classify == 1) {
            moneyDetails = userEntity.getBalance().add(money);
            title = "分成";
        } else {
            moneyDetails = userEntity.getBalance().subtract(money);
            title = "退款";
        }
        baseMapper.updateRiderBalance(moneyDetails, userEntity.getUserId());
        //添加用户邀请人钱包详情
        UserMoneyDetails userMoneyDetails = new UserMoneyDetails();
        userMoneyDetails.setUserId(userEntity.getUserId());
        userMoneyDetails.setUserType(1);
        if (type == 1) {
            userMoneyDetails.setTitle("一级用户订单" + title);
            userMoneyDetails.setMoney(indent.getUserScaleMoney());
            userMoneyDetails.setContent("订单号:" + indent.getIndentNumber() + ",订单总价:" + indent.getIndentMoney() + "," + title + "金额:" + indent.getUserScaleMoney());
            userMoneyDetails.setUserLevel(1);

            userMoneyDetails.setRelationId(indent.getUserId());
        } else if (type == 2) {
            userMoneyDetails.setTitle("二级用户订单" + title);
            userMoneyDetails.setMoney(indent.getUserTwoMoney());
            userMoneyDetails.setContent("订单号:" + indent.getIndentNumber() + ",订单总价:" + indent.getIndentMoney() + "," + title + "金额:" + indent.getUserTwoMoney());
            userMoneyDetails.setRelationId(indent.getUserId());
            userMoneyDetails.setUserLevel(2);
        }
        userMoneyDetails.setType(1);
        userMoneyDetails.setCreateTime(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
        userMoneyDetails.setClassify(3);
        //app端用户消息推送
        userService.pushToSingle("订单分成", "订单号:" + indent.getIndentNumber() + ",订单总价:" + indent.getIndentMoney() + "," + title + "金额:" + indent.getUserScaleMoney(), userEntity.getClientid());
        moneyDetailsService.save(userMoneyDetails);
    }

    /**
     * 添加上级佣金比例
     *
     * @param indent 订单
     * @param userId 以谁为下级就是谁的userId
     * @param money 金额
     */
    public void updateIndentRateMoney(Indent indent, Long userId, BigDecimal money) {
        log.info("订单编号： {}, 用户id： {}", indent.getIndentNumber(), userId);
        UserEntity userEntity = userService.getById(userId);
        if (Objects.isNull(userEntity)) {
            throw new SqxException("用户信息不存在");
        }

        //一级抽佣金额
        BigDecimal userScaleMoney;
        //二级抽佣金额
        BigDecimal userScaleTwoMoney;
        //计算用户上级收益。
        UserEntity parentBuyerUser = userService.getOne(new QueryWrapper<UserEntity>().eq("invitation_code", userEntity.getInviterCode()));
        if (Objects.isNull(parentBuyerUser)) {
            log.error("上级用户不存在");
            return;
        }
        log.info("上级用户邀请码: {}, 上级用户: {}", parentBuyerUser.getInviterCode(), parentBuyerUser.getUserName());
        if (parentBuyerUser.getZhiRate() != null && parentBuyerUser.getZhiRate().compareTo(BigDecimal.ZERO) > 0) {
            userScaleMoney = money.multiply(parentBuyerUser.getZhiRate().setScale(2, RoundingMode.HALF_UP));
            log.info("上级用户佣金: {}", userScaleMoney);
            indent.setUserScaleMoney(userScaleMoney);
            indent.setUserScaleUserId(parentBuyerUser.getUserId());
        }
        //上上级收益
        UserEntity parentParentBuyerUser = userService.getOne(new QueryWrapper<UserEntity>().eq("invitation_code", parentBuyerUser.getInviterCode()));
        if (Objects.isNull(parentParentBuyerUser)) {
            log.error("上上级用户不存在");
            return;
        }
        log.info("上上级用户邀请码: {}, 上上级用户: {}", parentParentBuyerUser.getInviterCode(), parentParentBuyerUser.getUserName());
        if (parentParentBuyerUser.getFeiRate().compareTo(BigDecimal.ZERO) > 0) {
            userScaleTwoMoney = money.multiply(parentParentBuyerUser.getFeiRate().setScale(2, RoundingMode.HALF_UP));
            log.info("上上级用户佣金: {}", userScaleTwoMoney);
            indent.setUserTwoMoney(userScaleTwoMoney);
            indent.setUserTwoUserId(parentParentBuyerUser.getUserId());
        }
    }


    @Override
    public IndentVo getIndentInfo(Long indentId) {
        IndentVo vo = baseMapper.getIndentInfo(indentId);

        SuffererInfo suffererInfo = suffererInfoDao.selectById(vo.getSuffererInfoId());
        vo.setSuffererInfo(suffererInfo);

        UserEntity userEntity = userService.getById(vo.getUserId());
        vo.setUserInfo(userEntity);

        UserEntity doctorUserInfo = userService.getById(vo.getRiderUserId());
        vo.setShopState(doctorUserInfo.getShopState());
        vo.setFinalScore(doctorUserInfo.getFinalScore());

        // 医生头像
        UserCertification userCertification = userCertificationDao.selectOne(new LambdaQueryWrapper<UserCertification>()
                .eq(UserCertification::getUserId, vo.getRiderUserId())
                .eq(UserCertification::getStatus, 1)
        );
        vo.setRealAvatar(userCertification.getRealAvatar());

        // 医生接单量
        int serviceCount = this.count(new LambdaQueryWrapper<Indent>()
                .eq(Indent::getRiderUserId, vo.getRiderUserId())
                .in(Indent::getIndentStatus, 2, 3)
        );
        vo.setServiceCount(serviceCount);

        // 是否关注
        int followCount = followService.count(new LambdaQueryWrapper<Follow>()
                .eq(Follow::getUserId, vo.getUserId())
                .eq(Follow::getByUserId, vo.getRiderUserId())
        );
        vo.setFollow(0 < followCount);

        // 订单评价
        SysEvaluate sysEvaluate = sysEvaluateDao.selectOne(new LambdaQueryWrapper<SysEvaluate>()
                .eq(SysEvaluate::getIndentNumber, vo.getIndentNumber())
        );
        vo.setEvaluate(sysEvaluate);

        return vo;
    }

    @Override
    public IPage<IndentVo> getAdminIndentList(Integer page, Integer limit, String startTime, String endTime, IndentVo indentVo) {
        Page<IndentVo> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
            pages.setSize(-1);
        }
        return baseMapper.getAdminIndentList(pages, startTime, endTime, indentVo);
    }

    @Override
    public IPage<IndentVo> getRiderIndentList(Integer page, Integer limit, Long riderUserId, Long userId, Integer indentStatus) {

        Page<IndentVo> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
            pages.setSize(-1);
        }

        IPage<IndentVo> riderIndentIPage = baseMapper.getRiderIndentList(pages, riderUserId, userId, indentStatus);
        if (CollectionUtils.isNotEmpty(riderIndentIPage.getRecords())) {
            for (IndentVo vo : riderIndentIPage.getRecords()) {
                // 是否已开处方
                Integer count = prescriptionMapper.selectCount(new LambdaQueryWrapper<Prescription>().eq(Prescription::getIndentId, vo.getIndentId()));
                vo.setPrescriptionFlag(0 < count);
            }
        }

        return riderIndentIPage;
    }


    @Transactional
    public Result cancelTransactIndent(Long userId, Long indentId) {

        Indent indent = baseMapper.selectById(indentId);
        if (userId != null && !indent.getUserId().equals(userId) && !indent.getRiderUserId().equals(userId)) {
            return Result.error("您无权操作");
        }
        if (indent.getIndentStatus() != 0 && indent.getIndentStatus() != 1) {
            return Result.error("当前状态不能取消");
        }
        if (indent.getIsPay() == 1) {

            if (indent.getPayWay() == null || indent.getPayWay() == 0) {
                //退款
                userMoneyService.updateMoney(1, indent.getUserId(), indent.getIndentMoney());
            } else if (indent.getPayWay() == 1) {
                //微信
                boolean refund = wxService.refund(indent.getIndentNumber());
                if (!refund) {
                    return Result.error("退款失败，请联系客服处理！");
                }
            } else {
                //支付宝
                String data = aliPayController.alipayRefund(indent.getIndentNumber());
                if (StringUtils.isNotBlank(data)) {
                    log.error(data);
                    JSONObject jsonObject = JSON.parseObject(data);
                    JSONObject alipay_trade_refund_response = jsonObject.getJSONObject("alipay_trade_refund_response");
                    String code1 = alipay_trade_refund_response.getString("code");
                    if (!"10000".equals(code1)) {
                        return Result.error("退款失败！" + alipay_trade_refund_response.getString("sub_msg"));
                    }
                } else {
                    return Result.error("退款失败！");
                }
            }
            UserMoneyDetails userMoneyDetails = new UserMoneyDetails();
            userMoneyDetails.setUserId(indent.getUserId());
            userMoneyDetails.setTitle("订单退款：" + indent.getIndentNumber());
            userMoneyDetails.setContent("订单已原路退款：" + indent.getIndentMoney());
            userMoneyDetails.setType(1);
            userMoneyDetails.setUserType(1);
            userMoneyDetails.setClassify(2);
            userMoneyDetails.setUserId(indent.getUserId());
            userMoneyDetails.setMoney(indent.getIndentMoney());
            userMoneyDetails.setCreateTime(DateUtils.format(new Date()));
            moneyDetailsService.save(userMoneyDetails);
        }
        if (indent.getCouponId() != null) {
            TbCouponUser couponUser = couponUserService.getById(indent.getCouponId());
            couponUser.setStatus(0);
            couponUserService.updateById(couponUser);
        }
        indent.setIndentStatus(4);
        return Result.upStatus(baseMapper.updateById(indent));

    }

    /**
     * 检测是否能下单
     *
     * @param indent
     * @return
     */
    @Override
    public Result checkDoctor(Indent indent) {
        UserEntity userEntity = userService.getById(indent.getRiderUserId());
        if (userEntity == null) {
            return Result.error("所选医生不存在");
        }
        if (userEntity.getStatus() != 1) {
            return Result.error("当前医生已封禁");
        }
        if (userEntity.getShopState() != 1) {
            return Result.error("当前医生暂未上线");
        }
        UserCertification certification = certificationService.getOne(new QueryWrapper<UserCertification>().eq("user_id", indent.getRiderUserId()));

//        Hospital hospital = hospitalService.getById(certification.getHospitalId());
//        if (hospital == null || hospital.getIsEnable() != 1) {
//            return Result.error("当前医生所属医院不存在或未启用");
//        }
        Department department = departmentService.getById(certification.getDepartmentId());

        if (department == null || department.getIsEnable() != 1) {
            return Result.error("当前医生所属科室不存在或未启用");
        }
        DoctorMoney doctorMoney = doctorMoneyService.getById(indent.getServiceId());
        if (doctorMoney == null) {
            return Result.error("所选服务不存在");
        }

        // 图文不需要预约时间
        //if (1 != indent.getIndentType()) {
        //    LocalDate localDate = indent.getHopeDateTime().toLocalDate();
        //    LocalTime localTime = indent.getHopeDateTime().toLocalTime();
        //
        //    DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        //    //所选时间是否在医生自定义的时间选项以及过期和时间预约校验
        //    List<DoctorTime> timeList = doctorTimeService.getTimeList(indent.getRiderUserId(), localDate.format(fmt));
        //
        //    boolean result = false;
        //    for (DoctorTime doctorTime : timeList) {
        //        if (doctorTime.getOptionTime().compareTo(localTime) == 0) {
        //            if (doctorTime.getIsExpire() == 1) {
        //                return Result.error("当前时间已过期");
        //            }
        //            if (doctorTime.getIsMake() == 1) {
        //                return Result.error("当前时间已被预约");
        //            }
        //            result = true;
        //        }
        //    }
        //
        //    if (result) {
        //        return Result.success();
        //    } else {
        //        return Result.error("时间参数错误,请刷新后重试");
        //    }
        //}

        return Result.success();
    }

    public String generateOrder() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
        String format = sdf.format(new Date());
        Random random = new Random();
        int i = (int) ((Math.random() * 9 + 1) * 10000);
        return format + i;
    }

}
