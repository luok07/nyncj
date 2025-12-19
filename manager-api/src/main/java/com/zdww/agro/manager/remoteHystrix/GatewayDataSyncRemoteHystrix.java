package com.zdww.agro.manager.remoteHystrix;

import com.github.structlog4j.ILogger;
import com.github.structlog4j.SLoggerFactory;
import com.zdww.agro.manager.client.GatewayDataSyncClient;
import com.zdww.agro.manager.dto.AuthTokenDto;
import org.springframework.stereotype.Component;
import com.zdww.agro.manager.dto.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author fqc
 * @date 2021/6/30 9:42
 **/
@Component
public class GatewayDataSyncRemoteHystrix implements GatewayDataSyncClient {
    static final ILogger logger = SLoggerFactory.getLogger(GatewayDataSyncRemoteHystrix.class);



    @Override
    public Map<String, Object> addOrUpdateUserToken(AuthTokenDto token, String userName) {
        return null;
    }

    @Override
    public Map<String, Object> deleteUserToken(String userName) {
        return null;
    }
}
