package com.zdww.agro.governanceserver.service;

import com.zdww.agro.manager.client.GatewayUserActionClient;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

@Slf4j
@Component
public class AsyncLogService {

    @Resource
    private GatewayUserActionClient gatewayUserActionClient;

    /**
     * 异步操作
     */
    @Async("threadPoolTaskExecutor")
    public CompletableFuture<String> insertAction(Map<String, Object> map) {
        Map<String, Object> insert = gatewayUserActionClient.insert(map);
        return CompletableFuture.completedFuture(insert.toString());
    }
}
