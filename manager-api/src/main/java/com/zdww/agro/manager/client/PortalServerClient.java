package com.zdww.agro.manager.client;

import com.zdww.agro.manager.remoteHystrix.PortalServerRemoteHystrix;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * TODO
 * [概述]: 查询列表接口
 *
 * @author gaoyangang
 * Date: 2020年12月22日 上午8:30:29
 */
@FeignClient(name = "web-portal", fallback = PortalServerRemoteHystrix.class)
public interface PortalServerClient {
    @GetMapping("/count/insertUserHitNum")
    void insertUserHitNum(@RequestParam(value = "appCode") String appCode, @RequestParam(value = "appName") String appName);

    @GetMapping("/count/insertPortalSsoLog")
    void insertPortalSsoLog(@RequestParam(value = "appCode") String appCode, @RequestParam(value = "appName") String appName, @RequestParam(value = "userName") String userName);
}
