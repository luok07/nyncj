package com.zdww.agro.portal.webinterface;

import com.zdww.agro.portal.plattoken.InvokeServ;
import com.zdww.agro.portal.plattoken.util.http.HttpClientUtils;

/**
 * @ClassName GatewayServiceInterface
 * @Description: TODO
 * @Author xuzil
 * @Date 2021/8/1
 * @Version V1.0
 **/

public class GatewayServiceInterface {
    /***
     * 调用网关接口方法
     */
    public void invokeService(){
        String url = "http://10.18.101.197:30278/service/gateway-system/test/checkParam";
//        HttpClientUtils.doGet(url,);
    }
}
