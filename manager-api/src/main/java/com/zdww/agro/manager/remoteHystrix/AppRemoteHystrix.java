package com.zdww.agro.manager.remoteHystrix;

import com.zdww.agro.manager.client.AppClient;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class AppRemoteHystrix implements AppClient {
    @Override
    public Map<String, Object> findByClientId(String clientId) {
        return null;
    }
}
