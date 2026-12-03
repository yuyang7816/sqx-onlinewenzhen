package com.sqx.modules.shopping.dao;


import com.sqx.modules.shopping.entity.SelfGoods;
import org.apache.ibatis.annotations.Param;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public interface GoodsJpaRepository extends JpaRepository<SelfGoods, Long> {

    //条件查询带分页
    Page<SelfGoods> findAll(Specification<SelfGoods> specification, Pageable pageable);

    List<SelfGoods> findAll(Specification<SelfGoods> specification);

    @Query(nativeQuery = true,value = "select * from self_goods where id=:id ")
    SelfGoods selectById(@Param("id")Long id);


    @Transactional
    @Modifying
    @Query(nativeQuery = true,value = " update self_goods set circle_show=:circleShow, group_plan_id =:circleId where id=:id ")
    int updateGoodCircleShow(@Param("circleShow")Integer circleShow,@Param("id")Long id,@Param("circleId")Integer circleId);

}
