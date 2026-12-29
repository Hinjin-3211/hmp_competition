package com.hinjin.hmp_competition.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.hinjin.hmp_competition.entity.Dataset;
import com.hinjin.hmp_competition.entity.User;
import com.hinjin.hmp_competition.entity.User.Authority;
import com.hinjin.hmp_competition.mapper.DatasetMapper;
import com.hinjin.hmp_competition.mapper.UserMapper;
import com.hinjin.hmp_competition.service.DatasetService;
import com.hinjin.hmp_competition.vo.DatasetVo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DatasetServiceImpl implements DatasetService {

    private final DatasetMapper datasetMapper;
    private final UserMapper userMapper;

    @Override
    public List<DatasetVo> getDatasets() {
        List<Dataset> datasets = datasetMapper.select();
        List<Authority> authorities = new ArrayList<>();
        authorities.add(Authority.SUPER_ADMIN);
        authorities.add(Authority.ADMIN);
        List<User> admins = userMapper.selectByAuthority(authorities);
        List<DatasetVo> result = new ArrayList<>();
        System.out.println(admins.get(0));
        System.out.println(datasets.get(0));
        for (Dataset d : datasets)
            for (User u : admins)
                if (d.getOperatorId().equals(u.getId()))
                    result.add(toVo(d, u));
        System.out.println(result);
        return result;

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
