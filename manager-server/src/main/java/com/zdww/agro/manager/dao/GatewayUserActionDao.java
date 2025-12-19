package com.zdww.agro.manager.dao;

import com.zdww.agro.manager.dto.LogDTO;
import com.zdww.agro.manager.model.GatewayUserAction;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface GatewayUserActionDao {

    List<GatewayUserAction> list(@Param("logDTO") LogDTO logDTO);

    Integer countList(@Param("logDTO") LogDTO logDTO);

    int insert(@Param("logDTO") LogDTO logDTO);
}
