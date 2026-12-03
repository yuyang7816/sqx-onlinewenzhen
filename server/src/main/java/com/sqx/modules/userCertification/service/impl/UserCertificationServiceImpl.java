package com.sqx.modules.userCertification.service.impl;

import cn.hutool.core.date.DateUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.common.utils.Result;
import com.sqx.modules.app.entity.UserEntity;
import com.sqx.modules.app.service.UserService;
import com.sqx.modules.common.service.CommonInfoService;
import com.sqx.modules.department.entity.Department;
import com.sqx.modules.department.service.DepartmentService;
import com.sqx.modules.doctorMoney.entity.DoctorMoney;
import com.sqx.modules.doctorMoney.service.IDoctorMoneyService;
import com.sqx.modules.hospital.entity.Hospital;
import com.sqx.modules.hospital.service.HospitalService;
import com.sqx.modules.message.entity.MessageInfo;
import com.sqx.modules.message.service.MessageService;
import com.sqx.modules.serviceType.entity.ServiceType;
import com.sqx.modules.serviceType.service.ServiceTypeService;
import com.sqx.modules.userCertification.dao.UserCertificationDao;
import com.sqx.modules.userCertification.entity.UserCertification;
import com.sqx.modules.userCertification.service.IUserCertificationService;
import com.sqx.modules.userCertification.vo.UserCertificationVo;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * 实名认证 服务实现类
 *
 * @author wuChang
 * @since 2023-09-08
 */
@Service
public class UserCertificationServiceImpl extends ServiceImpl<UserCertificationDao, UserCertification> implements IUserCertificationService {
    @Autowired
    private HospitalService hospitalService;
    @Autowired
    private DepartmentService departmentService;
    @Autowired
    private UserService userService;
    @Autowired
    private CommonInfoService commonInfoService;
    @Autowired
    private MessageService messageService;
    @Autowired
    private ServiceTypeService serviceTypeService;
    @Autowired
    private IDoctorMoneyService iDoctorMoneyService;

    @Override
    public Result saveUserCertification(UserCertification userCertification) {
        if (Objects.nonNull(userCertification.getHospitalId())) {
            Hospital hospital = hospitalService.getById(userCertification.getHospitalId());
            if (hospital == null || hospital.getIsEnable() == 0) {
                return Result.error("该医院未启用或不存在");
            }
        }

        Department department = departmentService.getById(userCertification.getDepartmentId());
        if (department == null || department.getIsEnable() == 0) {
            return Result.error("该科室未启用或不存在");
        }
        if (department.getParentId() == 0) {
            return Result.error("不能选择一级科室");
        }
        //查询身份证是否被绑定
        UserCertification oldUserCertification = baseMapper.selectOne(new QueryWrapper<UserCertification>().eq("id_number", userCertification.getIdNumber()).eq("status", 1));
        if (oldUserCertification != null) {
            return Result.error("身份证号已经被绑定");
        } else {
            //查询是否实名过
            UserCertification certification = baseMapper.selectOne(new QueryWrapper<UserCertification>().eq("user_id", userCertification.getUserId()));
            if (certification == null) {
                userCertification.setCreateTime(LocalDateTime.now());
                userCertification.setStatus(0);
                baseMapper.insert(userCertification);
            } else {
                if (certification.getStatus() != 2) {
                    return Result.error("当前实名认证信息不可修改");
                }
                userCertification.setStatus(0);
                userCertification.setId(certification.getId());
                baseMapper.updateById(userCertification);
            }
            return Result.success();
        }
    }

    @Override
    public IPage<UserCertification> getUserCertificationList(Integer page, Integer limit, UserCertification userCertification) {
        Page<UserCertification> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
            pages.setSize(-1);
        }
        return baseMapper.getUserCertificationList(pages, userCertification);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Result auditorUserCertification(Integer status, Long id, String examineRemarks) {
        UserCertification userCertification = baseMapper.selectById(id);
        if (userCertification != null) {
            if (status == 1) {
                userCertification.setStatus(status);
                userCertification.setExamineRemarks(examineRemarks);
                baseMapper.updateById(userCertification);

                UserEntity userEntity = userService.getById(userCertification.getUserId());
                userEntity.setIsAuthentication(1);
                String doctorRate = commonInfoService.findOne(815).getValue();
                userEntity.setRate(new BigDecimal(doctorRate));

                // 通过后给医生添加默认服务
                List<ServiceType> serviceTypeList = serviceTypeService.list();
                List<DoctorMoney> doctorMoneyList = new ArrayList<>();
                if (CollectionUtils.isNotEmpty(serviceTypeList)) {
                    for (ServiceType serviceType : serviceTypeList) {
                        DoctorMoney doctorMoney = new DoctorMoney();
                        doctorMoney.setUserId(userEntity.getUserId());
                        doctorMoney.setMoney(serviceType.getDefaultAmount());
                        doctorMoney.setMinute(serviceType.getDefaultMinute());
                        doctorMoney.setSort(1);
                        doctorMoney.setCreateTime(LocalDateTime.now());
                        doctorMoney.setServiceType(Math.toIntExact(serviceType.getId()));
                        doctorMoney.setTitle(serviceType.getName());
                        doctorMoney.setRemark(serviceType.getRemark());
                        doctorMoney.setImg(serviceType.getImg());

                        doctorMoneyList.add(doctorMoney);
                    }

                    iDoctorMoneyService.saveBatch(doctorMoneyList);
                }

                return userService.updateById(userEntity) ? Result.success() : Result.error();
            } else if (status == 2) {
                userCertification.setStatus(status);
                userCertification.setExamineRemarks(examineRemarks);

                // 发消息
                MessageInfo messageInfo = new MessageInfo();
                messageInfo.setTitle("系统消息");
                messageInfo.setContent("实名认证被拒绝，原因: " + examineRemarks);
                messageInfo.setUserId(String.valueOf(userCertification.getUserId()));
                messageInfo.setUserName(userCertification.getUserName());
                messageInfo.setIsSee("0");
                messageInfo.setState("5");
                messageInfo.setStatus(0);
                messageInfo.setCreateAt(DateUtil.now());
                messageService.save(messageInfo);

                return Result.upStatus(baseMapper.updateById(userCertification));
            } else {
                return Result.error("参数错误");
            }
        } else {
            return Result.error("要审核的信息不存在！");
        }
    }

    @Override
    public UserCertificationVo getMyUserCertification(Long userId) {
        return baseMapper.getMyUserCertification(userId);
    }
}
