package com.zdww.agro.manager.client;

import com.zdww.agro.manager.remoteHystrix.GatewayUserActionHystrix;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Map;

/**
 * @author mjl
 * @date 2022年12月9日 09点19分
 * 用户操作记录
 **/
@FeignClient(name = "manager-server", fallback = GatewayUserActionHystrix.class)
public interface GatewayUserActionClient {

    @PostMapping(value = "/userAction/insert")
    Map<String, Object> insert(@RequestBody Map<String,Object> map);

}
