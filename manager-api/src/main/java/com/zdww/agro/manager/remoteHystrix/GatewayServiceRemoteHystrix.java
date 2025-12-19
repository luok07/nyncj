package com.zdww.agro.manager.remoteHystrix;

import com.zdww.agro.manager.client.GatewayDataSyncClient;
import com.zdww.agro.manager.client.GatewayServiceClient;
import com.zdww.agro.manager.dto.AuthTokenDto;

import java.util.Map;

/**
 * @ClassName GatewayServiceRemoteHystrix
 * @Description: TODO
 * @Author xuzil
 * @Date 2021/8/13
 * @Version V1.0
 **/

public class GatewayServiceRemoteHystrix implements GatewayServiceClient {
    @Override
    public Map<String, Object> addOrUpdateUserToken(AuthTokenDto token, String userName) {
        return null;
    }

    @Override
    public Map<String, Object> deleteUserToken(String userName) {
        return null;
    }
}
