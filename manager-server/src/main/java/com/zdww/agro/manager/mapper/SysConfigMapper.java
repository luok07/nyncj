package com.zdww.agro.manager.mapper;

import com.zdww.agro.manager.model.SysConfig;
import com.zdww.agro.manager.utils.MyMapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * Created by yj on 2018/4/11.
 * @author yj
 */
public interface SysConfigMapper extends MyMapper<SysConfig> {

    /**
     * 根据平台id铲鲟配置信息
     * @param platformId
     * @return
     */
    @Select("select * from sys_config_info where platform_id = #{platformId}")
    List<SysConfig> findByParentId(@Param("platformId") String platformId);

    /**
     * 根据主键查询配置信息
     * @param configId
     * @return
     */
    SysConfig findByKey(@Param("configId") String configId);

}
