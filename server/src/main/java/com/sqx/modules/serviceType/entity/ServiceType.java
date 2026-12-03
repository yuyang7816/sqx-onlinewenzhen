package com.sqx.modules.serviceType.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.math.BigDecimal;
import lombok.Data;

/**
 * 医生服务类型
 * @TableName service_type
 */
@TableName(value ="service_type")
@Data
public class ServiceType implements Serializable {
    /**
     * id
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 名称
     */
    private String name;

    /**
     * 描述
     */
    private String remark;

    /**
     * 图标
     */
    private String img;

    /**
     * 默认金额
     */
    private BigDecimal defaultAmount;

    /**
     * 默认次数
     */
    private Integer defaultMinute;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}