package com.zdww.agro.portal.mapper;

import com.zdww.agro.portal.model.Video;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

@Mapper
public interface VideoMapper {

    List<Video> videoPage(@Param("preType") String preType,@Param("videoType") String videoType,@Param("fileName") String fileName,@Param("start") int start,@Param("pageSize") int pageSize);

    void insertList(@Param("list") List<Map<String,Object>> list);

    Video getByInitId(@Param("initId") int initId);

    void insert(@Param("video") Video video);

    Video getById(@Param("id") int id);
}
