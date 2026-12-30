package com.hinjin.hmp_competition.service;

import java.util.List;

import com.hinjin.hmp_competition.vo.DatasetVo;

/**
 * 数据集模块功能实现
 * DatasetService
 */
public interface DatasetService {

    /**
     * 获取所有的数据集，额外需要将操作者id修改为操作者
     * 
     * @return 一个数组，代表每一个数据集
     */
    public List<DatasetVo> getDatasets();

    /**
     * 添加一个数据集，一开始只要给一个不重复名字就可以了。只有管理员才有权利
     * 
     * @param name 数据集名称，不可重复
     * @return
     */
    public String addDataset(String name);
}
