package com.zdww.agro.portal.config;


import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.util.*;

/**
 * @author lixr
 * @Date: 2018/6/4 09:33
 * @Description:Jackson对Map,List,数组等格式的持久化转换类.
 */

public class JSONUtil {

	private static Logger logger = LoggerFactory.getLogger(JSONUtil.class);

	/**
	 * 将map转换成json字符串
	 */
	public static String writeMapJSON(Map<String, Object> map) {
		String jsonString ="";
		ObjectMapper objectMapper = new ObjectMapper();
		try {
			jsonString = objectMapper.writeValueAsString(map);
		} catch (IOException e) {
			logger.error("将map转换成json字符串异常"+e.getMessage());
		}
		return jsonString;
	}

	/**
	 * 将map转换成json字符串
	 */
	public static String writeMapSJSON(Map<String, String> map) {
		String jsonString ="";
		ObjectMapper objectMapper = new ObjectMapper();
		try {
			jsonString = objectMapper.writeValueAsString(map);
		} catch (IOException e) {
			logger.error("将map转换成json字符串异常"+e.getMessage());
		}
		return jsonString;
	}

	/**
	 * 将list转换成json字符串
	 */
	public static String writeListJSON(List<String> list) {
		String jsonString ="";
		ObjectMapper objectMapper = new ObjectMapper();
		try {
			jsonString = objectMapper.writeValueAsString(list);
		} catch (IOException e) {
			logger.error("将list转换成json字符串异常"+e.getMessage());
		}
		return jsonString;
	}

	/**
	 * 将list<Map>转换成json字符串
	 */
	public static String writeListMapJSON(List<Map<String,String>> listMap) {
		String jsonString ="";
		ObjectMapper objectMapper = new ObjectMapper();
		try {
			jsonString = objectMapper.writeValueAsString(listMap);
		} catch (IOException e) {
			logger.error("将list<Map>转换成json字符串异常"+e.getMessage());
		}
		return jsonString;
	}

	public static String writeListMapJSONObject(List<Map<String,Object>> listMap) {
		String jsonString ="";
		ObjectMapper objectMapper = new ObjectMapper();
		try {
			jsonString = objectMapper.writeValueAsString(listMap);
		} catch (IOException e) {
			logger.error("将list<Map>转换成json字符串异常"+e.getMessage());
		}
		return jsonString;
	}

	/**
	 * 将数组对象转换成json字符串
	 */
	public static String writeArrayJSON(String[] array) {
		String jsonString ="";
		ObjectMapper objectMapper = new ObjectMapper();
	    try {
	    	jsonString = objectMapper.writeValueAsString(array);
	    } catch (IOException e) {
			logger.error("将数组对象转换成json字符串异常"+e.getMessage());
	    }
	    return jsonString;
	}

	/**
	 * json字符串转换成Map
	 */
	@SuppressWarnings("unchecked")
	public static Map<String,Object> readJsonMap(String jsonString){
		ObjectMapper objectMapper = new ObjectMapper();
		Map<String,Object> map = new LinkedHashMap<String,Object>();
		try{
			map = objectMapper.readValue(jsonString, Map.class);
		}catch (JsonParseException e) {
			logger.error("json字符串转换成Map异常"+e.getMessage());
		} catch (JsonMappingException e) {
			logger.error("json字符串转换成Map异常"+e.getMessage());
		} catch (IOException e) {
			logger.error("json字符串转换成Map异常"+e.getMessage());
		}
		return map;
	}

	/**
	 * json字符串转换成Map
	 */
	@SuppressWarnings("unchecked")
	public static Map<String,Object> readJsonMapObject(String jsonString){
		ObjectMapper objectMapper = new ObjectMapper();
		Map<String,Object> map = new LinkedHashMap<String,Object>();
		try{
			map = objectMapper.readValue(jsonString, Map.class);
		}catch (JsonParseException e) {
			logger.error("json字符串转换成Map异常"+e.getMessage());
		} catch (JsonMappingException e) {
			logger.error("json字符串转换成Map异常"+e.getMessage());
		} catch (IOException e) {
			logger.error("json字符串转换成Map异常"+e.getMessage());
		}
		return map;
	}

