package com.hinjin.hmp_competition.entity;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 数据库表dataset的映射
 * Dataset
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Dataset {
    private Long id;
    private String name;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private DatasetStatus status;
    private Long operactorId;
    private Integer isReadmeExist;
    private Integer isTrainDatasetExist;
    private Integer isTestDatasetExist;
    private Integer isPilelineExist;

    public enum DatasetStatus {
        PRIVATE, PUBLIC
    }

}
