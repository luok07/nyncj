/*
 * Copyright (c) 1998, 2018, GSWW and/or its affiliates. All rights reserved.
 * GSWW PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 *
 */
package com.zdww.agro.manager.service.impl;

import com.zdww.agro.manager.dao.GatewayUserActionDao;
import com.zdww.agro.manager.dto.LogDTO;
import com.zdww.agro.manager.model.GatewayUserAction;
import com.zdww.agro.manager.service.GatewayUserActionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/*
 * <p>szsn-agro-service-GatewayUserActionServiceImpl</p>
 * <p></p>
 *
 * @author mjl
 * @create 2022-12-08 16:41
 *
 */
@Service("gatewayUserActionServiceImpl")
public class GatewayUserActionServiceImpl implements GatewayUserActionService {

    @Autowired
    private GatewayUserActionDao gatewayUserActionDao;

    @Override
    public List<GatewayUserAction>
    list(LogDTO logDTO) {
        return gatewayUserActionDao.list(logDTO);
    }

    @Override
    public Integer countList(LogDTO logDTO) {
        return gatewayUserActionDao.countList(logDTO);
    }

    @Override
    public int insert(LogDTO logDTO) {
        return gatewayUserActionDao.insert(logDTO);
    }
}
