package com.sqx.modules.app.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.sqx.common.utils.Result;
import com.sqx.modules.app.entity.Car;
import com.sqx.modules.app.entity.Msg;


public interface CarService extends IService<Car> {

	Result selectCarList(Integer page, Integer limit, Long userId, String userName, String phone);

}
