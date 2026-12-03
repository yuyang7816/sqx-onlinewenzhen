package com.sqx.modules.follow.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.sqx.modules.app.entity.UserEntity;
import com.sqx.modules.userCertification.vo.UserCertificationVo;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 *
 * 关注
 *
 * @author wuChang
 * @since 2023-09-15
 */
@Data
public class Follow implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 关注id
     */
    @ApiModelProperty("关注id")
    @TableId(value = "follow_id", type = IdType.AUTO)
    private Long followId;

    /**
     * 关注人id
     */
    @ApiModelProperty("关注人id")
    private Long userId;

    /**
     * 被关注人id
     */
    @ApiModelProperty("被关注人id")
    private Long byUserId;

    /**
     * 创建时间
     */
    @ApiModelProperty("创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    @TableField(exist = false)
    private UserCertificationVo userCertificationVo;

    @TableField(exist = false)
    private UserEntity userEntity;

}
