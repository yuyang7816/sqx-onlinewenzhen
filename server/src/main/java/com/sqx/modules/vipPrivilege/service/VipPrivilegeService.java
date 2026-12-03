package com.sqx.modules.vipPrivilege.service;

import com.sqx.common.utils.Result;
import com.sqx.modules.vipPrivilege.domain.bo.VipPrivilegePageBo;
import com.sqx.modules.vipPrivilege.domain.bo.VipPrivilegeSaveBo;
import com.sqx.modules.vipPrivilege.domain.bo.VipPrivilegeUpdateBo;
import com.sqx.modules.vipPrivilege.entity.VipPrivilege;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author Administrator
* @description 针对表【vip_privilege(会员特权)】的数据库操作Service
* @createDate 2025-01-21 15:18:02
*/
public interface VipPrivilegeService extends IService<VipPrivilege> {

    Result saveInfo(VipPrivilegeSaveBo vipPrivilegeSaveBo);

    Result updateInfo(VipPrivilegeUpdateBo vipPrivilegeUpdateBo);

    Result info(Long id);

    Result delete(Long id);

    Result pageInfo(VipPrivilegePageBo vipPrivilegePageBo);

    Result listInfo(VipPrivilegePageBo vipPrivilegePageBo);
}
