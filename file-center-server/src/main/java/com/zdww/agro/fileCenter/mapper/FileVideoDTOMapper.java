package com.zdww.agro.fileCenter.mapper;

import com.zdww.agro.fileCenter.dto.FileVideoDTO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * This class is for xxxx.
 *
 * @author shiwanhong
 * @since 2022/8/16 10:56
 */
@Mapper
public interface FileVideoDTOMapper {

    List<FileVideoDTO> getVideoList(@Param("fileName")String fileName, @Param("paraId")String paraId, @Param("pageStart")Integer pageStart, @Param("pageSize")Integer pageSize);


    int getVideoTotal(@Param("fileName")String fileName, @Param("paraId")String paraId);


}
