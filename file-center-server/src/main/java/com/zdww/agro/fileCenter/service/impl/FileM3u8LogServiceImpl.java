package com.zdww.agro.fileCenter.service.impl;

import com.zdww.agro.fileCenter.mapper.FileM3u8LogMapper;
import com.zdww.agro.fileCenter.service.IFileM3u8LogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * This class is for xxxx.
 *
 * @author shiwanhong
 * @since 2022/9/1 9:00
 */
@Service
public class FileM3u8LogServiceImpl implements IFileM3u8LogService {

    @Autowired
    private FileM3u8LogMapper fileM3u8LogMapper;

    @Override
    public void deleteByFileId(String fileId) {
        fileM3u8LogMapper.deleteByFileId(fileId);
    }
}
