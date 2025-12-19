package com.zdww.agro.manager.client;

import com.zdww.agro.manager.remoteHystrix.SysJoinRemoteHystrix;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * @author fqc
 * @date 2021/6/29 15:08
 * 认证组件
 **/
@FeignClient(name = "manager-server", fallback = SysJoinRemoteHystrix.class)
public interface SysJoinClient {
}
