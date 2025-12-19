package com.zdww.agro.manager.remoteHystrix;

import com.github.structlog4j.ILogger;
import com.github.structlog4j.SLoggerFactory;
import com.zdww.agro.manager.client.DataSyncClient;
import com.zdww.agro.manager.dto.*;
import org.apache.http.HttpEntity;

import java.util.List;
import java.util.Map;

/**
 * @ClassName DataSyncRemoteHystrix
 * @Description: TODO
 * @Author xuzil
 * @Date 2021/7/26
 * @Version V1.0
 **/

public class DataSyncRemoteHystrix implements DataSyncClient {
    static final ILogger logger = SLoggerFactory.getLogger(DataSyncRemoteHystrix.class);
    @Override
    public Map<String, Object> addOrUpdateDepartmentBatch(List<DepartmentAddDTO> userList) {
        return null;
    }

    @Override
    public Map<String, Object> accountAdd(List<ThirdUserAddDTO> userList) {
        return null;
    }

    @Override
    public Map<String, Object> addOrUpdateMenuBatch(List<SysMenuDTO> userList) {
        return null;
    }

    @Override
    public Map<String, Object> addOrUpdateRoleBatch(List<ThirdRoleAddDTO> userList) {
        return null;
    }

    @Override
    public Map<String, Object> addOrUpdateUserGroup(List<UserGroup> userList) {
        return null;
    }

    @Override
    public Map<String, Object> bindAppWithUserName(List<UserBindAppDTO> userList) {
        return null;
    }

    @Override
    public Map<String, Object> deleteDeptByCode(String code) {
        return null;
    }

    @Override
    public Map<String, Object> deleteMenuByMenuId(String menuId) {
        return null;
    }

    @Override
    public Map<String, Object> deleteRoleByRoleCode(String roleCode) {
        return null;
    }

    @Override
    public Map<String, Object> deleteUserByUserName(String userName) {
        return null;
    }

    @Override
    public Map<String, Object> deleteUserGroupByCode(String groupCode) {
        return null;
    }

    @Override
    public Map<String, Object> getAppByUserName(String userName) {
        return null;
    }

    @Override
    public Object addOrUpdateUserToken(ThirdUserTokenAddDTO thirdUserTokenAddDTO) {
        return null;
    }

    @Override
    public Map<String, Object> deleteUserToken(String userName) {
        return null;
    }
}
