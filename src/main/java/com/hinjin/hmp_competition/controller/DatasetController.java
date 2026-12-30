package com.hinjin.hmp_competition.controller;

import java.util.List;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hinjin.hmp_competition.service.DatasetService;
import com.hinjin.hmp_competition.utils.Result;
import com.hinjin.hmp_competition.vo.DatasetVo;

import lombok.RequiredArgsConstructor;

/**
 * 数据集相关模块接口
 * DatasetController
 */
@RequestMapping("/api/dataset")
@RestController
@RequiredArgsConstructor
public class DatasetController {

    private final DatasetService datasetService;

    /**
     * 获取所有数据集相关信息
     * 
     * @return 所有数据集基础信息，一个数组
     */
    @PostMapping("/getDatasets")
    public Result<List<DatasetVo>> getDatasets() {
        List<DatasetVo> result = datasetService.getDatasets();
        return Result.success(result);
    }

    @PostMapping("/addDataset")
    public Result<String> addDatasets(String name) {
        String r = datasetService.addDataset(name);
        return Result.success(r);
    }
}
