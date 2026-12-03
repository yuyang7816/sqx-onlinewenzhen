package com.sqx.modules.hospital.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.common.exception.SqxException;
import com.sqx.common.utils.Result;
import com.sqx.modules.department.dao.DepartmentDao;
import com.sqx.modules.department.entity.Department;
import com.sqx.modules.department.service.DepartmentService;
import com.sqx.modules.hospital.bo.HospitalListByDepartmentIdGetBo;
import com.sqx.modules.hospital.bo.ReDepartmentBo;
import com.sqx.modules.hospital.dao.HospitalDao;
import com.sqx.modules.hospital.entity.Hospital;
import com.sqx.modules.hospital.entity.LetterCity;
import com.sqx.modules.hospital.service.HospitalService;
import com.sqx.modules.hospital.vo.HospitalVo;
import com.sqx.modules.hospitalDepartment.db.entity.HospitalDepartment;
import com.sqx.modules.hospitalDepartment.db.service.HospitalDepartmentService;
import com.sqx.modules.userCertification.dao.UserCertificationDao;
import com.sqx.modules.userCertification.entity.UserCertification;
import com.sqx.modules.userCertification.service.IUserCertificationService;
import com.sqx.modules.utils.PinYinUti;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author wuchang
 * @since 2022-11-02
 */
@Service
public class HospitalServiceImpl extends ServiceImpl<HospitalDao, Hospital> implements HospitalService {

    @Autowired
    private HospitalDao hospitalDao;
    @Autowired
    private DepartmentService departmentService;
    @Autowired
    private IUserCertificationService certificationService;
    @Autowired
    private UserCertificationDao userCertificationDao;
    @Autowired
    private HospitalDepartmentService hospitalDepartmentService;
    @Autowired
    private DepartmentDao departmentDao;

    @Override
    public Result addHospital(Hospital hospital) {
        Integer count = hospitalDao.selectCount(new QueryWrapper<Hospital>().eq("hospital_name", hospital.getHospitalName()));
        if (count > 0) {
            return Result.error("医院名称不能重复");
        }

        if (Objects.isNull(hospital.getHospitalLat()) || Objects.isNull(hospital.getHospitalLng())) {
            throw new SqxException("医院经纬度不能为空");
        }

        hospital.setCreateTime(LocalDateTime.now());
        hospital.setCityInitial(PinYinUti.getFirstPinYin(hospital.getCity()));
        return Result.upStatus(hospitalDao.insert(hospital));
    }

    @Override
    public Result updateHospital(Hospital hospital) {
        if (hospital.getHospitalId() == null) {
            return Result.error("医院id不能为空!");
        }
        Integer count = hospitalDao.selectCount(new QueryWrapper<Hospital>().eq("hospital_name", hospital.getHospitalName()).ne("hospital_id", hospital.getHospitalId()));
        if (count > 0) {
            return Result.error("医院名称不能重复");
        }
        hospital.setCityInitial(PinYinUti.getFirstPinYin(hospital.getCity()));
        return Result.upStatus(hospitalDao.updateById(hospital));

    }

