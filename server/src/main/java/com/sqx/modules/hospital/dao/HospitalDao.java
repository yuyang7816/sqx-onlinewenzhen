package com.sqx.modules.hospital.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.sqx.modules.hospital.entity.Hospital;
import com.sqx.modules.hospital.entity.LetterCity;
import com.sqx.modules.hospital.vo.HospitalVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author wuchang
 * @since 2022-11-02
 */
@Mapper
public interface HospitalDao extends BaseMapper<Hospital> {

    List<String> getCityList(@Param("letter") String letter);

    List<LetterCity> getLetter();

    IPage<HospitalVo> getHospitalList(@Param("pages") Page<HospitalVo> pages, @Param("hospitalVo") HospitalVo hospitalVo);
}
