package com.zdww.agro.manager.dao;

import com.zdww.agro.manager.model.App;
import com.zdww.agro.manager.utils.MyMapper;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface AppMapper extends MyMapper<App> {

    List<App> selectAppList(int start, int pageSize, String name);

    void updateApp(App app);

    Map<String, Object>  findByClientId(String clientId);
}