    @Override
    public IPage<HospitalVo> getHospitalList(Integer page, Integer limit,  HospitalVo hospitalVo) {
        Page<HospitalVo> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
            pages.setSize(-1);
        }
        IPage<HospitalVo> hospitalList = hospitalDao.getHospitalList(pages, hospitalVo);
        for (HospitalVo record : hospitalList.getRecords()) {
            record.setDoctorCount(certificationService.count(new QueryWrapper<UserCertification>().eq("hospital_id", record.getHospitalId()).eq("status", 1)));
        }
        return hospitalList;


    }

    @Override
    public HospitalVo getHospitalInfo(Long hospitalId) {
        HospitalVo hospitalVo = new HospitalVo();
        Hospital hospital = hospitalDao.selectById(hospitalId);
        if (Objects.isNull(hospital)) {
            throw new SqxException("医院信息不存在");
        }

        BeanUtils.copyProperties(hospital, hospitalVo);

        // 医生数量
        Integer doctorCount = countHospitalDoctor(hospitalId);
        hospitalVo.setDoctorCount(doctorCount);

        // 科室列表
        List<Department> departmentList = getHospitalDepartmentList(hospitalId);
        hospitalVo.setDepartmentList(departmentList);

        // 科室id列表，前端需要
        List<Long> departmentIds = extractAllDepartmentIds(departmentList);
        hospitalVo.setDepartmentIdList(departmentIds);

        return hospitalVo;
    }

    // 基于已有的科室树提取所有ID（适用于已有科室列表的场景）
    private List<Long> extractAllDepartmentIds(List<Department> departments) {
        return departments.stream()
                .flatMap(dept -> {
                    List<Long> ids = new ArrayList<>();
                    ids.add(dept.getDepartmentId());
                    if (CollectionUtils.isNotEmpty(dept.getDepartmentsList())) {
                        ids.addAll(dept.getDepartmentsList().stream()
                                .map(Department::getDepartmentId)
                                .collect(Collectors.toList()));
                    }
                    return ids.stream();
                })
                .collect(Collectors.toList());
    }

    /**
     * 医院科室列表
     * @param hospitalId 医院
     * @return List
     */
    private List<Department> getHospitalDepartmentList(Long hospitalId) {
        // 一级科室
        List<Department> firstDepartmentList = departmentDao.firstDepartmentList(hospitalId);
        if (CollectionUtils.isEmpty(firstDepartmentList)) {
            return Collections.emptyList();
        }

        // 提取一级科室ID列表，用于批量查询二级科室
        List<Long> firstDepartmentIds = firstDepartmentList.stream()
                .map(Department::getDepartmentId)
                .collect(Collectors.toList());

        // 批量查询所有二级科室
        List<Department> secondDepartments = departmentDao.secondDepartmentListBatch(firstDepartmentIds);

        // 按 parentId 构建 Map，便于快速查找
        Map<Long, List<Department>> secondDeptMap = secondDepartments.stream()
                .collect(Collectors.groupingBy(Department::getParentId));

        // 绑定二级科室到对应的一级科室
        for (Department firstDept : firstDepartmentList) {
            List<Department> children = secondDeptMap.getOrDefault(firstDept.getDepartmentId(), Collections.emptyList());
            firstDept.setDepartmentsList(children);
        }

        return firstDepartmentList;
    }

    private Integer countHospitalDoctor(Long hospitalId) {
        QueryWrapper<UserCertification> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(UserCertification::getHospitalId, hospitalId)
                .eq(UserCertification::getStatus, 1);

        return certificationService.count(queryWrapper);
    }

    @Override
    public Result deleteHospital(Long hospitalId) {
        hospitalDao.deleteById(hospitalId);
        int count = departmentService.count(new QueryWrapper<Department>().eq("hospital_id", hospitalId));
        if (count > 0) {
            return Result.error("请先删除医院所属科室");
        }
        departmentService.remove(new QueryWrapper<Department>().ne("hospital_id", hospitalId));
        log.error("删除医院成功:医院id为:" + hospitalId);
        return Result.success();
    }

    @Override
    public List<LetterCity> getCityList() {
        List<LetterCity> letterCityList = hospitalDao.getLetter();
        for (LetterCity letterCity : letterCityList) {
            letterCity.setCity(hospitalDao.getCityList(letterCity.getLetter()));
        }
        return letterCityList;
    }

    @Override
    public List<HospitalVo> getHospitalListWithMap(HospitalVo hospitalVo) {
        // 返回医院列表、医生信息（姓名、头像、id）
        List<Hospital> hospitalList = hospitalDao.selectList(new LambdaQueryWrapper<Hospital>().orderByDesc(Hospital::getCreateTime));

        List<HospitalVo> voList = new ArrayList<>();
        for (Hospital hospital : hospitalList) {
            HospitalVo vo = new HospitalVo();
            BeanUtils.copyProperties(hospital, vo);

            // 查询医院的医生
            List<UserCertification> userCertificationList = userCertificationDao.selectList(new LambdaQueryWrapper<UserCertification>()
                    .eq(UserCertification::getHospitalId, vo.getHospitalId())
            );
            if (CollectionUtils.isNotEmpty(userCertificationList)) {
                vo.setUserCertificationList(userCertificationList);
            }

            vo.setDoctorCount(userCertificationList.size());
            voList.add(vo);
        }

        return voList;
    }

    @Override
    public void reDepartment(ReDepartmentBo reDepartmentBo) {
        if (CollectionUtils.isEmpty(reDepartmentBo.getDepartmentIdList())) {
            // 删除医院所有的关联科室
            hospitalDepartmentService.remove(new LambdaQueryWrapper<HospitalDepartment>().eq(HospitalDepartment::getHospitalId, reDepartmentBo.getHospitalId()));
            return;
        }

        // 删除医院关联的科室
        hospitalDepartmentService.remove(new LambdaQueryWrapper<HospitalDepartment>().eq(HospitalDepartment::getHospitalId, reDepartmentBo.getHospitalId()));

        // 添加本次关联的科室
        List<HospitalDepartment> hospitalDepartmentList = new ArrayList<>();
        for (Long departmentId : reDepartmentBo.getDepartmentIdList()) {
            HospitalDepartment hospitalDepartment = new HospitalDepartment();
            hospitalDepartment.setHospitalId(reDepartmentBo.getHospitalId());
            hospitalDepartment.setDepartmentId(departmentId);

            hospitalDepartmentList.add(hospitalDepartment);
        }

        hospitalDepartmentService.saveBatch(hospitalDepartmentList);
    }

    @Override
    public IPage<HospitalVo> getHospitalListByDepartmentId(HospitalListByDepartmentIdGetBo hospitalListByDepartmentIdGetBo) {
        Integer page = 1;
        Integer limit = 10;
        if (Objects.nonNull(hospitalListByDepartmentIdGetBo.getPage()) && hospitalListByDepartmentIdGetBo.getPage() != 0) {
            page = hospitalListByDepartmentIdGetBo.getPage();
        }

        if (Objects.nonNull(hospitalListByDepartmentIdGetBo.getLimit()) && hospitalListByDepartmentIdGetBo.getLimit() != 0) {
            limit = hospitalListByDepartmentIdGetBo.getLimit();
        }

        Page<HospitalVo> initPage = new Page<>(page, limit);

        List<Long> departmentIds = departmentDao.getChildrenIds(hospitalListByDepartmentIdGetBo.getDepartmentId());
        departmentIds.add(hospitalListByDepartmentIdGetBo.getDepartmentId());
        hospitalListByDepartmentIdGetBo.setDepartmentIds(departmentIds);

        IPage<HospitalVo> voIPage = departmentDao.getHospitalList(initPage, hospitalListByDepartmentIdGetBo);

        return voIPage;
    }


}
