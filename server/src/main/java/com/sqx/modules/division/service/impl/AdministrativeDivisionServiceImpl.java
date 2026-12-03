package com.sqx.modules.division.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.common.utils.Result;
import com.sqx.modules.division.domain.vo.CityByInitialsVo;
import com.sqx.modules.division.entity.AdministrativeDivision;
import com.sqx.modules.division.service.AdministrativeDivisionService;
import com.sqx.modules.division.mapper.AdministrativeDivisionMapper;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
* @author Administrator
* @description 针对表【administrative_division(国内行政区划)】的数据库操作Service实现
* @createDate 2025-01-15 15:34:54
*/
@Service
public class AdministrativeDivisionServiceImpl extends ServiceImpl<AdministrativeDivisionMapper, AdministrativeDivision>
    implements AdministrativeDivisionService{

    @Override
    public Result listCityByInitials(String initials) {
        QueryWrapper<AdministrativeDivision> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(AdministrativeDivision::getLevel, "city")
                .eq(StringUtils.isNotBlank(initials), AdministrativeDivision::getInitials, initials);
        List<AdministrativeDivision> administrativeDivisionList = this.list(queryWrapper);
        if (CollectionUtils.isEmpty(administrativeDivisionList)) {
            return Result.success().put("data", Collections.emptyList());
        }

        Map<String, List<AdministrativeDivision>> map = administrativeDivisionList.stream().collect(Collectors.groupingBy(AdministrativeDivision::getInitials));

        List<CityByInitialsVo> voList = new ArrayList<>();
        map.forEach((key, values) -> {
            CityByInitialsVo vo = new CityByInitialsVo();
            vo.setInitials(key);
            vo.setAdministrativeDivisionList(values);

            voList.add(vo);
        });

        return Result.success().put("data", voList);
    }
}




