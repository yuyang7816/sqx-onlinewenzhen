package com.sqx.modules.diagnose.record.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.common.exception.SqxException;
import com.sqx.common.utils.Result;
import com.sqx.modules.department.dao.DepartmentDao;
import com.sqx.modules.department.entity.Department;
import com.sqx.modules.department.service.DepartmentService;
import com.sqx.modules.diagnose.record.domain.DiagnoseRecordInfoBo;
import com.sqx.modules.diagnose.record.domain.DiagnoseRecordPageBo;
import com.sqx.modules.diagnose.record.domain.DiagnoseRecordSaveBo;
import com.sqx.modules.diagnose.record.domain.DiagnoseRecordUpdateBo;
import com.sqx.modules.diagnose.record.entity.DiagnoseRecord;
import com.sqx.modules.diagnose.record.service.DiagnoseRecordService;
import com.sqx.modules.diagnose.record.mapper.DiagnoseRecordMapper;
import com.sqx.modules.userCertification.dao.UserCertificationDao;
import com.sqx.modules.userCertification.entity.UserCertification;
import com.sqx.modules.userCertification.vo.UserCertificationVo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

/**
* @author Administrator
* @description 针对表【diagnose_record(用户快速问诊记录)】的数据库操作Service实现
* @createDate 2025-01-07 17:26:12
*/
@Service
public class DiagnoseRecordServiceImpl extends ServiceImpl<DiagnoseRecordMapper, DiagnoseRecord>
    implements DiagnoseRecordService{

    @Autowired
    private DepartmentDao departmentDao;

    @Override
    public Result saveInfo(DiagnoseRecordSaveBo diagnoseRecordSaveBo) {
        DiagnoseRecord diagnoseRecord = new DiagnoseRecord();
        diagnoseRecord.setSymptom(diagnoseRecordSaveBo.getSymptom());
        diagnoseRecord.setPatientInfo(diagnoseRecordSaveBo.getPatientInfo());
        diagnoseRecord.setUserId(diagnoseRecord.getUserId());
        diagnoseRecord.setCreateTime(diagnoseRecord.getCreateTime());
        this.save(diagnoseRecord);

        // TODO 使用ai查找对应的科室
        String departmentName = "外科";

        // 修改对应科室
        this.update(new DiagnoseRecord(), new LambdaUpdateWrapper<DiagnoseRecord>()
                .eq(DiagnoseRecord::getId, diagnoseRecord.getId())
                .set(DiagnoseRecord::getRecommendedDepartment, departmentName)
        );

        // 获取科室信息
        Department department = departmentDao.selectOne(new LambdaQueryWrapper<Department>().eq(Department::getDepartmentName, departmentName));
        if (Objects.isNull(department)) {
            return Result.success().put("data", null);
        }

        return Result.success().put("data", department);
    }

    @Override
    public Result updateInfo(DiagnoseRecordUpdateBo diagnoseRecordUpdateBo) {
        this.update(new DiagnoseRecord(), new LambdaUpdateWrapper<DiagnoseRecord>()
                .eq(DiagnoseRecord::getId, diagnoseRecordUpdateBo.getId())
                .set(StringUtils.isNotBlank(diagnoseRecordUpdateBo.getSymptom()), DiagnoseRecord::getSymptom, diagnoseRecordUpdateBo.getSymptom())
                .set(StringUtils.isNotBlank(diagnoseRecordUpdateBo.getPatientInfo()), DiagnoseRecord::getPatientInfo, diagnoseRecordUpdateBo.getPatientInfo())
                .set(DiagnoseRecord::getUpdateTime, LocalDateTime.now())
        );

        return Result.success();
    }

    @Override
    public Result pageInfo(DiagnoseRecordPageBo diagnoseRecordPageBo) {
        int page = 1;
        int limit = 10;
        if (Objects.nonNull(diagnoseRecordPageBo.getPage()) && 0 != diagnoseRecordPageBo.getPage()) {
            page = diagnoseRecordPageBo.getPage();
        }
        if (Objects.nonNull(diagnoseRecordPageBo.getLimit()) && 0 != diagnoseRecordPageBo.getLimit()) {
            limit = diagnoseRecordPageBo.getLimit();
        }

        IPage<DiagnoseRecord> initPage = new Page<>(page, limit);
        QueryWrapper<DiagnoseRecord> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(Objects.nonNull(diagnoseRecordPageBo.getUserId()), DiagnoseRecord::getUserId, diagnoseRecordPageBo.getUserId())
                .orderByDesc(DiagnoseRecord::getCreateTime);

        IPage<DiagnoseRecord> diagnoseRecordIPage = this.page(initPage, queryWrapper);

        return Result.success().put("data", diagnoseRecordIPage);
    }

    @Override
    public Result info(DiagnoseRecordInfoBo diagnoseRecordInfoBo) {
        DiagnoseRecord diagnoseRecord = this.getById(diagnoseRecordInfoBo.getId());
        if (Objects.isNull(diagnoseRecord)) {
            throw new SqxException("信息不存在");
        }

        return Result.success().put("data", diagnoseRecord);
    }

    @Override
    public Result delete(DiagnoseRecordInfoBo diagnoseRecordInfoBo) {
        this.removeById(diagnoseRecordInfoBo.getId());

        return Result.success();
    }
}




