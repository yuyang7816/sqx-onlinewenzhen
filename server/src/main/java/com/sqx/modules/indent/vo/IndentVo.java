package com.sqx.modules.indent.vo;

import com.sqx.modules.indent.entity.Indent;
import com.sqx.modules.suffererInfo.entity.SuffererInfo;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

@Data
public class IndentVo extends Indent implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 医生姓名
     */
    @ApiModelProperty("医生姓名")
    private String doctorName;
    /**
     * 医院名称
     */
    @ApiModelProperty("医院名称")
    private String hospitalName;

    @ApiModelProperty("医院等级")
    private String hospitalLevel;
    /**
     * 科室名称
     */
    @ApiModelProperty("科室名称")
    private String departmentName;
    /**
     * 用户手机号
     */
    @ApiModelProperty("用户手机号")
    private String userPhone;
    /**
     * 用户昵称
     */
    @ApiModelProperty("用户昵称")
    private String userName;
    /**
     * 医生手机号
     */
    @ApiModelProperty("医生手机号")
    private String riderPhone;
    /**
     * 是否已评价 0否 1是
     */
    @ApiModelProperty("是否已评价 0否 1是")
    private int isEvaluate;

    @ApiModelProperty("医生头像")
    private String realAvatar;

    @ApiModelProperty("患者信息")
    private SuffererInfo suffererInfo;

    @ApiModelProperty("用户头像")
    private String userAvatar;

    @ApiModelProperty("医生职称")
    private String doctorTitle;

    @ApiModelProperty("接单状态:0下线 1上线")
    private Integer shopState;

    @ApiModelProperty("评分")
    private String finalScore;

    @ApiModelProperty("接单量")
    private Integer serviceCount;

    @ApiModelProperty("是否关注")
    private Boolean follow;

    @ApiModelProperty("是否开具处方")
    private Boolean prescriptionFlag;
}
