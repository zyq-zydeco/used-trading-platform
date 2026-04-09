package com.example.usedtradingplatform.mapper;

import com.example.usedtradingplatform.entity.User;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface UserMapper {

    @Select("SELECT * FROM user WHERE id = #{id}")
    User findById(Long id);

    @Select("SELECT * FROM user WHERE username = #{username}")
    User findByUsername(String username);

    @Select("SELECT * FROM user WHERE phone = #{phone}")
    User findByPhone(String phone);

    @Insert("INSERT INTO user(username, password, phone, avatar, address, role) " +
            "VALUES(#{username}, #{password}, #{phone}, #{avatar}, #{address}, #{role})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(User user);

    @Update("UPDATE user SET password=#{password}, phone=#{phone}, avatar=#{avatar}, " +
            "address=#{address}, points=#{points}, publish_count=#{publishCount}, " +
            "sold_count=#{soldCount}, status=#{status}, last_login_time=#{lastLoginTime} WHERE id=#{id}")
    int update(User user);

    @Update("UPDATE user SET last_login_time = #{lastLoginTime} WHERE id = #{id}")
    int updateLastLoginTime(@Param("id") Long id, @Param("lastLoginTime") java.time.LocalDateTime time);

    @Select("SELECT * FROM user WHERE role = 'user'")
    List<User> findAllUsers();

    @Select("SELECT COUNT(*) FROM user WHERE role = 'user'")
    int countUsers();

    @Delete("DELETE FROM user")
    int deleteAllUsers();
}