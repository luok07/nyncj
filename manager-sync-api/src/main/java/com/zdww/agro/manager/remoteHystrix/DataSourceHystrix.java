package com.zdww.agro.manager.remoteHystrix;

import com.github.structlog4j.ILogger;
import com.github.structlog4j.SLoggerFactory;
import com.zdww.agro.manager.client.DataSourceClient;
import com.zdww.agro.manager.dto.RetEntity;
import com.zdww.agro.manager.dto.ServiceApiDTO;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zdww.agro.manager.dto.ServiceApiParameter;

import java.util.List;

/**
 * TODO
 * [概述]: 数据源接口信息
 *
 * @author gaoyangang
 * Date: 2020年12月22日 上午8:30:29
 */
public class DataSourceHystrix implements DataSourceClient {
    static final ILogger logger = SLoggerFactory.getLogger(DataSourceHystrix.class);

    @Override
    public RetEntity<Page<ServiceApiDTO>> queryForPageForPortal(String apiGroup,String apiName) {
        return null;
    }

    @Override
    public RetEntity<ServiceApiDTO> info(String id) {
        return null;
    }

    @Override
    public RetEntity getParameterList(String serviceApiParameter) {
        return null;
    }

}
