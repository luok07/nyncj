package com.zdww.agro.manager.client;


import com.zdww.agro.manager.remoteHystrix.SysAreaRemoteHystrix;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import com.zdww.agro.manager.dto.*;
import java.util.Map;

/**
 * @author shiwh
 * @date 2021/6/29 11:32
 * 应用管理
 **/
@FeignClient(name = "manager-server", fallback = SysAreaRemoteHystrix.class)
public interface SysApplicationClient {

    /**
     * 获取多个应用
     * @param map 将参数放进Map传递
     * @return
     */
    @PostMapping(value = "/application/getApplicationInfoList")
    PageResult getApplicationList(@RequestParam Map<String, String> map);

    /**
     * 获取单个应用
     * @param map 将参数放进Map传递
     * @return
     */
    @PostMapping(value = "/application/getApplicationOne")
    SysApplication getApplicationOne(@RequestParam Map<String, String> map);

    /**
     * 保存应用
     * @param sysApplication 应用实体
     * @return
     */
    @PostMapping(value = "/application/addApplication")
    int addApplication(@RequestBody SysApplication sysApplication);

    /**
     * 更新应用
     * @param sysApplication 应用实体
     * @return
     */
    @PostMapping(value = "/application/updateApplication")
    int updateApplication(@RequestBody SysApplication sysApplication);

    /**
     * 删除应用
     * @param applicationId 应用主键
     * @return
     */
    @GetMapping(value = "/application/deleteApplication")
    int deleteApplication(@RequestParam String applicationId);
}
