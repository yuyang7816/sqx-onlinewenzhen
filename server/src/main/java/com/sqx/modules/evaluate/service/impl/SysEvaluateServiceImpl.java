package com.sqx.modules.evaluate.service.impl;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.common.exception.SqxException;
import com.sqx.common.utils.Result;
import com.sqx.modules.app.entity.UserEntity;
import com.sqx.modules.app.service.UserService;
import com.sqx.modules.evaluate.dao.SysEvaluateDao;
import com.sqx.modules.evaluate.entity.SysEvaluate;
import com.sqx.modules.evaluate.service.SysEvaluateService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.modules.hospital.entity.Hospital;
import com.sqx.modules.hospital.service.HospitalService;
import com.sqx.modules.indent.entity.Indent;
import com.sqx.modules.indent.service.IIndentService;
import com.sqx.modules.utils.SenInfoCheckUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author wuchang
 * @since 2022-11-10
 */
@Service
public class SysEvaluateServiceImpl extends ServiceImpl<SysEvaluateDao, SysEvaluate> implements SysEvaluateService {


    @Autowired
    UserService userService;
    @Autowired
    private IIndentService indentService;
    @Autowired
    private HospitalService hospitalService;

    @Override
    public Result addEvaluate(SysEvaluate evaluate) {
        if (!SenInfoCheckUtil.contentFilter(evaluate.getEvaluateMessage())) {
            return Result.error("文本存在违规信息，请检测后重新提交");
        }
        Indent indent = indentService.getOne(new QueryWrapper<Indent>().eq("indent_number", evaluate.getIndentNumber()));
        if (indent == null) {
            return Result.error("订单不存在");
        }
        Hospital hospital = hospitalService.getById(indent.getHospitalId());
        evaluate.setHospitalId(indent.getHospitalId());
        evaluate.setRiderUserId(indent.getRiderUserId());
        evaluate.setCreateTime(LocalDateTime.now());
        baseMapper.insert(evaluate);
        //更新接单人评分
        UserEntity userEntity = userService.getById(evaluate.getRiderUserId());
        if (userEntity == null) {
            return Result.error("当前用户不存在");
        }
        //医生总分数
        String totalScore = baseMapper.getTotalScore(userEntity.getUserId(), 1);
        //评论总条数
        Integer count = baseMapper.selectCount(new QueryWrapper<SysEvaluate>().eq("rider_user_id", userEntity.getUserId()));
        //更新医院好评率
        double goodRate = baseMapper.getHospitalGoodRate(evaluate.getHospitalId());
        hospital.setGoodRate(goodRate);
        hospitalService.updateById(hospital);
        userEntity.setFinalScore(new BigDecimal(totalScore).divide(new BigDecimal(count), 1, BigDecimal.ROUND_DOWN).toString());
        userService.updateById(userEntity);
        return Result.success();

    }

    @Override
    public IPage<SysEvaluate> getUserEvaluateList(Integer page, Integer limit, SysEvaluate evaluate) {
        Page<SysEvaluate> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
            pages.setSize(-1);
        }

        if (StringUtils.isNotBlank(evaluate.getSatisfactionFlagScreen())) {
            List<Integer> satisfactionFlagScreenList = Arrays.stream(evaluate.getSatisfactionFlagScreen().split(","))
                    .map(Integer::valueOf)
                    .collect(Collectors.toList());
            evaluate.setSatisfactionFlagScreenList(satisfactionFlagScreenList);
        }

        // 时间筛选
        if (StringUtils.isNotBlank(evaluate.getTimeScreen())) {
            String screenDateTime = getScreenDateTime(evaluate.getTimeScreen());
            evaluate.setScreenDateTime(screenDateTime);
        }

        return baseMapper.getUserEvaluateList(pages, evaluate);

    }

    private String getScreenDateTime(String timeScreen) {
        LocalDateTime screenDateTime;
        if ("week".equals(timeScreen)) {
            screenDateTime = LocalDateTime.now().minusDays(7);
        } else if ("month".equals(timeScreen)) {
            screenDateTime = LocalDateTime.now().minusDays(30);
        } else if ("threeMonth".equals(timeScreen)) {
            screenDateTime = LocalDateTime.now().minusDays(90);
        } else if ("halfYear".equals(timeScreen)) {
            screenDateTime = LocalDateTime.now().minusDays(180);
        } else if ("year".equals(timeScreen)) {
            screenDateTime = LocalDateTime.now().minusDays(365);
        } else {
            throw new SqxException("错误的时间筛选");
        }

        return LocalDateTimeUtil.formatNormal(screenDateTime);
    }

    @Override
    public Result deleteEvaluate(Long userId, Long evaluateId, Integer auth) {
        SysEvaluate sysEvaluate = baseMapper.selectById(evaluateId);
        if (auth != 1) {
            if (!userId.equals(sysEvaluate.getUserId())) {
                return Result.error("您无法操作当前评论");
            }
        }

        return Result.upStatus(baseMapper.deleteById(evaluateId));

    }

    @Override
    public int evaluateCount(Long userId, LocalDateTime dateTime,int type) {

            return baseMapper.evaluateCount(userId,dateTime,type);

    }
}
