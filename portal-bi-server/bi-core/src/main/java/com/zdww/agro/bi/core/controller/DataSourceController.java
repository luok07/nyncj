package com.zdww.agro.bi.core.controller;

import com.zdww.agro.bi.core.common.Consts;
import com.zdww.agro.bi.core.common.LogAnnotation;
import com.zdww.agro.bi.core.service.DataSourceService;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zdww.agro.manager.client.DataSourceClient;
import com.zdww.agro.manager.dto.RetEntity;
import com.zdww.agro.manager.dto.ServiceApiDTO;
import com.zdww.agro.manager.dto.ServiceApiParameter;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * TODO
 * [概述]: 数据源接口信息
 *
 * @author gaoyangang
 * Date: 2020年12月22日 上午8:30:29
 */
@RestController
@Tag(name = "数据源API")
@RequestMapping("/easysight/biz/v1/api")
public class DataSourceController {
    @Autowired
    private DataSourceClient dataSourceClient;
    /*
     * 根据Code查询接口分组
     * @throws Exception
     */
    @LogAnnotation(appName = Consts.APP_NAME, moduleName = "数据源", operation = "查询列表")
    @Operation(summary = "查询列表")
    @GetMapping("/getApiGroupe")
    public RetEntity<Page<ServiceApiDTO>> getApiGroupe(String apiGroup,String apiName) {
        System.out.println("==========");
        return dataSourceClient.queryForPageForPortal(apiGroup,apiName);
    }
    /**
     * 查询接口信息
     * @throws Exception
     */
    @LogAnnotation(appName = Consts.APP_NAME, moduleName = "数据源", operation = "查询接口详情")
    @Operation(summary = "查询接口详情")
    @GetMapping("/getInfo")
    public RetEntity<ServiceApiDTO> getInfo(String id) {
        return dataSourceClient.info(id);
    }
    /**
     * 查询参数列表
     * @throws Exception
     */
    @LogAnnotation(appName = Consts.APP_NAME, moduleName = "数据源", operation = "查询接口详情")
    @Operation(summary = "查询接口详情")
    @GetMapping("/parameterList")
    public RetEntity<ServiceApiParameter> parameterList(@RequestParam(name = "serviceApiId") String serviceApiId) {
        return dataSourceClient.getParameterList(serviceApiId);
    }


}
