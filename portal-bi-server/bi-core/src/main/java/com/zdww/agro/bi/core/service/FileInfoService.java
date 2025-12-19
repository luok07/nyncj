package com.zdww.agro.bi.core.service;

import com.zdww.agro.bi.core.entity.FileInfo;
import com.zdww.agro.bi.core.mapper.FileInfoMapper;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import java.io.IOException;

@Service
public class FileInfoService extends BasicServiceImpl<FileInfoMapper, FileInfo> {

  public FileInfo findByKey(String key) {
    return baseMapper.getOne(key);
  }

  public FileInfo store(byte[] bytes, Long size, String contentType, String originalFilename)
      throws IOException {
    FileInfo fileInfo = new FileInfo();
    String key = DigestUtils.md5DigestAsHex(bytes);
    key += originalFilename.substring(originalFilename.lastIndexOf("."));
    FileInfo byKey = this.findByKey(key);
    if (byKey != null) {
      return byKey;
    }
    fileInfo.setFileKey(key);
    fileInfo.setSize(size);
    fileInfo.setName(originalFilename);
    fileInfo.setType(contentType);
    fileInfo.setFile(bytes);
    baseMapper.save(fileInfo);
    return fileInfo;
  }
}
