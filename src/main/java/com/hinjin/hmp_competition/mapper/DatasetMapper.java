package com.hinjin.hmp_competition.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.hinjin.hmp_competition.entity.Dataset;

@Mapper
public interface DatasetMapper {

    public List<Dataset> select();

}
