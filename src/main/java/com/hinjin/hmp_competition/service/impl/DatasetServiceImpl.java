package com.hinjin.hmp_competition.service.impl;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.hinjin.hmp_competition.entity.Dataset;
import com.hinjin.hmp_competition.entity.User;
import com.hinjin.hmp_competition.entity.Dataset.DatasetStatus;
import com.hinjin.hmp_competition.entity.User.Authority;
import com.hinjin.hmp_competition.mapper.DatasetMapper;
import com.hinjin.hmp_competition.mapper.UserMapper;
import com.hinjin.hmp_competition.service.DatasetService;
import com.hinjin.hmp_competition.utils.BusinessException;
import com.hinjin.hmp_competition.utils.ResultCode;
import com.hinjin.hmp_competition.utils.UserContext;
import com.hinjin.hmp_competition.vo.DatasetVo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DatasetServiceImpl implements DatasetService {

    private final DatasetMapper datasetMapper;
    private final UserMapper userMapper;

    @Value("${file.path}")
    private String path;

    @Override
    public List<DatasetVo> getDatasets() {
        List<Dataset> datasets = datasetMapper.select();
        List<Authority> authorities = new ArrayList<>();
        authorities.add(Authority.SUPER_ADMIN);
        authorities.add(Authority.ADMIN);
        List<User> admins = userMapper.selectByAuthority(authorities);
        List<DatasetVo> result = new ArrayList<>();
        for (Dataset d : datasets)
            for (User u : admins)
                if (d.getOperactorId().equals(u.getId()))
                    result.add(toVo(d, u));
        return result;

    }

    @Override
    public String addDataset(String name) {
        Authority authority = UserContext.getAuthority();
        if (authority == null || authority.equals(Authority.USER))
            throw new BusinessException(ResultCode.AUTHORITY_LACK);
        Dataset sameNameDataset = datasetMapper.selectByName(name);
        if (sameNameDataset != null)
            throw new BusinessException(ResultCode.DATASET_NAME_EXIST);
        Dataset dataset = Dataset.builder()
                .name(name)
                .status(DatasetStatus.PRIVATE)
                .operactorId(UserContext.getId())
                .build();
        Long id = datasetMapper.insert(dataset);
        if (id == 0)
            throw new BusinessException(ResultCode.DATABASE_ERROR);
        String datasetPath = path + "/dataset/" + dataset.getId() + "/";
        File dir = new File(datasetPath);
        if (!dir.exists())
            dir.mkdirs();
        return "success";
    }

    public DatasetVo toVo(Dataset d, User u) {
        return DatasetVo.builder()
                .id(d.getId())
                .name(d.getName())
                .createTime(d.getCreateTime())
                .updateTime(d.getUpdateTime())
                .status(d.getStatus())
                .operator(u.getName())
                .build();
    }

}
