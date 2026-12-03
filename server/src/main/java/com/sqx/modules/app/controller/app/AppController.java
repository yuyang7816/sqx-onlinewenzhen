package com.sqx.modules.app.controller.app;


import com.sqx.common.utils.Result;
import com.sqx.modules.app.annotation.Login;
import com.sqx.modules.app.annotation.LoginUser;
import com.sqx.modules.app.entity.UserEntity;
import com.sqx.modules.app.service.AppService;
import com.sqx.modules.app.service.UserService;
import com.sqx.modules.common.service.CommonInfoService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.codec.digest.DigestUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

/**
 * APP登录授权
 */
@RestController
@RequestMapping("/app/user")
@Api(value = "APP管理", tags = {"APP管理"})
public class AppController {

    @Autowired
    private UserService userService;
    @Autowired
    private AppService appService;
    @Autowired
    private CommonInfoService commonInfoService;

    @RequestMapping(value = "/selectUserByIds", method = RequestMethod.GET)
    @ApiOperation("获取用户详细信息")
    @ResponseBody
    public Result selectUserByIds(Long userId) {
        return Result.success().put("data", userService.selectUserById(userId));
    }

    @Login
    @RequestMapping(value = "/updatePwd", method = RequestMethod.POST)
    @ResponseBody
    @ApiOperation("用户端修改密码")
    public Result updatePwd(@LoginUser UserEntity user, String pwd, String oldPwd) {
        if (!user.getPassword().equals(DigestUtils.sha256Hex(oldPwd))) {
            return Result.error("原始密码不正确！");
        }
        if (pwd.equals(oldPwd)) {
            return Result.error("新密码不能与旧密码相同！");
        }
        user.setPassword(DigestUtils.sha256Hex(pwd));
        userService.updateById(user);
        return Result.success();
    }

    @Login
    @RequestMapping(value = "/updatePhone", method = RequestMethod.POST)
    @ApiOperation("用户端换绑手机号")
    @ResponseBody
    public Result updatePhone(@RequestAttribute("userId") Long userId, @RequestParam String phone, @RequestParam String msg) {
        return userService.updatePhone(phone, msg, userId);
    }

    @Login
    @RequestMapping(value = "/updateUser", method = RequestMethod.POST)
    @ApiOperation("用户修改个人信息")
    @ResponseBody
    public Result updateUser(@RequestBody UserEntity userEntity, @RequestAttribute("userId") Long userId) {
        userEntity.setUserId(userId);
        userService.updateById(userEntity);
        return Result.success();
    }

    @Login
    @RequestMapping(value = "/updateUserImageUrl", method = RequestMethod.POST)
    @ApiOperation("用户修改头像")
    @ResponseBody
    public Result updateUserImageUrl(@LoginUser UserEntity user, String avatar) {
        user.setAvatar(avatar);
        userService.updateById(user);
        return Result.success();
    }

    @Login
    @RequestMapping(value = "/updateUserName", method = RequestMethod.POST)
    @ApiOperation("用户修改昵称")
    @ResponseBody
    public Result updateUserName(@LoginUser UserEntity user, String userName) {
        user.setUserName(userName);
        userService.updateById(user);
        return Result.success();
    }

    @Login
    @RequestMapping(value = "/selectUserById", method = RequestMethod.GET)
    @ApiOperation("获取用户详细信息")
    @ResponseBody
    public Result selectUserById(@LoginUser UserEntity user) {

        return Result.success().put("data", user);
    }


    @RequestMapping(value = "/selectNewApp", method = RequestMethod.GET)
    @ApiOperation("升级检测")
    @ResponseBody
    public Result selectNewApp() {
        return Result.success().put("data", appService.selectNewApp());
    }

    @RequestMapping(value = "/updateClientId", method = RequestMethod.GET)
    @ApiOperation("绑定ClientId")
    @ResponseBody
    public Result updateClientId(String clientId, Long userId) {
        UserEntity userEntity = new UserEntity();
        userEntity.setUserId(userId);
        userEntity.setClientid(clientId);
        return Result.success();
    }

    @Login
    @ApiOperation("获取优惠券数量、投诉记录、余额")
    @GetMapping("getUserData")
    public Result getUserData(@RequestAttribute("userId") Long userId) {
        return Result.success().put("data", userService.getUserData(userId));
    }

    /**
     * 根据科室获取医生列表
     * @param page 当前页
     * @param limit 页大小
     * @param userId 用户id
     * @param hospitalId 医院id
     * @param departmentId 科室id
     * @param evaluate 排序规则 1评分 2距离 不传：综合排序
     * @param city 城市
     * @param lat 纬度
     * @param lng 经度
     * @param sortByPrice 1价格升序 2价格降序
     * @return 医生列表
     */
    @ApiOperation("根据科室获取医生列表")
    @GetMapping("getDoctorList")
    public Result getDoctorList(Integer page, Integer limit,Long userId, Long hospitalId, Long departmentId, Integer evaluate, String city, Double lat, Double lng, Integer sortByPrice, String searchValue) {
        return Result.success().put("data", userService.getDoctorList(page, limit,userId, hospitalId, departmentId, evaluate, city, lat, lng, sortByPrice, searchValue));
    }

    @ApiOperation("医生详情页")
    @GetMapping("getDoctorInfo")
    public Result getDoctorInfo(Long userId,Long riderUserId){
        return Result.success().put("data",userService.getDoctorInfo(userId,riderUserId));
    }

    @Login
    @ApiOperation("修改上下线")
    @PostMapping("upShopState")
    public Result upShopState(@RequestAttribute("userId") Long userId){
        return userService.upShopState(userId);
    }

    @Login
    @GetMapping("/selectTeamUserList")
    @ApiOperation("获取团队列表")
    public Result selectTeamUserList(@LoginUser UserEntity user, Integer page, Integer limit, Integer type) {
        return userService.selectTeamUserList(page, limit, user.getInvitationCode(), type, user.getUserId());
    }

    @Login
    @GetMapping("/selectTeamStatistics")
    @ApiOperation("统计团队信息")
    public Result selectTeamStatistics(@RequestAttribute("userId") Long userId) {
        return userService.selectTeamStatistics(userId);
    }

    @RequestMapping(value = "/getUserAndDoctorInfo", method = RequestMethod.GET)
    @ApiOperation("获取用户详细信息")
    @ResponseBody
    public Result getUserAndDoctorInfo(Long userId, Long indentId) {
        return Result.success().put("data", userService.getUserAndDoctorInfo(userId, indentId));
    }
}
