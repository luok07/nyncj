package com.zdww.agro.fileCenter.mapper;

import com.zdww.agro.fileCenter.entity.FileM3u8Log;
import org.apache.ibatis.annotations.Mapper;

/**
 * This class is for xxxx.
 *
 * @author shiwanhong
 * @since 2022/9/1 9:01
 */
@Mapper
public interface FileM3u8LogMapper {


    void insertM3u8Log(FileM3u8Log fileM3u8Log);

    void updateM3u8Log(FileM3u8Log fileM3u8Log);

    void deleteByFileId(String fileId);

    FileM3u8Log selectM3u8LogByFileId(String fileId);
}
