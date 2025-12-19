package com.zdww.agro.bi.core.service;

import com.zdww.agro.manager.dto.RetEntity;
import com.zdww.agro.manager.dto.ServiceApiDTO;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

/**
 * TODO
 * [概述]: 数据源接口信息
 *
 * @author gaoyangang
 * Date: 2020年12月22日 上午8:30:29
 */
public interface DataSourceService {

   /**
     * 查询接口参数定义
     * @throws Exception
     */
   RetEntity<Page<ServiceApiDTO>> getApiGroupe(String apiGroup,String apiName);

}
