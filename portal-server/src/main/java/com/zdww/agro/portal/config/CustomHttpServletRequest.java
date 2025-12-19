package com.zdww.agro.portal.config;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletRequestWrapper;
import java.util.*;

/**
 * @ClassName CustomHttpServletRequest
 * @Description: TODO
 * @Author xuzil
 * @Date 2021/8/1
 * @Version V1.0
 **/

public class CustomHttpServletRequest extends HttpServletRequestWrapper {
    private final Map<String, String> hashMap;

    /**
     * 初始化
     *
     * @param request
     */
    public CustomHttpServletRequest(HttpServletRequest request) {
        super(request);
        hashMap = new HashMap<>();
    }

    /**
     * 添加key、value
     *
     * @param key
     * @param value
     */
    public void addHeader(String key, String value) {
        hashMap.put(key, value);
    }

    /**
     * 获得value
     *
     * @param key
     * @return
     */
    @Override
    public String getHeader(String key) {
        String value = super.getHeader(key);
        if (value == null) {
            value = hashMap.get(key);
        }
        return value;
    }

    /**
     * 获得value集合
     *
     * @param key
     * @return
     */
    @Override
    public Enumeration<String> getHeaders(String key) {
        Enumeration<String> enumeration = super.getHeaders(key);
        List<String> valueList = Collections.list(enumeration);
        if (hashMap.containsKey(key)) {
            valueList.add(hashMap.get(key));
        }
        return Collections.enumeration(valueList);
    }

    /**
     * 获得key集合
     *
     * @return
     */
    @Override
    public Enumeration<String> getHeaderNames(){
        List<String> keyList = Collections.list(super.getHeaderNames());
        keyList.addAll(hashMap.keySet());
        return Collections.enumeration(keyList);
    }
}
