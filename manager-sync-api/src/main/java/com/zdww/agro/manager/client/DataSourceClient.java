package com.zdww.agro.manager.client;

import com.zdww.agro.manager.dto.RetEntity;
import com.zdww.agro.manager.dto.ServiceApiDTO;
import com.zdww.agro.manager.dto.ServiceApiParameter;
import com.zdww.agro.manager.remoteHystrix.DataSourceHystrix;
import org.springframework.cloud.openfeign.FeignClient;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

/**
 * TODO
 * [概述]: 数据源接口信息
 *
 * @author gaoyangang
 * Date: 2020年12月22日 上午8:30:29
 */
@FeignClient(name = "gateway-system", fallback = DataSourceHystrix.class)
public interface DataSourceClient {
    /***
     * 查询接口基础信息
     * @param apiGroup
     * @return
     */
    @PostMapping("/serviceApi/queryForPageForPortal")
    RetEntity<Page<ServiceApiDTO>> queryForPageForPortal(@RequestParam(value = "apiGroup") String apiGroup,@RequestParam(value = "apiName") String apiName);
    /***
     * 查询接口参数定义
     * @param id"
     * @return
     */
    @GetMapping("/serviceApi/info")
    RetEntity<ServiceApiDTO> info(@RequestParam(value = "id") String id);
    /***
     * 查询接口入参
     * @param serviceApiId"
     * @return
     */
    @GetMapping("/ServiceApiParameter/getParameterList")
    @ResponseBody
    RetEntity getParameterList(@RequestParam(value = "serviceApiId") String serviceApiId);
}
