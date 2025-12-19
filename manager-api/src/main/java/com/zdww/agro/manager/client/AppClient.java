package com.zdww.agro.manager.client;

import com.zdww.agro.manager.remoteHystrix.AppRemoteHystrix;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Map;

@FeignClient(name = "manager-server", fallback = AppRemoteHystrix.class)
public interface AppClient {

    @GetMapping(value = "/app/findByClientId")
    Map<String, Object> findByClientId(@RequestParam(value = "clientId") String clientId);
}
