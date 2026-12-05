package com.daisy.lotterysystem.dao.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserMapper {
    /**
     * 查询邮箱使用人数
     * @param email
     * @return
     */

    @Select("select count(*) from user where email = #{email}")
    int countByMail(@Param("email") String email);
}
