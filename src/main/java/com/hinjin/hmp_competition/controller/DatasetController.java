package com.hinjin.hmp_competition.controller;

import java.util.List;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.hinjin.hmp_competition.service.DatasetService;
import com.hinjin.hmp_competition.utils.Result;
import com.hinjin.hmp_competition.vo.DatasetDetailVo;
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

    @PostMapping("/datasetDetail")
    public Result<DatasetDetailVo> datasetDetail(Long id) {
        DatasetDetailVo d = datasetService.datasetDetail(id);
        return Result.success(d);
    }

    @PostMapping("/uploadReadme")
    public Result<String> uploadReadme(Long id, @RequestParam("file") MultipartFile file) {
        datasetService.uploadReadme(id, file);
        return Result.success("");
    }

    @PostMapping("/uploadTrainDataset")
    public Result<String> uploadDataset(Long id, Boolean isTrain, @RequestParam("file") MultipartFile file) {
        datasetService.uploadDataset(id, isTrain, file);
        return Result.success("");
    }

    @PostMapping("/getReadme")
    public Result<String> getReadme(Long id) {
        String r = datasetService.getReadme(id);
        return Result.success(r);
    }
}
