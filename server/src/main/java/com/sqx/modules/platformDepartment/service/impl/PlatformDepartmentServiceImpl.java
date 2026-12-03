package com.sqx.modules.platformDepartment.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.common.utils.Result;
import com.sqx.modules.platformDepartment.domain.bo.PlatformDepartmentPageBo;
import com.sqx.modules.platformDepartment.entity.PlatformDepartment;
import com.sqx.modules.platformDepartment.mapper.PlatformDepartmentMapper;
import com.sqx.modules.platformDepartment.service.PlatformDepartmentService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Objects;

/**
* @author Administrator
* @description 针对表【platform_department(平台科室)】的数据库操作Service实现
* @createDate 2025-02-12 14:29:02
*/
@Service
public class PlatformDepartmentServiceImpl extends ServiceImpl<PlatformDepartmentMapper, PlatformDepartment>
    implements PlatformDepartmentService{

    @Override
    public Result saveBody(PlatformDepartment platformDepartment) {
        this.save(platformDepartment);

        platformDepartment.setCreateTime(LocalDateTime.now());
        return Result.success();
    }

    @Override
    public Result pageInfo(PlatformDepartmentPageBo platformDepartmentPageBo) {
        Integer page = platformDepartmentPageBo.getPage();
        Integer limit = platformDepartmentPageBo.getLimit();
        if (Objects.isNull(page) || 0 == page) {
            page = 1;
        }

        if (Objects.isNull(limit) || 0 == limit) {
            limit = 10;
        }

        Page<PlatformDepartment> initPage = new Page<>(page, limit);

        QueryWrapper<PlatformDepartment> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .like(StringUtils.isNotBlank(platformDepartmentPageBo.getDepartmentName()), PlatformDepartment::getDepartmentName, platformDepartmentPageBo.getDepartmentName())
                .eq(Objects.nonNull(platformDepartmentPageBo.getFamiliar()), PlatformDepartment::getFamiliar, platformDepartmentPageBo.getFamiliar())
                .orderByDesc(PlatformDepartment::getCreateTime);

        IPage<PlatformDepartment> platformDepartmentIPage = this.page(initPage, queryWrapper);

        return Result.success().put("data", platformDepartmentIPage);
    }

    @Override
    public Result updateInfo(PlatformDepartment platformDepartment) {
        this.updateById(platformDepartment);
        return Result.success();
    }

    @Override
    public Result delete(Long id) {
        this.removeById(id);
        return Result.success();
    }
}




