/*
 * Copyright (c) 1998, 2018, GSWW and/or its affiliates. All rights reserved.
 * GSWW PROPRIETARY/CONFIDENTIAL. Use is subject to license terms.
 *
 */
package com.zdww.agro.governanceserver.config;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.zdww.agro.governanceserver.service.AsyncLogService;
import com.zdww.agro.manager.client.GatewayUserActionClient;
import com.zdww.agro.utils.TimeHelper;
import com.zdww.agro.utils.UUIDTool;
import org.apache.catalina.connector.ResponseFacade;
import org.apache.commons.lang.StringUtils;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

/*
 * <p>ControllerInterceptor</p>
 * <p></p>
 *
 * @author mjl
 * @create 2022-12-21
 *
 */
@Aspect
@Component
public class ControllerInterceptor {
    private static final Logger log = LoggerFactory.getLogger(ControllerInterceptor.class);
    private static ThreadLocal<Long> startTime = new ThreadLocal<>();
    private static ThreadLocal<String> key = new ThreadLocal<>();
    private static ObjectMapper objectMapper = new ObjectMapper();

    private static ThreadLocal<Map<String, Object>> threadLocalLogMap = new ThreadLocal<>();
    @Autowired
    private GatewayUserActionClient gatewayUserActionClient;
    @Resource
    private AsyncLogService asyncLogService;

    @Value("${spring.application.name}")
    private String springApplicationName;

    /**
     * 定义拦截规则：拦截com.gsww.agrobp.agrooauth2.controller..*(..))包下面的所有类中，有@RequestMapping注解的方法
     */
    @Pointcut("execution(public * com.zdww.agro.governanceserver.controller..*(..))")
    public void controllerMethodPointcut() {
    }

