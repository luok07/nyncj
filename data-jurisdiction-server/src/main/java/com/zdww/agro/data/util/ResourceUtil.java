package com.zdww.agro.data.util;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.ResourceBundle;
import java.util.Set;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import com.alibaba.druid.pool.DruidDataSource;
import com.zdww.agro.data.entity.DbSource;
import org.apache.commons.dbcp.BasicDataSource;
import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;



/**
 * 项目参数工具类
 * 
 */
public class ResourceUtil {
	private static final Logger log = LoggerFactory.getLogger(ResourceUtil.class);
	

	public static final String LOCAL_CLINET_USER = "LOCAL_CLINET_USER";
	/**字典组缓存key*/
	public static final String DICT_TYPE_GROUPS_KEY = "forever_cache_dict_type_groups";
	/**字典值缓存key*/
	public static final String DICT_TYPES_KEY = "forever_cache_dict_types";
	/**国际化缓存key*/
	public static final String MUTI_LANG_FOREVER_CACHE_KEY = "forever_cache_muti_langs";
	/**动态数据源DB配置 缓存key*/
	public static final String DYNAMIC_DB_CONFIGS_FOREVER_CACHE_KEY = "dynamic_db_configs_forever_cache_key";


	/**
	 * 动态数据源连接池【本地class缓存 - 不支持分布式】
	 */
	private static Map<String, DruidDataSource> dbSources = new HashMap<String,DruidDataSource>();
	public static DruidDataSource getCacheBasicDataSource(String dbKey){
		return dbSources.get(dbKey);
	}
	public static void putCacheBasicDataSource(String dbKey,DruidDataSource db){
		dbSources.put(dbKey,db);
	}
	public static void cleanCacheBasicDataSource(){
		dbSources.clear();
	}





}
