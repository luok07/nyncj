package com.zdww.agro.bi.core.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zdww.agro.bi.core.entity.FileInfo;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface FileInfoMapper extends BaseMapper<FileInfo> {

  FileInfo getOne(String fileKey);

  void save(FileInfo fileInfo);
}
