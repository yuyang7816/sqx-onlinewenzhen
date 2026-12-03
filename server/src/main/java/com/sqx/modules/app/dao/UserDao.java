package com.sqx.modules.app.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.modules.app.entity.UserEntity;
import com.sqx.modules.app.form.UserVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * 用户
 */
@Mapper
public interface UserDao extends BaseMapper<UserEntity> {


    IPage<UserEntity> selectUserPage(Page<UserEntity> page, String search, Integer sex, String platform, String sysPhone, Integer status, Integer isAuthentication, Integer isPromotion, Integer isAgent, String userName, String invitationCode, String inviterCode, Integer isVip, BigDecimal zhiRate);

    int queryInviterCount(@Param("inviterCode") String inviterCode);





    int insertUser(UserEntity userEntity);




    List<UserEntity> getUserByCityRider(String city);

    int updateAuthentication(Long userId);

    UserEntity queryAgentUser(String province, String city, String district);

    IPage<UserVO> selectTeamUserList(Page<Map<String,Object>> page, @Param("invitationCode") String invitationCode, @Param("type") Integer type, @Param("userId") Long userId);

    IPage<Map<String,Object>> selectTeamUserList2(Page<Map<String,Object>> page,@Param("type") Integer type,@Param("userId") Long userId);

    void decrBalance(@Param("userId") Long userId, BigDecimal amount);
}
