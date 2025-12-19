package com.zdww.agro.manager.service;

import com.zdww.agro.manager.dto.LogDTO;
import com.zdww.agro.manager.model.GatewayUserAction;

import java.util.List;

public interface GatewayUserActionService {

    List<GatewayUserAction> list(LogDTO logDTO);

    Integer countList(LogDTO logDTO);

    int insert(LogDTO logDTO);
}
