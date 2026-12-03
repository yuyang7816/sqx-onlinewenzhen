package com.sqx.modules.diagnose.record.domain;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author chengming
 * @since 2025/1/7
 */
@Data
public class DiagnoseRecordPageBo {

    private Integer page;
    private Integer limit;

    @ApiModelProperty("用户id")
    private Long userId;
}
