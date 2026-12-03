package com.sqx.modules.diagnose.question.domain.bo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author chengming
 * @since 2025/1/7
 */
@Data
public class DiagnoseQuestionUpdateBo {

    @ApiModelProperty("id")
    private Long id;

    /**
     * 问题
     */
    @ApiModelProperty("问题")
    private String question;

    /**
     * 排序
     */
    @ApiModelProperty("排序")
    private Integer sort;
}
