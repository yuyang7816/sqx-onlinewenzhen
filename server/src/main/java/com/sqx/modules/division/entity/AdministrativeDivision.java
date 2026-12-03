package com.sqx.modules.division.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import lombok.Data;

/**
 * 国内行政区划
 * @TableName administrative_division
 */
@TableName(value ="administrative_division")
@Data
public class AdministrativeDivision implements Serializable {
    /**
     * id
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 行政区划代码
     */
    private String code;

    /**
     * 名称
     */
    private String name;

    /**
     * 等级 city：城市 province：省
     */
    private String level;

    /**
     * 名称首字母
     */
    private String initials;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}