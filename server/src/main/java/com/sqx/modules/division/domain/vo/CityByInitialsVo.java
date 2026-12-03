package com.sqx.modules.division.domain.vo;

import com.sqx.modules.division.entity.AdministrativeDivision;
import lombok.Data;

import java.util.List;

/**
 * @author chengming
 * @since 2025/1/15
 */
@Data
public class CityByInitialsVo {
    /**
     * 城市列表
     */
    private List<AdministrativeDivision> administrativeDivisionList;

    /**
     * 首字母
     */
    private String initials;
}
