package com.zdww.agro.portal.service;

import com.zdww.agro.portal.model.Video;

import java.util.List;

public interface VideoService {

    List<Video> videoPage(String preType,String videoType,String fileName,int start,int pageSize);

    void getVideoInfo()throws Exception;

    Video getById(int id);
}
