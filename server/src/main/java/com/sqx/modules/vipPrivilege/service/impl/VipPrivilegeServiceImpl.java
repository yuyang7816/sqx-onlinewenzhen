package com.sqx.modules.vipPrivilege.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.common.exception.SqxException;
import com.sqx.common.utils.Result;
import com.sqx.modules.vipPrivilege.domain.bo.VipPrivilegePageBo;
import com.sqx.modules.vipPrivilege.domain.bo.VipPrivilegeSaveBo;
import com.sqx.modules.vipPrivilege.domain.bo.VipPrivilegeUpdateBo;
import com.sqx.modules.vipPrivilege.entity.VipPrivilege;
import com.sqx.modules.vipPrivilege.service.VipPrivilegeService;
import com.sqx.modules.vipPrivilege.mapper.VipPrivilegeMapper;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

/**
* @author Administrator
* @description 针对表【vip_privilege(会员特权)】的数据库操作Service实现
* @createDate 2025-01-21 15:18:02
*/
@Service
public class VipPrivilegeServiceImpl extends ServiceImpl<VipPrivilegeMapper, VipPrivilege>
    implements VipPrivilegeService{

    @Override
    public Result saveInfo(VipPrivilegeSaveBo vipPrivilegeSaveBo) {
        VipPrivilege vipPrivilege = new VipPrivilege();
        BeanUtils.copyProperties(vipPrivilegeSaveBo, vipPrivilege);
        vipPrivilege.setCreateTime(LocalDateTime.now());

        this.save(vipPrivilege);
        return Result.success();
    }

    @Override
    public Result updateInfo(VipPrivilegeUpdateBo vipPrivilegeUpdateBo) {
        if (!checkExist(vipPrivilegeUpdateBo.getId())) {
            throw new SqxException("会员特权信息不存在");
        }

        this.update(new VipPrivilege(), new LambdaUpdateWrapper<VipPrivilege>()
                .eq(VipPrivilege::getId, vipPrivilegeUpdateBo.getId())
                .set(StringUtils.isNotBlank(vipPrivilegeUpdateBo.getName()), VipPrivilege::getName, vipPrivilegeUpdateBo.getName())
                .set(StringUtils.isNotBlank(vipPrivilegeUpdateBo.getRemark()), VipPrivilege::getRemark, vipPrivilegeUpdateBo.getRemark())
                .set(StringUtils.isNotBlank(vipPrivilegeUpdateBo.getIcon()), VipPrivilege::getIcon, vipPrivilegeUpdateBo.getIcon())
        );

        return Result.success();
    }

    @Override
    public Result info(Long id) {
        VipPrivilege vipPrivilege = this.getById(id);
        if (Objects.isNull(vipPrivilege)) {
            throw new SqxException("会员特权信息不存在");
        }

        return Result.success().put("data", vipPrivilege);
    }

    @Override
    public Result delete(Long id) {
        if (!checkExist(id)) {
            throw new SqxException("会员特权信息不存在");
        }

        this.removeById(id);
        return Result.success();
    }

    @Override
    public Result pageInfo(VipPrivilegePageBo vipPrivilegePageBo) {
        int page = 0;
        int limit = 10;
        if (Objects.nonNull(vipPrivilegePageBo.getPage())) {
            page = vipPrivilegePageBo.getPage();
        }

        if (Objects.nonNull(vipPrivilegePageBo.getLimit())) {
            limit = vipPrivilegePageBo.getLimit();
        }

        Page<VipPrivilege> initPage = new Page<>(page, limit);
        QueryWrapper<VipPrivilege> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .like(StringUtils.isNotBlank(vipPrivilegePageBo.getName()), VipPrivilege::getName, vipPrivilegePageBo.getName())
                .like(StringUtils.isNotBlank(vipPrivilegePageBo.getRemark()), VipPrivilege::getRemark, vipPrivilegePageBo.getRemark())
                .eq(Objects.nonNull(vipPrivilegePageBo.getType()), VipPrivilege::getType, vipPrivilegePageBo.getType())
                .orderByDesc(VipPrivilege::getCreateTime );
        IPage<VipPrivilege> vipPrivilegeIPage = this.page(initPage, queryWrapper);

        return Result.success().put("data", vipPrivilegeIPage);
    }

    @Override
    public Result listInfo(VipPrivilegePageBo vipPrivilegePageBo) {
        QueryWrapper<VipPrivilege> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .like(StringUtils.isNotBlank(vipPrivilegePageBo.getName()), VipPrivilege::getName, vipPrivilegePageBo.getName())
                .like(StringUtils.isNotBlank(vipPrivilegePageBo.getRemark()), VipPrivilege::getRemark, vipPrivilegePageBo.getRemark())
                .eq(Objects.nonNull(vipPrivilegePageBo.getType()), VipPrivilege::getType, vipPrivilegePageBo.getType())
                .orderByDesc(VipPrivilege::getCreateTime );
        List<VipPrivilege> vipPrivilegeList = this.list(queryWrapper);

        return Result.success().put("data", vipPrivilegeList);
    }

    private boolean checkExist(Long id) {
        int count = this.count(new LambdaQueryWrapper<VipPrivilege>().eq(VipPrivilege::getId, id));

        return 0 < count;
    }
}




