package com.zdww.agro.portal.service.impl;

import com.zdww.agro.portal.dao.PortalDao;
import com.zdww.agro.portal.service.PortalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service(value ="portalServiceImpl")
public class PortalServiceImpl implements PortalService {

    @Autowired
    private PortalDao portalDao;

    @Override
    public void updateAvatarId(String userAcctId, String avatarId) {
        portalDao.updateAvatarId(userAcctId, avatarId);
    }
}
