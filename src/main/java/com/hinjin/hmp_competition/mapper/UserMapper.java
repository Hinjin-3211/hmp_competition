package com.hinjin.hmp_competition.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import com.hinjin.hmp_competition.entity.User;
import com.hinjin.hmp_competition.entity.User.Authority;

@Mapper
public interface UserMapper {

    @Select("select * from user where id = #{id};")
    public User selectById(@Param("id") Long id);

    public List<User> selectByAuthority(@Param("authority") List<Authority> authority);

    public User selectByName(@Param("name") String name);

    public User selectByEmail(@Param("email") String email);

    public User selectByPhone(@Param("phone") String phone);

    public void insert(User user);

    public List<User> selectByEmailOrPhoneOrName(
            @Param("email") String email,
            @Param("phone") String phone,
            @Param("name") String name);

}
