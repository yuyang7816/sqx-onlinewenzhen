package com.sqx.modules.app.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.sqx.common.utils.Result;
import com.sqx.modules.app.annotation.Login;
import com.sqx.modules.app.annotation.LoginUser;
import com.sqx.modules.app.entity.UserEntity;
import com.sqx.modules.app.entity.UserMoney;
import com.sqx.modules.app.entity.UserMoneyDetails;
import com.sqx.modules.app.service.UserMoneyDetailsService;
import com.sqx.modules.app.service.UserMoneyService;
import com.sqx.modules.app.service.UserService;
import com.sqx.modules.indent.entity.Indent;
import com.sqx.modules.indent.service.IIndentService;
import com.sqx.modules.pay.service.PayDetailsService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * @author fang
 * @date 2020/7/30
 */
@RestController
@Api(value = "用户管理", tags = {"用户管理"})
@RequestMapping(value = "/user")
public class UserController {

    @Autowired
    private UserService userService;
    @Autowired
    private UserMoneyDetailsService userMoneyDetailsService;
    @Autowired
    private UserMoneyService userMoneyService;
    @Autowired
    private PayDetailsService payDetailsService;
    @Autowired
    private IIndentService indentService;


    @RequestMapping(value = "/{userId}", method = RequestMethod.GET)
    @ApiOperation("获取用户详细信息")
    @ResponseBody
    public Result selectUserById(@ApiParam("用户id") @PathVariable Long userId) {
        Map<String, Object> map = new HashMap<>();
        UserEntity userEntity = userService.queryByUserId(userId);
        if (userEntity!=null){
            UserMoney userMoney = userMoneyService.selectUserMoneyByUserId(userId);
            BigDecimal money = userMoney.getMoney();
            BigDecimal   safetyMoney = userMoney.getSafetyMoney();
            //查询用户钱包
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            String date = simpleDateFormat.format(new Date());
            //查询本月充值
            Double consume = payDetailsService.instantselectSumPay(date, userId);
            //查询本月提现
            Double income = userMoneyDetailsService.monthIncome(date, userId);
            //查询邀请人数
            int count = userService.queryInviterCount(userEntity.getInvitationCode());
            //本月接单
            int takeOrdersCount = indentService.count(new QueryWrapper<Indent>().in("indent_status", 1, 2, 3).eq("rider_user_id", userId));
            //本月订单
            int myOrdersCount = indentService.count(new QueryWrapper<Indent>().in("indent_status", 1, 2, 3).eq("user_id", userId));
            map.put("userEntity", userEntity);
            map.put("money", money);
            map.put("safetyMoney", safetyMoney);
            map.put("consume", consume);
            map.put("income", income);
            map.put("count", count);
            map.put("takeOrdersCount", takeOrdersCount);
            map.put("myOrdersCount", myOrdersCount);
        }


        return Result.success().put("data", map);
    }

    @PostMapping("/updateSafetyMoney")
    @ApiOperation("修改")
    public Result updateSafetyMoney(Long userId, Integer type, BigDecimal money) {
        userMoneyService.updateSafetyMoney(type, userId, money);
        UserMoneyDetails userMoneyDetails = new UserMoneyDetails();
        userMoneyDetails.setClassify(4);
        userMoneyDetails.setUserType(2);
        userMoneyDetails.setUserId(userId);
        if (type == 1) {
            userMoneyDetails.setTitle("[保证金]增加保证金");
            userMoneyDetails.setContent("系统增加保证金");
        } else {
            userMoneyDetails.setTitle("[保证金]减少保证金");
            userMoneyDetails.setContent("系统减少保证金");
        }
        userMoneyDetails.setType(type);
        userMoneyDetails.setMoney(money);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        userMoneyDetails.setCreateTime(sdf.format(new Date()));
        userMoneyDetailsService.save(userMoneyDetails);
        UserMoney userMoney = userMoneyService.selectUserMoneyByUserId(userId);
        if (userMoney.getSafetyMoney().doubleValue() > 0) {
            UserEntity userEntity = userService.selectUserById(userId);
            userEntity.setIsSafetyMoney(1);
            userService.updateById(userEntity);
        } else {
            UserEntity userEntity = userService.selectUserById(userId);
            userEntity.setIsSafetyMoney(2);
            userService.updateById(userEntity);
        }
        return Result.success();
    }
    @GetMapping("selectUserByInvitationCode")
    @ApiOperation("根据邀请码查询用户")
    public Result selectUserByInvitationCode(String invitationCode){
        return Result.success().put("data", userService.getOne(new QueryWrapper<UserEntity>().eq("invitation_code", invitationCode)));
    }

