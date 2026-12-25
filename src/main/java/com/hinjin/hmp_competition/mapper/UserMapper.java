package com.hinjin.hmp_competition.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import com.hinjin.hmp_competition.entity.User;

@Mapper
public interface UserMapper {

    @Select("select * from user where name = #{name}")
    public User selectByName(@Param("name") String name);

}
