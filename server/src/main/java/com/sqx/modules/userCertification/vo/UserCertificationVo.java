package com.sqx.modules.userCertification.vo;

import com.sqx.modules.doctorMoney.entity.DoctorMoney;
import com.sqx.modules.userCertification.entity.UserCertification;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

@Data
public class UserCertificationVo extends UserCertification implements Serializable {
    private static final long serialVersionUID = 1L;
    /**
     * 科室名称
     */
    private String departmentName;
    /**
     * 医院名称
     */
    private String hospitalName;
    /**
     * 医院等级
     */
    private String hospitalLevel;
    /**
     * 评分
     */
    private Double finalScore;
    /**
     * 服务人数
     */
    private int serviceCount;
    /**
     * 接单状态:0下线 1上线
     */
    private int shopState;
    /**
     * 全部最低价格
     */
    private BigDecimal minMoney;
    /**
     * 最低价格id
     */
    private Long serviceId;

    /**
     * 图文最低价格
     */
    private BigDecimal imageMinMoney;
    /**
     * 电话最低价格
     */
    private BigDecimal phoneMinMoney;

    /**
     * 医院纬度
     */
    private Double hospitalLat;

    /**
     * 医院经度
     */
    private Double hospitalLng;

    /**
     * 距离
     */
    private Double distance;

    /**
     * 是否关注
     */
    private Boolean follow;

    /**
     * 评价最多的标签列表
     */
    private List<String> evaluateTagList;

    /**
     * 医生开通的服务列表
     */
    List<DoctorMoney> doctorMoneyList;
}
