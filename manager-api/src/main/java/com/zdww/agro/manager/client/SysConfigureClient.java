package com.zdww.agro.manager.client;

import com.zdww.agro.manager.remoteHystrix.SysConfigureRemoteHystrix;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
import com.zdww.agro.manager.dto.*;
import java.util.List;

/**
 * @author fqc
 * @date 2021/6/29 14:34
 * 配置组件管理
 **/
@FeignClient(name = "manager-server", fallback = SysConfigureRemoteHystrix.class)
public interface SysConfigureClient {
    /**
     *获取配置管理分页数据
     * @param platformId 平台id
     * @param paraTypeId 参数类型id
     * @param paraId 参数id
     * @param pageSize 页面大小
     * @param page 页码
     * @return pageResult实体
     */
    @GetMapping(value = "/configure/configureList")
    PageResult getConfigureList(@RequestParam(value = "platformId") String platformId, @RequestParam(value = "paraTypeId") String paraTypeId, @RequestParam(value = "paraId") String paraId, @RequestParam(value = "pageSize") int pageSize, @RequestParam(value = "page") int page);

    /**
     *新增配置信息
     * @param sysConfig 系统配置实体
     * @return  返回配置实体SysConfig
     */
    @PostMapping(value = "/configure/addConfigure")
    SysConfig addConfigure(@RequestBody SysConfig sysConfig);

    /**
     *编辑配置信息
     * @param sysConfig 系统配置实体
     * @param configId 配置id
     * @return 返回更改后实体SysConfig
     */
    @PostMapping(value = "/configure/configureEdit{configId}")
    SysConfig configureEdit(@RequestBody SysConfig sysConfig, @PathVariable(value = "configId") String configId);

    /**
     *启用配置信息
     * @param groupId 目录主键
     * @return 返回配置结果信息String
     */
    @PostMapping(value = "/configure/configureStart", produces = "text/plain;charset=UTF-8")
    String configureStart(@RequestBody List<String> groupId);

    /**
     *停用配置信息
     * @param groupId 目录主键
     * @return 返回配置结果信息String
     */
    @PostMapping(value = "/configure/configureStop", produces = "text/plain;charset=UTF-8")
    String configureStop(@RequestBody List<String> groupId);

    /**
     *删除配置信息
     * @param groupId 目录主键
     * @return 返回目录主键List
     */
    @PostMapping(value = "/configure/configureDelete")
    List<String> configureDelete(@RequestBody List<String> groupId);

    /**
     *查询配置图片是否唯一
     * @param configId 配置主键
     * @param platformId 平台id
     * @param paraId 参数id
     * @return 返回结果信息String
     */
    @GetMapping(value = "/configure/dataRepeatCheck", produces = "text/plain;charset=UTF-8")
    String dataRepeatCheck(@RequestParam(value = "configId") String configId, @RequestParam(value = "platformId") String platformId, @RequestParam(value = "paraId") String paraId);

    /**
     *查询配置图片paraCode
     * @param paraId 参数id
     * @return 返回参数code String
     */
    @GetMapping(value = "/configure/getParaCodeByParaId", produces = "text/plain;charset=UTF-8")
    String getParaCodeByParaId(@RequestParam(value = "paraId") String paraId);

    }
