package com.hinjin.hmp_competition.vo;

import java.time.LocalDateTime;

import com.hinjin.hmp_competition.entity.Dataset.DatasetStatus;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DatasetDetailVo {
    private Long id;
    private String name;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private DatasetStatus status;
    private Long operactorId;
    private String operactor;
    private Integer isReadmeExist;
    private Integer isTrainDatasetExist;
    private Integer isTestDatasetExist;
    private Integer isPilelineExist;
}
