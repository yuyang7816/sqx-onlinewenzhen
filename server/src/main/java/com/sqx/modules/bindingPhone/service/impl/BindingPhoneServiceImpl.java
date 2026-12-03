package com.sqx.modules.bindingPhone.service.impl;

import com.aliyun.dyplsapi20170525.Client;
import com.aliyun.dyplsapi20170525.models.*;
import com.aliyun.tea.TeaException;
import com.aliyun.teaopenapi.models.Config;
import com.aliyun.teautil.Common;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.sqx.modules.app.entity.UserEntity;
import com.sqx.modules.app.service.UserService;
import com.sqx.modules.bindingPhone.entity.BindingPhone;
import com.sqx.modules.bindingPhone.dao.BindingPhoneDao;
import com.sqx.modules.bindingPhone.service.IBindingPhoneService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.modules.common.service.CommonInfoService;
import com.sqx.modules.indent.entity.Indent;
import com.sqx.modules.indent.service.IIndentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.sqx.common.utils.Result;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * 号码绑定 服务实现类
 *
 * @author wuChang
 * @since 2023-09-18
 */
@Service
public class BindingPhoneServiceImpl extends ServiceImpl<BindingPhoneDao, BindingPhone> implements IBindingPhoneService {
    @Autowired
    private CommonInfoService commonInfoService;
    @Autowired
    private UserService userService;
    @Autowired
    private IIndentService indentService;


    @Override
    public IPage<BindingPhone> getBindingPhoneList(Integer page, Integer limit, BindingPhone bindingPhone) {
        Page<BindingPhone> pages;
        if (page != null && limit != null) {
            pages = new Page<>(page, limit);
        } else {
            pages = new Page<>();
            pages.setSize(-1);
        }
        return baseMapper.selectPage(pages, new QueryWrapper<>(bindingPhone).orderByDesc("create_time"));
    }


    //初始化连接配置
    public Client createClient() throws Exception {
        String accessKeyId = commonInfoService.findOne(386).getValue();
        String accessKeySecret = commonInfoService.findOne(387).getValue();
        Config config = new Config()
                // 必填，您的 AccessKey ID
                .setAccessKeyId(accessKeyId)
                // 必填，您的 AccessKey Secret
                .setAccessKeySecret(accessKeySecret);
        // Endpoint 请参考 https://api.aliyun.com/product/Dyplsapi
        config.endpoint = "dyplsapi.aliyuncs.com";
        return new Client(config);
    }

