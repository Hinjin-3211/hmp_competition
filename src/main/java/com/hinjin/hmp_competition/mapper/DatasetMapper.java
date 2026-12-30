package com.hinjin.hmp_competition.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.hinjin.hmp_competition.entity.Dataset;

@Mapper
public interface DatasetMapper {

    public List<Dataset> select();

    public Dataset selectByName(@Param("name") String name);

    public Long insert(Dataset dataset);

}
