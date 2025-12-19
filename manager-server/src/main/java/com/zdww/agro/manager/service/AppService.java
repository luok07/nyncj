package com.zdww.agro.manager.service;
import com.zdww.agro.manager.model.App;

import java.util.List;
import java.util.Map;

public interface AppService {


    List<App> getAppList(int start, int pageSize, String name);

    int add(App app);

    void update(App app);

    void lockApplication(Integer id);

    void unLockApplication(Integer id);

    void delete(int id);

    int uniqueName(String name);

    Map<String,Object> findByClientId(String clientId);
}
