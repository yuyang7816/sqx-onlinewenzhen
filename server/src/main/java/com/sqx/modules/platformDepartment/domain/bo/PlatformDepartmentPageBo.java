package com.sqx.modules.platformDepartment.domain.bo;

import com.sqx.modules.platformDepartment.entity.PlatformDepartment;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author chengming
 * @since 2025/2/12
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class PlatformDepartmentPageBo extends PlatformDepartment {

    private Integer page;

    private Integer limit;
}
