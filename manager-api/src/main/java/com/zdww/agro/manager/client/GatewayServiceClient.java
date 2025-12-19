package com.zdww.agro.manager.client;

import com.zdww.agro.manager.dto.AuthTokenDto;
import com.zdww.agro.manager.remoteHystrix.GatewayServiceRemoteHystrix;
import com.zdww.agro.manager.remoteHystrix.SysAccessRemoteHystrix;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Map;

/**
 * @ClassName GatewayDataSyncClient
 * @Description: TODO
 * @Author xuzil
 * @Date 2021/7/27
 * @Version V1.0
 **/
@FeignClient(name = "gateway-core", fallback = GatewayServiceRemoteHystrix.class)
public interface GatewayServiceClient {
    /***
     * 用户获取token 信息后，将token信息同步到网关
     * @param
     * @return
     */
    @PostMapping("/dataSync/addOrUpdateUserToken")
    Map<String,Object> addOrUpdateUserToken(@RequestBody AuthTokenDto token, @RequestParam(value = "userName") String userName);

    /***
     * 用户退出系统后，通知网关将用户信息从网关中删除
     * @param userName
     * @return
     */
    @PostMapping("/dataSync/deleteUserToken")
    Map<String,Object> deleteUserToken(@RequestParam(value = "userName") String userName);
}
