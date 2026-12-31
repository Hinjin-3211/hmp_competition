package com.hinjin.hmp_competition.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import com.hinjin.hmp_competition.entity.Dataset;

@Mapper
public interface DatasetMapper {

    public int update(Dataset dataset);

    public List<Dataset> select();

    public Dataset selectByName(@Param("name") String name);

    public Long insert(Dataset dataset);

    @Select("select * from dataset where id = #{id};")
    public Dataset selectById(@Param("id") Long id);

}
