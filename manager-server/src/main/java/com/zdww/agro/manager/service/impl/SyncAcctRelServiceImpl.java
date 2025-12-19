package com.zdww.agro.manager.service.impl;

import com.zdww.agro.manager.dao.SyncAcctRelDao;
import com.zdww.agro.manager.model.SyncAcctRel;
import com.zdww.agro.manager.service.SyncAcctRelService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service(value ="SyncAcctRelService")
public class SyncAcctRelServiceImpl implements SyncAcctRelService {

    Logger logger = LoggerFactory.getLogger(SyncAcctRelServiceImpl.class);
    @Autowired
    private SyncAcctRelDao syncAcctRelDao;


    @Override
    public void addSyncAcctRel(SyncAcctRel syncAcctRel) {
        syncAcctRelDao.insert(syncAcctRel);
    }

    @Override
    public void delBindRel(String userAcctId, String syncUserAcctId) throws Exception {
        syncAcctRelDao.delBindRel(userAcctId, syncUserAcctId);
    }
}
