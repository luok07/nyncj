package com.zdww.agro.portal.config;

import com.zdww.agro.portal.plattoken.util.sm2.Sm2Utils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.annotation.Order;
import org.springframework.data.redis.connection.RedisConnectionFactory;

import javax.annotation.Resource;
import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/**
 * @ClassName AccessFilter
 * @Description: TODO
 * @Author xuzil
 * @Date 2021/8/1
 * @Version V1.0
 **/

@WebFilter(filterName = "AccessFilter", urlPatterns = "/*")
@Order(1)
public class AccessFilter implements Filter {
    private Logger logger = LoggerFactory.getLogger(AccessFilter.class);
    @Resource
    RedisUtil redisUtil;
    @Autowired
    private RedisConnectionFactory redisConnection;
    @Value("${app.publicKey}")
    private String appPublicKey;
    @Value("${app.appId}")
    private String appId;
    @Value("${app.generateTokenUrl}")
    private String generateTokenUrl;

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        //添加header
        Map<String, String> reqMap = new HashMap<>();
        long currTime = System.currentTimeMillis();
        String gatewaySign = Sm2Utils.encrypt(appPublicKey, currTime + ":" + redisUtil.get("appToken"));
        reqMap.put("content-type", "application/json");
        reqMap.put("szsnUsertoken",request.getHeader("Authorization"));//用户token
        reqMap.put("gatewayAppid", appId);//应用id
        reqMap.put("gatewayRtime", String.valueOf(currTime));//本次请求时间戳
        reqMap.put("gatewaySig", gatewaySign);//签名信息
        request.setAttribute("customizedRequestHeader", reqMap);
        filterChain.doFilter(request, servletResponse);
    }

    @Override
    public void destroy() {
    }
}
