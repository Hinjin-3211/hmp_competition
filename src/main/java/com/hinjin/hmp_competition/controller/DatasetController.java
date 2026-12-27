package com.hinjin.hmp_competition.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hinjin.hmp_competition.utils.Result;

@RequestMapping("/api/dataset")
@RestController
public class DatasetController {

    @PostMapping("/getDatasets")
    public Result<String> getDatasets() {
        return Result.success("get!!");
    }
}
