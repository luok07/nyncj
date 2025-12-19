package com.zdww.agro.bi.core.service.Impl;

import com.zdww.agro.bi.core.service.DataSourceService;
import com.zdww.agro.manager.client.DataSourceClient;
import com.zdww.agro.manager.dto.RetEntity;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zdww.agro.manager.dto.ServiceApiDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * TODO
 * [概述]: 数据源接口信息
 *
 * @author gaoyangang
 * Date: 2020年12月22日 上午8:30:29
 */
@Service("DataSourceService")
public class DataSourceServiceImpl implements DataSourceService {
    Logger logger = LoggerFactory.getLogger(DataSourceServiceImpl.class);
    @Autowired
    private DataSourceClient dataSourceClient;
    @Autowired
    private DataSourceService dataSourceService;

    @Override
    public RetEntity<Page<ServiceApiDTO>> getApiGroupe(String apiGroup,String apiName) {
        RetEntity<Page<ServiceApiDTO>> apiGroupe = dataSourceService.getApiGroupe(apiGroup,apiName);
        return dataSourceClient.queryForPageForPortal(apiGroup,apiName);
    }
}
