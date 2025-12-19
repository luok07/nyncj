package com.zdww.agro.manager.service;

import com.zdww.agro.manager.model.SyncAcctRel;

import java.util.Map;

public interface SyncAcctRelService {

    /**
     * 新增
     * @param syncAcctRel
     * @return
     */
    void addSyncAcctRel(SyncAcctRel syncAcctRel);

    /**
     * 删除
     * @param userAcctId
     * @param syncUserAcctId
     * @return
     */
    void delBindRel(String userAcctId, String syncUserAcctId) throws Exception;

}