    /**
     * 请求方法前打印内容
     *
     * @param joinPoint
     */
    @Before("controllerMethodPointcut()")
    public void doBefore(JoinPoint joinPoint) throws UnsupportedEncodingException {
        long currentTimeMillis = System.currentTimeMillis();
        String currentTime = TimeHelper.getCurrentTime();
        // 请求开始时间
        startTime.set(currentTimeMillis);
        RequestAttributes ra = RequestContextHolder.getRequestAttributes();
        ServletRequestAttributes sra = (ServletRequestAttributes) ra;
        HttpServletRequest request = sra.getRequest();
        // 如果有session则返回session如果没有则返回null(避免创建过多的session浪费内存)
        HttpSession session = request.getSession(false);
        Map<String, Object> map = new HashMap<>();
        // 获取请求头
        Enumeration<String> enumeration = request.getHeaderNames();
        StringBuffer headers = new StringBuffer();
        while (enumeration.hasMoreElements()) {
            String name = enumeration.nextElement();
            String value = request.getHeader(name);
            map.put(name, value);
            headers.append(name + ":" + value).append(",");
        }
        String uuid = UUIDTool.getUUID();
        String uri = request.getRequestURI();
        String queryString = request.getQueryString();
        if (StringUtils.isBlank(queryString) || StringUtils.isEmpty(queryString)) {
            queryString = "";
        }
        String contentType = request.getContentType();

        String method = request.getMethod();
        StringBuffer params = new StringBuffer();
        StringBuffer body = new StringBuffer();
        if (HttpMethod.GET.toString().equals(method)) {// get请求
            if (StringUtils.isNotBlank(queryString)) {
                //params.append(URLEncoder.encode(queryString, "UTF-8"));
                params.append(queryString);
            }
            map.put("request_body", "");
        } else {//其他请求
            Object[] paramsArray = joinPoint.getArgs();
            MediaType mediaType = MediaType.parseMediaType(contentType);
            // 文件类型
            if (contentType != null && MediaType.MULTIPART_FORM_DATA.isCompatibleWith(mediaType)) {
                if (paramsArray != null && paramsArray.length > 0) {
                    for (int i = 0; i < paramsArray.length; i++) {
                        if (paramsArray[i] instanceof MultipartFile) {
                            MultipartFile info = (MultipartFile) paramsArray[i];
                            map.put("request_body", info.getOriginalFilename());
                            body.append(info.getOriginalFilename());
                        }else if(paramsArray[i] instanceof List){
                            LinkedList list = (LinkedList) paramsArray[i];
                            if(list != null && !list.isEmpty()) {
                                List<String> fileNamesList = (List<String>) list.stream().map(m -> {
                                    if (m instanceof MultipartFile) {
                                        MultipartFile info = (MultipartFile) m;
                                        return info.getOriginalFilename();
                                    }else{
                                        return "";
                                    }
                                }).collect(Collectors.toList());
                                String fileNames = String.join(",", fileNamesList);
                                map.put("request_body", fileNames);
                                body.append(fileNames);
                            }
                        }
                    }
                }
            } else {
                if (paramsArray != null && paramsArray.length > 0) {
                    map.put("request_body", paramsArray[0]);
                    for (int i = 0; i < paramsArray.length; i++) {
                        if (paramsArray[i] instanceof Serializable) {
                            body.append(paramsArray[i].toString()).append(",");
                        } else if (paramsArray[i] instanceof ResponseFacade) {
                            map.put("request_body", "{}");
                        } else {
                            //使用json系列化 反射等等方法 反系列化会影响请求性能建议重写tostring方法实现系列化接口
                            try {
                                String param = objectMapper.writeValueAsString(paramsArray[i]);
                                if (StringUtils.isNotBlank(param)) {
                                    body.append(param).append(",");
                                }
                            } catch (JsonProcessingException e) {
                                log.error("doBefore obj to json exception obj={},msg={}", paramsArray[i], e);
                            }
                        }
                    }
                }
            }
        }
        key.set(uri);

        map.put("request_id", uuid);
        map.put("request_time", currentTime);
        map.put("service_prefix", springApplicationName);
        map.put("request_method", method);
        map.put("request_path", uri);
        map.put("query_params", queryString);

        log.info("==============request===============");
        log.info("{} | method={}", uuid, method);
        log.info("{} | uri={}", uuid, uri);
        log.info("{} | headers={}", uuid, headers);
        log.info("{} | params={}", uuid, params);
        log.info("{} | body={}", uuid, body);
        threadLocalLogMap.set(map);
    }

    /**
     * 在方法执行后打印返回内容
     *
     * @param obj
     */
    @AfterReturning(returning = "obj", pointcut = "controllerMethodPointcut()")
    public void doAfterReturing(Object obj) {
        RequestAttributes ra = RequestContextHolder.getRequestAttributes();
        ServletRequestAttributes sra = (ServletRequestAttributes) ra;
        HttpServletResponse response = sra.getResponse();
        int status = response.getStatus();
        long costTime = System.currentTimeMillis() - startTime.get();
        String uri = key.get();
        startTime.remove();
        key.remove();
        String result = null;
        if (obj instanceof Serializable) {
            result = obj.toString();
        } else {
            if (obj != null) {
                try {
                    result = objectMapper.writeValueAsString(obj);
                } catch (JsonProcessingException e) {
                    log.error("doAfterReturing obj to json exception obj={},msg={}", obj, e);
                }
            }
        }
        Map<String, Object> map = threadLocalLogMap.get();
        Object requestId = map.get("request_id");
        map.put("cost_time", costTime);
        map.put("result_code", status);
        log.info("==============response===============");
        log.info("{}|uri={}", requestId, uri);
        log.info("{}|costTime={}ms", requestId, costTime);
        log.info("{}|result={}", requestId, result);
        try {
//            gatewayUserActionClient.insert(map);
            CompletableFuture.supplyAsync(() -> asyncLogService.insertAction(map));
        } catch (Exception e) {
            log.error("{}", e.getMessage(), e);
        }
    }
}



