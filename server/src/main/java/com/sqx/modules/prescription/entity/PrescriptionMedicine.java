package com.sqx.modules.prescription.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;

import com.sqx.modules.shopping.entity.SelfGoods;
import com.sqx.modules.shopping.entity.SelfOrders;
import lombok.Data;

/**
 * 处方药品
 * @TableName prescription_medicine
 */
@TableName(value ="prescription_medicine")
@Data
public class PrescriptionMedicine implements Serializable {
    /**
     * id
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 处方id
     */
    private Long prescriptionId;

    /**
     * 药品名称
     */
    private String name;

    /**
     * 药品规格
     */
    private String specification;

    /**
     * 使用方法
     */
    private String medicineUsage;

    /**
     * 数量
     */
    private Integer num;

    private String goodsInfo;

    /**
     * 商品信息
     */
    @TableField(exist = false)
    private SelfOrders selfOrders;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}