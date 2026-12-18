package com.daisy.lotterysystem.dao.mapper;

import com.daisy.lotterysystem.dao.dataobject.PrizeDO;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface PrizeMapper {
    @Insert("insert into prize (name,image_url,price,description) values (#{name},#{imageUrl},#{price},#{description})")
    @Options(useGeneratedKeys = true, keyProperty = "id", keyColumn = "id")
    int insert(PrizeDO prizeDO);


    @Select("select count(1) from prize")
    int count();


    @Select("select * from prize order by id desc limit #{offset},#{pageSize}")
    List<PrizeDO> selectPriceList(@Param("offset") Integer offset, @Param("pageSize")  Integer pageSize);
}