    /**
     * 绑定手机号
     *
     * @param indentId 订单id
     * @return
     */
    @Override
    public Result bindAxbPhone(Long indentId) {
        Indent indent = indentService.getById(indentId);
        UserEntity userEntity = userService.getById(indent.getUserId());
        UserEntity riderEntity = userService.getById(indent.getRiderUserId());
        try {
            Client client = createClient();
            String poolKey = commonInfoService.findOne(382).getValue();
            BindAxbRequest bindAxbRequest = new BindAxbRequest();
            bindAxbRequest.setPoolKey(poolKey);
            bindAxbRequest.setPhoneNoA(userEntity.getPhone());
            bindAxbRequest.setPhoneNoB(riderEntity.getPhone());
            int restrict = Integer.parseInt(commonInfoService.findOne(356).getValue());
            if (restrict == 1) {
                bindAxbRequest.setCallRestrict("CONTROL_AX_DISABLE");
            } else if (restrict == 2) {
                bindAxbRequest.setCallRestrict("CONTROL_BX_DISABLE");
            }
            String value = commonInfoService.findOne(418).getValue();
            if ("是".equals(value)) {
                bindAxbRequest.setIsRecordingEnabled(true);
            }
            String phoneEffective = commonInfoService.findOne(349).getValue();
            DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            LocalDateTime expirationTime = LocalDateTime.now().plusHours(Integer.parseInt(phoneEffective.split(",")[0]));

            //电话咨询有效时长
            bindAxbRequest.setExpiration(expirationTime.format(fmt));
            BindAxbResponse bindAxbResponse = client.bindAxb(bindAxbRequest);
            BindAxbResponseBody body = bindAxbResponse.getBody();
            String code = body.getCode();
            if ("OK".equals(code)) {
                BindingPhone bindingPhone = new BindingPhone();
                bindingPhone.setUserId(userEntity.getUserId());
                bindingPhone.setRiderUserId(riderEntity.getUserId());
                bindingPhone.setUserPhone(userEntity.getPhone());
                bindingPhone.setRiderPhone(riderEntity.getPhone());
                bindingPhone.setCreateTime(LocalDateTime.now());
                bindingPhone.setIndentNumber(indent.getIndentNumber());
                bindingPhone.setUnbindingTime(expirationTime);
                BindAxbResponseBody.BindAxbResponseBodySecretBindDTO secretBindDTO = body.getSecretBindDTO();
                bindingPhone.setSecretNo(secretBindDTO.getSecretNo());
                bindingPhone.setSubsId(secretBindDTO.getSubsId());
                bindingPhone.setIndentId(indentId);
                baseMapper.insert(bindingPhone);
                return Result.success().put("data", secretBindDTO.getSecretNo());
            } else {
                return Result.error("获取手机号失败," + body.getMessage());
            }
        } catch (TeaException error) {
            // 如有需要，请打印 error
            Common.assertAsString(error.message);
        } catch (Exception _error) {
            TeaException error = new TeaException(_error.getMessage(), _error);
            // 如有需要，请打印 error
            Common.assertAsString(error.message);
        }
        return Result.error("获取手机号失败");
    }

    /**
     * 解绑手机
     *
     * @param indentId
     * @return
     */
    @Override
    public Result unbindPhone(Long indentId) {
        BindingPhone bindingPhone = baseMapper.selectOne(new QueryWrapper<BindingPhone>().eq("indent_id", indentId));
        if (bindingPhone == null) {
            return Result.success("号码未使用,无需解绑");
        }
        try {
            Client client = createClient();
            String poolKey = commonInfoService.findOne(382).getValue();
            UnbindSubscriptionRequest request = new UnbindSubscriptionRequest();
            request.setPoolKey(poolKey);
            request.setSubsId(bindingPhone.getSubsId());
            request.setSecretNo(bindingPhone.getSecretNo());

            UnbindSubscriptionResponse response = client.unbindSubscription(request);
            UnbindSubscriptionResponseBody body = response.getBody();
            if ("OK".equals(body.getCode())) {
                baseMapper.deleteById(bindingPhone.getBindingId());
                return Result.success().put("data", body.getMessage());
            }
        } catch (TeaException error) {
            // 如有需要，请打印 error
            Common.assertAsString(error.message);
        } catch (Exception _error) {
            TeaException error = new TeaException(_error.getMessage(), _error);
            // 如有需要，请打印 error
            Common.assertAsString(error.message);
        }
        return Result.error("解绑失败");
    }

    /**
     * @param userId
     * @param indentId
     * @return
     */
    @Override
    public Result getDoctorPhone(Long userId, Long indentId) {
        Indent indent = indentService.getById(indentId);
        if (indent.getIndentType() != 2) {
            return Result.error("当前订单类型不支持电话联系");
        }
        if (indent.getIndentStatus() != 2) {
            return Result.error("订单已完成或取消,无法获取手机号");
        }
        if (userId != null) {
            if (!indent.getRiderUserId().equals(userId)) {
                return Result.error("您无权操作当前订单");
            }
        }
        UserEntity userEntity = userService.getById(indent.getUserId());
        UserEntity riderEntity = userService.getById(indent.getRiderUserId());
        BindingPhone bindingPhone = baseMapper.selectOne(new QueryWrapper<BindingPhone>().eq("user_phone", userEntity.getPhone()).eq("rider_phone", riderEntity.getPhone()));
        if (bindingPhone == null) {
            return bindAxbPhone(indentId);
        } else {
            return Result.success().put("data", bindingPhone.getSecretNo());
        }
    }
}
