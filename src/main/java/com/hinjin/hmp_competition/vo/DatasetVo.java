package com.hinjin.hmp_competition.vo;

import java.time.LocalDateTime;

import com.hinjin.hmp_competition.entity.Dataset.DatasetStatus;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 前端对于所有数据集粗略数据的相应格式，6属性
 * DatasetVo
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DatasetVo {
    private Long id;
    private String name;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private DatasetStatus status;
    private String operator;

}
