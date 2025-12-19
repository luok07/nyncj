package com.zdww.agro.manager.remoteHystrix;

import com.zdww.agro.manager.client.GatewayUserActionClient;
import org.springframework.stereotype.Component;

import java.util.Map;

/**
 * @author fqc
 * @date 2021/6/30 9:42
 **/
@Component
public class GatewayUserActionHystrix implements GatewayUserActionClient {

    @Override
    public Map<String, Object> insert(Map<String,Object> map) {
        return null;
    }
}
