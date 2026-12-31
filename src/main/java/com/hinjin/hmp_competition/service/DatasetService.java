package com.hinjin.hmp_competition.service;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.hinjin.hmp_competition.vo.DatasetDetailVo;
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

    /**
     * 返回一个数据集的详细信息，私有只有自己和超管知道，公开任何人都可以看
     * 
     * @param id 数据集的id
     * @return 数据集的详细信息
     */
    public DatasetDetailVo datasetDetail(Long id);

    public void uploadReadme(Long id, MultipartFile file);

    public String getReadme(Long id);

    public String uploadDataset(Long id, Boolean isTrain, MultipartFile file);
}