    @RequestMapping(value = "/addCannotMoney/{userId}/{money}/{type}", method = RequestMethod.POST)
    @ApiOperation("修改金额")
    @ResponseBody
    public Result addCannotMoney(@PathVariable("userId") Long userId, @PathVariable("money") Double money, @PathVariable("type") Integer type) {
        if (type == 1) {
            userMoneyService.updateMoney(1, userId, BigDecimal.valueOf(money));
            UserMoneyDetails userMoneyDetails = new UserMoneyDetails();
            userMoneyDetails.setMoney(BigDecimal.valueOf(money));
            userMoneyDetails.setUserId(userId);
            userMoneyDetails.setUserType(1);
            userMoneyDetails.setContent("管理端充值：" + money);
            userMoneyDetails.setTitle("管理端充值金额");
            userMoneyDetails.setType(1);
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            userMoneyDetails.setCreateTime(simpleDateFormat.format(new Date()));
            userMoneyDetailsService.save(userMoneyDetails);
        } else {
            userMoneyService.updateMoney(2, userId, BigDecimal.valueOf(money));
            UserMoneyDetails userMoneyDetails = new UserMoneyDetails();
            userMoneyDetails.setMoney(BigDecimal.valueOf(money));
            userMoneyDetails.setUserType(1);
            userMoneyDetails.setUserId(userId);
            userMoneyDetails.setContent("管理端减少：" + money);
            userMoneyDetails.setTitle("管理端减少金额");
            userMoneyDetails.setType(2);
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            userMoneyDetails.setCreateTime(simpleDateFormat.format(new Date()));
            userMoneyDetailsService.save(userMoneyDetails);
        }
        return Result.success();
    }


    @RequestMapping(value = "/selectUserList", method = RequestMethod.GET)
    @ApiOperation("查询所有用户列表")
    @ResponseBody
    public Result selectUserList(Integer page, Integer limit,
                                 @ApiParam("用户id 手机号 昵称 模糊搜索") String phone,
                                 @ApiParam("性别 1男 2女") Integer sex,
                                 @ApiParam("来源") String platform,
                                 @ApiParam("手机终端") String sysPhone,
                                 @ApiParam("状态 1正常 2封禁") Integer status,
                                 Integer isAuthentication,
                                 Integer isPromotion,
                                 Integer isAgent,
                                 String userName,
                                 String invitationCode,
                                 String inviterCode,
                                 Integer isVip,
                                 BigDecimal zhiRate

    ) {
        return Result.success().put("data", userService.selectUserPage(page, limit, phone, sex, platform, sysPhone, status, isAuthentication, isPromotion, isAgent, userName,invitationCode,inviterCode,isVip,zhiRate));
    }


    @RequestMapping(value = "/deleteUserByUserId/{userId}", method = RequestMethod.POST)
    @ApiOperation("删除用户")
    @ResponseBody
    public Result deleteUserByUserId(@PathVariable("userId") Long userId) {
        userService.removeById(userId);
        return Result.success();
    }

    @RequestMapping(value = "/updateUserByUserId", method = RequestMethod.POST)
    @ApiOperation("修改用户")
    @ResponseBody
    public Result updateUserByUserId(@RequestBody UserEntity userEntity) {
        if (StringUtils.isNotBlank(userEntity.getPhone())) {
            int count = userService.count(new QueryWrapper<UserEntity>().eq("phone", userEntity.getPhone()).ne("user_id", userEntity.getUserId()));
            if (count >= 1) {
                return Result.error("当前手机号已存在");
            }
        }

        userService.updateById(userEntity);
        return Result.success();
    }



    @RequestMapping(value = "/updateUserStatusByUserId", method = RequestMethod.GET)
    @ApiOperation("禁用或启用用户")
    @ResponseBody
    public Result updateUserByUserId(Long userId) {
        UserEntity byId = userService.getById(userId);
        if (byId.getStatus().equals(1)) {
            byId.setStatus(2);
        } else {
            byId.setStatus(1);
        }
        userService.updateById(byId);
        return Result.success();
    }


    /**
     * 获取openid
     *
     * @param code 微信code
     * @return openid
     */
    @GetMapping("/openId/{code:.+}/{userId}")
    @ApiOperation("根据code获取openid")
    public Result getOpenid(@PathVariable("code") String code, @PathVariable("userId") Long userId) {
        return userService.getOpenId(code, userId);
    }


    @ApiOperation("修改上下线")
    @PostMapping("upShopState")
    public Result upShopState( Long userId){
        return userService.upShopState(userId);
    }

    @Login
    @GetMapping("/selectTeamUserList")
    @ApiOperation("获取团队列表")
    public Result selectTeamUserList(@LoginUser UserEntity user, Integer page, Integer limit, Integer type) {
        return userService.selectTeamUserList(page, limit, user.getInvitationCode(), type, user.getUserId());
    }

    @GetMapping("/adminSelectTeamUserList")
    @ApiOperation("管理端获取团队列表")
    public Result adminSelectTeamUserList(Integer page, Integer limit, Integer type, String invitationCode, Long userId) {
        return userService.selectTeamUserList(page, limit, invitationCode, type, userId);
    }
}