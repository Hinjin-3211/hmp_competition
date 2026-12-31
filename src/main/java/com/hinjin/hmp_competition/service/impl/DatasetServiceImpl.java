package com.hinjin.hmp_competition.service.impl;

import java.io.File;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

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
import com.hinjin.hmp_competition.vo.DatasetDetailVo;
import com.hinjin.hmp_competition.vo.DatasetVo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DatasetServiceImpl implements DatasetService {

    private final DatasetMapper datasetMapper;
    private final UserMapper userMapper;
    @Value("${file.path}")
    private String filePath;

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
                    result.add(toDatasetVo(d, u));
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

    @Override
    public DatasetDetailVo datasetDetail(Long id) {
        Dataset d = datasetMapper.selectById(id);
        if (d == null)
            throw new BusinessException(ResultCode.DATASET_NOT_EXIST);
        User creator = userMapper.selectById(d.getOperactorId()); // 创建数据集的人
        User searcher = userMapper.selectById(UserContext.getId()); // 想查看数据集的人
        if (creator == null)
            throw new BusinessException(ResultCode.USER_NOT_EXIST);
        if (!searcher.getAuthority().equals(Authority.SUPER_ADMIN) // 看数据集的人不是管理员
                && d.getStatus().equals(DatasetStatus.PRIVATE) // 数据集私有状态
                && !d.getOperactorId().equals(searcher.getId()) // 不是本人
        )
            throw new BusinessException(ResultCode.NO_AUTHORITY);
        return toDatasetDetailVo(d, creator);
    }

    public DatasetDetailVo toDatasetDetailVo(Dataset d, User operactor) {
        return DatasetDetailVo.builder()
                .id(d.getId())
                .name(d.getName())
                .status(d.getStatus())
                .createTime(d.getCreateTime())
                .updateTime(d.getUpdateTime())
                .operactor(operactor.getName())
                .operactorId(d.getOperactorId())
                .isPilelineExist(d.getIsPilelineExist())
                .isTrainDatasetExist(d.getIsTrainDatasetExist())
                .isTestDatasetExist(d.getIsTestDatasetExist())
                .isReadmeExist(d.getIsReadmeExist())
                .build();
    }

    public DatasetVo toDatasetVo(Dataset d, User u) {
        return DatasetVo.builder()
                .id(d.getId())
                .name(d.getName())
                .createTime(d.getCreateTime())
                .updateTime(d.getUpdateTime())
                .status(d.getStatus())
                .operator(u.getName())
                .build();
    }

    @Override
    public void uploadReadme(Long id, MultipartFile file) {
        Path baseDir = Paths.get(filePath, "dataset", String.valueOf(id))
                .toAbsolutePath()
                .normalize();
        Path target = baseDir.resolve("readme.md");
        try {
            Files.createDirectories(baseDir);
            InputStream in = file.getInputStream();
            Files.copy(in, target, StandardCopyOption.REPLACE_EXISTING);
        } catch (Exception e) {
            throw new BusinessException(ResultCode.IO_ERROR);
        }
        datasetMapper.update(
                Dataset.builder()
                        .id(id)
                        .isReadmeExist(1)
                        .build());
    }

    @Override
    public String getReadme(Long id) {
        // 权限检查
        Dataset d = datasetMapper.selectById(id);
        if (d == null)
            throw new BusinessException(ResultCode.DATASET_NOT_EXIST);
        User creator = userMapper.selectById(d.getOperactorId()); // 创建数据集的人
        User searcher = userMapper.selectById(UserContext.getId()); // 想查看数据集的人
        if (creator == null)
            throw new BusinessException(ResultCode.USER_NOT_EXIST);
        if (!searcher.getAuthority().equals(Authority.SUPER_ADMIN) // 看数据集的人不是管理员
                && d.getStatus().equals(DatasetStatus.PRIVATE) // 数据集私有状态
                && !d.getOperactorId().equals(searcher.getId()) // 不是本人
        )
            throw new BusinessException(ResultCode.NO_AUTHORITY);
        // 获取文件返回字符串
        Path target = Paths.get(filePath, "dataset", String.valueOf(id), "readme.md")
                .toAbsolutePath().normalize();
        if (!Files.exists(target)) {
            throw new BusinessException(ResultCode.FILE_NOT_EXIST);
        }
        try {
            String content = Files.readString(target, StandardCharsets.UTF_8);
            return content;
        } catch (Exception e) {
            throw new BusinessException(ResultCode.IO_ERROR);
        }
    }

    @Override
    public String uploadDataset(Long id, Boolean isTrain, MultipartFile file) {
        String lastPath = isTrain ? "train" : "test";
        Path baseDir = Paths.get(filePath, "dataset", String.valueOf(id), lastPath)
                .toAbsolutePath()
                .normalize();
        String originalName = file.getOriginalFilename();
        String suffix = "";
        if (originalName != null && originalName.contains(".")) {
            suffix = originalName.substring(originalName.lastIndexOf("."));
        }
        Path target = baseDir.resolve("train" + suffix);
        try {
            Files.createDirectories(baseDir);
            InputStream in = file.getInputStream();
            Files.copy(in, target, StandardCopyOption.REPLACE_EXISTING);
        } catch (Exception e) {
            throw new BusinessException(ResultCode.IO_ERROR);
        }
        return "";
    }

}