	/**
	 * json字符串转换成list
	 */
	@SuppressWarnings("unchecked")
	public static List<String> readJsonList(String jsonString){
		ObjectMapper objectMapper = new ObjectMapper();
		List<String> list = new ArrayList<String>();
		try{
			list = objectMapper.readValue(jsonString, List.class);
		}catch (JsonParseException e) {
			logger.error("json字符串转换成list异常"+e.getMessage());
		} catch (JsonMappingException e) {
			logger.error("json字符串转换成list异常"+e.getMessage());
		} catch (IOException e) {
			logger.error("json字符串转换成list异常"+e.getMessage());
		}
		return list;
	}

	@SuppressWarnings("unchecked")
	public static List<Object> readJsonListObject(String jsonString){
		ObjectMapper objectMapper = new ObjectMapper();
		List<Object> list = new ArrayList<Object>();
		try{
			list = objectMapper.readValue(jsonString, List.class);
		}catch (JsonParseException e) {
			logger.error("json字符串转换成list异常"+e.getMessage());
		} catch (JsonMappingException e) {
			logger.error("json字符串转换成list异常"+e.getMessage());
		} catch (IOException e) {
			logger.error("json字符串转换成list异常"+e.getMessage());
		}
		return list;
	}

	/**
	 * json字符串转换成list<map>
	 */
	@SuppressWarnings("unchecked")
	public static List<Map<String, String>> readJsonListMap(String jsonString){
		ObjectMapper objectMapper = new ObjectMapper();
		List<Map<String, String>> list = new ArrayList<Map<String, String>>();
		try{
			list = objectMapper.readValue(jsonString, List.class);
		}catch (JsonParseException e) {
			logger.error("json字符串转换成list<Map>异常"+e.getMessage());
		} catch (JsonMappingException e) {
			logger.error("json字符串转换成list<Map>异常"+e.getMessage());
		} catch (IOException e) {
			logger.error("json字符串转换成list<Map>异常"+e.getMessage());
		}
		return list;
	}

	/**
	 * json字符串转换成list<map>
	 */
	@SuppressWarnings("unchecked")
	public static List<Map<String, Object>> readJsonListMapObject(String jsonString){
		ObjectMapper objectMapper = new ObjectMapper();
		List<Map<String, Object>> list = new ArrayList<Map<String, Object>>();
		try{
			list = objectMapper.readValue(jsonString, List.class);
		}catch (JsonParseException e) {
			logger.error("json字符串转换成list<Map>异常"+e.getMessage());
		} catch (JsonMappingException e) {
			logger.error("json字符串转换成list<Map>异常"+e.getMessage());
		} catch (IOException e) {
			logger.error("json字符串转换成list<Map>异常"+e.getMessage());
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
	    } catch (JsonParseException e) {
			logger.error("json字符串转换成Array异常"+e.getMessage());
	    } catch (JsonMappingException e) {
			logger.error("json字符串转换成Array异常"+e.getMessage());
	    } catch (IOException e) {
			logger.error("json字符串转换成Array异常"+e.getMessage());
	    }
	    return array;
	}

	public static String appendJsonString(String jsonStr, Map<String,String> map){
		String jsonString = "";
		String jsonTemp = "";
		try{
			if(!map.isEmpty()){
				Set<String> key = map.keySet();
		        Iterator<String> iter = key.iterator();
		        while (iter.hasNext()) {
		            String field = iter.next();
		        	jsonTemp += "\""+field+"\":"+"\""+map.get(field)+"\",";
		        }
		        jsonTemp = jsonTemp.substring(0, jsonTemp.lastIndexOf(","));
			}
			if(jsonStr!=null && !jsonStr.equals("")){
				jsonString = jsonStr.substring(0, jsonStr.lastIndexOf("}"))+","+jsonTemp+"}";
			}else{
				jsonString = jsonTemp;
			}
		}catch(Exception e) {
			logger.error("json解析异常"+e.getMessage());
	    }
		return jsonString;
	}


	/**
	 * 删除List中的重复元素
	 * @param list
	 * @return
	 */
	public static List<Map<String,Object>> removeDuplicate(List<Map<String,Object>> list) {
		HashSet h = new HashSet(list);
		list.clear();
		list.addAll(h);
		return list;
	}
}
