package com.sqx.modules.evaluate.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDateTime;
import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * <p>
 *
 * </p>
 *
 * @author wuchang
 * @since 2022-11-10
 */
@Data
public class SysEvaluate implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键id
     */
    @ApiModelProperty("主键id")
    @TableId(value = "evaluate_id", type = IdType.AUTO)
    private Integer evaluateId;

    /**
     * 用户id(评分人)
     */
    @ApiModelProperty("用户id(评分人)")
    private Long userId;

    /**
     * 接单人id(被评分人)
     */
    @ApiModelProperty("接单人id(被评分人)")
    private Long riderUserId;
    /**
     * 医院id
     */
    @ApiModelProperty("医院id")
    private Long hospitalId;

    /**
     * 订单号
     */
    @ApiModelProperty("订单号")
    private String indentNumber;

    /**
     * 评价内容
     */
    @ApiModelProperty("评价内容")
    private String evaluateMessage;

    /**
     * 评级 1:非常差 2:差 3:一般 4:满意 5:非常满意
     */
    @ApiModelProperty("评级 1:非常差 2:差 3:一般 4:满意 5:非常满意")
    private Integer satisfactionFlag;

    /**
     * 评价时间
     */
    @ApiModelProperty("评价时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    /**
     * 评价图片
     */
    @ApiModelProperty("评价图片")
    private String evaluateImg;

    /**
     * 是否已删除0否 -1是
     */
    @ApiModelProperty("是否已删除0否 -1是")
    @TableLogic
    private Integer isDelete;

    /**
     * 评价标签，逗号分隔
     */
    private String evaluateTags;

    @TableField(exist = false)
    private String userName;
    @TableField(exist = false)
    private String rideName;
    @TableField(exist = false)
    private String userAvatar;
    @TableField(exist = false)
    private Integer userIsVip;
    @TableField(exist = false)
    private Integer indentType;
    @TableField(exist = false)
    private String satisfactionFlagScreen;
    @TableField(exist = false)
    private List<Integer> satisfactionFlagScreenList;
    @TableField(exist = false)
    private String timeScreen;
    @TableField(exist = false)
    private String screenDateTime;

}
