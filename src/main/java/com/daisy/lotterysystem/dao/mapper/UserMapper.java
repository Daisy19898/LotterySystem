package com.daisy.lotterysystem.dao.mapper;

import com.daisy.lotterysystem.dao.dataobject.Encrypt;
import com.daisy.lotterysystem.dao.dataobject.UserDO;
import com.daisy.lotterysystem.service.dto.UserLoginDTO;
import jakarta.validation.constraints.NotBlank;
import org.apache.ibatis.annotations.*;

@Mapper
public interface UserMapper {
    /**
     * 查询邮箱使用人数
     * @param email
     * @return
     */

    @Select("select count(*) from user where email = #{email}")
    int countByMail(@Param("email") String email);

    @Select("select count(*) from user where phone_number = #{phoneNumber}")
    int countByPhoneNumber(@Param("phoneNumber") Encrypt phoneNumber);

    @Insert("insert into user (user_name, email, phone_number, identity, password) " +
            "values (#{userName}, #{email}, #{phoneNumber}, #{identity}, #{password})")
    @Options(useGeneratedKeys = true, keyProperty = "id", keyColumn = "id")
    void insert(UserDO userDO);

    @Select("select * from user where email = #{loginName}")
    UserDO selectByMail(String loginName);

    @Select("select * from user where phone_number = #{encrypt}")
    UserDO selectByPhoneNumber(Encrypt encrypt);
}
