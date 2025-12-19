package com.zdww.agro.utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.Enumeration;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 客户端工具类
 * 
 * @author zdww
 */
public class ServletUtils
{
    private static Logger logger = LoggerFactory.getLogger(ServletUtils.class);

    /**
     * 获取String参数
     */
    public static String getParameter(String name)
    {
        String parameter = "";
        try{
            HttpServletRequest hsr = getRequest();
            if(hsr != null){
                if(hsr.getParameter(name) != null && StringUtils.isNotBlank(hsr.getParameter(name))){
                    parameter = hsr.getParameter(name);
                }
            }
        }
        catch (Exception ex){
            return parameter;
        }
        return parameter;
    }

    /**
     * 获取String参数
     */
    public static String getParameter(String name, String defaultValue)
    {
        String parameter = "";
        try{
            HttpServletRequest hsr = getRequest();
            if(hsr != null) {
                if(hsr.getParameter(name) != null && StringUtils.isNotBlank(hsr.getParameter(name))){
                    parameter = Convert.toStr(hsr.getParameter(name), defaultValue);
                }
            }
        }
        catch (Exception ex){
            return parameter;
        }
        return parameter;
    }

    /**
     * 获取Integer参数
     */
    public static Integer getParameterToInt(String name)
    {
        Integer parameter = 0;
        try{
            HttpServletRequest hsr = getRequest();
            if(hsr != null) {
                if(hsr.getParameter(name) != null && StringUtils.isNotBlank(hsr.getParameter(name))){
                    parameter = Convert.toInt(hsr.getParameter(name));
                }
            }
        }
        catch (Exception ex){
            return parameter;
        }
        return parameter;
    }

    /**
     * 获取Integer参数
     */
    public static Integer getParameterToInt(String name, Integer defaultValue)
    {
        Integer parameter = 0;
        try{
            HttpServletRequest hsr = getRequest();
            if(hsr != null) {
                if(hsr.getParameter(name) != null && StringUtils.isNotBlank(hsr.getParameter(name))){
                    parameter = Convert.toInt(hsr.getParameter(name), defaultValue);
                }
            }
        }
        catch (Exception ex){
            return parameter;
        }
        return parameter;
    }

    /**
     * 获取request
     */
    public static HttpServletRequest getRequest()
    {
        try
        {
            ServletRequestAttributes sra = getRequestAttributes();
            if(sra != null && sra.getRequest()!=null) {
                return sra.getRequest();
            }else {
                return null;
            }
        }catch (Exception ex)
        {
            return null;
        }
    }

    /**
     * 获取response
     */
    public static HttpServletResponse getResponse()
    {
        HttpServletResponse hsp = null;
        try
        {
            ServletRequestAttributes sra = getRequestAttributes();
            if(sra != null && sra.getRequest()!=null) {
                hsp = sra.getResponse();
            }
        }
        catch (Exception e)
        {
            return null;
        }
        return hsp;
    }

    /**
     * 获取session
     */
    public static HttpSession getSession()
    {
        try {
            HttpServletRequest hsr = getRequest();
            if (hsr != null && hsr.getSession() != null) {
                return hsr.getSession();
            } else {
                return null;
            }
        }catch (Exception e)
        {
            return null;
        }
    }

    public static ServletRequestAttributes getRequestAttributes()
    {
        try
        {
            RequestAttributes attributes = RequestContextHolder.getRequestAttributes();
            return (ServletRequestAttributes) attributes;
        }
        catch (Exception e)
        {
            return null;
        }
    }

    public static Map<String, String> getHeaders(HttpServletRequest request)
    {
        Map<String, String> map = new LinkedHashMap<>();
        Enumeration<String> enumeration = request.getHeaderNames();
        if (enumeration != null)
        {
            while (enumeration.hasMoreElements())
            {
                String key = enumeration.nextElement();
                String value = request.getHeader(key);
                map.put(key, value);
            }
        }
        return map;
    }

    /**
     * 将字符串渲染到客户端
     * 
     * @param response 渲染对象
     * @param string 待渲染的字符串
     * @return null
     */
    public static String renderString(HttpServletResponse response, String string)
    {
        try
        {
            response.setStatus(200);
            response.setContentType("application/json");
            response.setCharacterEncoding("utf-8");
            response.getWriter().print(string);
        }
        catch (IOException e)
        {
            logger.error("将字符串渲染到客户端" + e.getMessage());
        }
        return null;
    }

    /**
     * 是否是Ajax异步请求
     * 
     * @param request
     */
    public static boolean isAjaxRequest(HttpServletRequest request)
    {
        String accept = request.getHeader("accept");
        if (accept != null && accept.indexOf("application/json") != -1)
        {
            return true;
        }

        String xRequestedWith = request.getHeader("X-Requested-With");
        if (xRequestedWith != null && xRequestedWith.indexOf("XMLHttpRequest") != -1)
        {
            return true;
        }

        String uri = request.getRequestURI();
        if (StringUtils.inStringIgnoreCase(uri, ".json", ".xml"))
        {
            return true;
        }

        String ajax = request.getParameter("__ajax");
        if (StringUtils.inStringIgnoreCase(ajax, "json", "xml"))
        {
            return true;
        }
        return false;
    }

    /**
     * 内容编码
     * 
     * @param str 内容
     * @return 编码后的内容
     */
    public static String urlEncode(String str)
    {
        try
        {
            return URLEncoder.encode(str, Constants.UTF8);
        }
        catch (UnsupportedEncodingException e)
        {
            return "";
        }
    }

    /**
     * 内容解码
     * 
     * @param str 内容
     * @return 解码后的内容
     */
    public static String urlDecode(String str)
    {
        try
        {
            return URLDecoder.decode(str, Constants.UTF8);
        }
        catch (UnsupportedEncodingException e)
        {
            return "";
        }
    }
}
