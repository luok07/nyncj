package com.zdww.agro.utils;

import com.alibaba.fastjson.JSON;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;
import org.codehaus.jackson.map.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * @author lixr
 * @Date: 2018/6/4 09:33
 * @Description:Jackson对Map,List,数组等格式的持久化转换类.
 */

public class JsonUtil {
    private static Logger logger = LoggerFactory.getLogger(JsonUtil.class);

    /**
     * 将map转换成json字符串
     */
    public static String writeMapJSON(Map<String, Object> map) {
        String jsonString = "";
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            jsonString = objectMapper.writeValueAsString(map);
        } catch (IOException e) {
            logger.error("将map转换成json字符串异常：" + e.getMessage());
        }
        return jsonString;
    }

    /**
     * 将list转换成json字符串
     */
    public static String writeListJSON(List<String> list) {
        String jsonString = "";
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            jsonString = objectMapper.writeValueAsString(list);
        } catch (IOException e) {
            logger.error("将list转换成json字符串异常：" + e.getMessage());
        }
        return jsonString;
    }

    /**
     * 将list<Map>转换成json字符串
     */
    public static String writeListMapJSON(List<Map<String, Object>> listMap) {
        String jsonString = "";
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            jsonString = objectMapper.writeValueAsString(listMap);
        } catch (IOException e) {
            logger.error("将list<Map>转换成json字符串异常：" + e.getMessage());
        }
        return jsonString;
    }

    /**
     * json字符串转换成Map
     */
    @SuppressWarnings("unchecked")
    public static Map<String,Object> readJsonMapObject(String jsonString){
        com.fasterxml.jackson.databind.ObjectMapper objectMapper = new com.fasterxml.jackson.databind.ObjectMapper();
        Map<String,Object> map = new LinkedHashMap<String,Object>();
        try{
            map = objectMapper.readValue(jsonString, Map.class);
        }catch (JsonParseException e) {
            logger.error(e.getMessage());
        } catch (JsonMappingException e) {
            logger.error(e.getMessage());
        } catch (IOException e) {
            logger.error(e.getMessage());
        }
        return map;
    }
    /**
     * 将数组对象转换成json字符串
     */
    public static String writeArrayJSON(String[] array) {
        String jsonString = "";
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            jsonString = objectMapper.writeValueAsString(array);
        } catch (IOException e) {
            logger.error("将数组对象转换成json字符串异常：" + e.getMessage());
        }
        return jsonString;
    }

    /**
     * json字符串转换成Map
     */
    public static Map<String, Object> readJsonMap(String jsonString) {
        ObjectMapper objectMapper = new ObjectMapper();
        Map<String, Object> map = new LinkedHashMap<>();
        try {
            map = objectMapper.readValue(jsonString, Map.class);
        } catch (Exception e) {
            logger.error("json字符串转换成Map异常：" + e.getMessage());
        }
        return map;
    }

    /**
     * json字符串转换成list
     */
    public static List<String> readJsonList(String jsonString) {
        ObjectMapper objectMapper = new ObjectMapper();
        List<String> list = new ArrayList<>();
        try {
            list = objectMapper.readValue(jsonString, List.class);
        } catch (Exception e) {
            logger.error("json字符串转换成list异常：" + e.getMessage());
        }
        return list;
    }

    /**
     * json字符串转换成list<map>
     */
    public static List<Map<String, Object>> readJsonListMap(String jsonString) {
        ObjectMapper objectMapper = new ObjectMapper();
        List<Map<String, Object>> list = new ArrayList<>();
        try {
            list = objectMapper.readValue(jsonString, List.class);
        } catch (Exception e) {
            logger.error("json字符串转换成list<map>异常：" + e.getMessage());
        }
        return list;
    }

    /**
     * json字符串转换成Array
     */
    public static String[] readJsonArray(String jsonString) {
        ObjectMapper objectMapper = new ObjectMapper();
        String[] array = null;
        try {
            array = objectMapper.readValue(jsonString, String[].class);
        } catch (Exception e) {
            logger.error("json字符串转换成Array异常：" + e.getMessage());
        }
        return array;
    }

    /**
     * 将json转换为实体类返还
     *
     * @param string
     * @param clazz
     * @param <T>
     * @return
     */
    public static <T> T readJsonToObject(String string, Class clazz) {
        return JSON.parseObject(string, (Class<T>) clazz);
    }

    /**
     * 将实体类转换为json
     *
     * @param obj
     * @return
     */
    public static String writeJsonFromObject(Object obj) {
        return JSON.toJSON(obj).toString();
    }
}
