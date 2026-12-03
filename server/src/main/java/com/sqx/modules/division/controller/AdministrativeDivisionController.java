package com.sqx.modules.division.controller;

import com.sqx.common.utils.Result;
import com.sqx.modules.division.service.AdministrativeDivisionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author chengming
 * @since 2025/1/15
 */
@RestController()
@RequestMapping("/app/division")
public class AdministrativeDivisionController {

    @Autowired
    private AdministrativeDivisionService administrativeDivisionService;

    /**
     * 首字母获取城市列表
     * @return
     */
    @GetMapping("listCityByInitials")
    public Result listCityByInitials(String initials) {
        return administrativeDivisionService.listCityByInitials(initials);
    }
}
