package com.zdww.agro.data.util;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.alibaba.druid.pool.DruidDataSource;
import com.alibaba.druid.pool.DruidPooledConnection;
import com.zdww.agro.data.entity.DataaccessInterface;
import com.zdww.agro.data.entity.DbSource;
import org.apache.commons.dbcp.BasicDataSource;
import org.apache.commons.lang.ArrayUtils;
import org.apache.log4j.Logger;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;

/**
 * Spring JDBC 实时数据库访问
 *
 * @author
 * @date 2014-09-05
 * @version 1.0
 */
public class DynamicDBUtil {
	private static final Logger logger = Logger.getLogger(DynamicDBUtil.class);
	/**
	 * 获取数据源【最底层方法，不要随便调用】
	 * @param dbSource
	 * @return
	 */

	private static DruidDataSource getJdbcDataSource(final DbSource dbSource) {
		DruidDataSource dataSource = new DruidDataSource();

		String driverClassName = dbSource.getDriveClass();
		String url = dbSource.getDataSourceUrl();
		String dbUser = dbSource.getDatabaseUserName();

		//设置数据源的时候，要重新解密
		String dbPassword = dbSource.getDatabasePassword();


		dataSource.setDriverClassName(driverClassName);
		dataSource.setUrl(url);
		dataSource.setUsername(dbUser);
		dataSource.setPassword(dbPassword);
		dataSource.setMaxWait(6000);
		dataSource.setInitialSize(10);
		dataSource.setMaxActive(300);
		dataSource.setMinIdle(10);
		return dataSource;
	}



	private static DruidPooledConnection  getDruidPool(DbSource dbSource,String dbKey) throws SQLException {
		DruidDataSource dataSource =getDbSourceBydbKey(dbSource,dbKey);
		DruidPooledConnection conn = dataSource.getConnection();
		return conn;
	}

	/**
     * Executes the SQL statement in this <code>PreparedStatement</code> object,
     * which must be an SQL Data Manipulation Language (DML) statement, such as <code>INSERT</code>, <code>UPDATE</code> or
     * <code>DELETE</code>; or an SQL statement that returns nothing,
     * such as a DDL statement.
     */
/*	public static int update(DbSource dbSource,final String dbKey, String sql, Object... param)
	{
		int effectCount = 0;
		JdbcTemplate jdbcTemplate = getJdbcTemplate(dbSource,dbKey);

		if (ArrayUtils.isEmpty(param)) {
			effectCount = jdbcTemplate.update(sql);
		} else {
			effectCount = jdbcTemplate.update(sql, param);
		}
		return effectCount;
	}*/


/*
	public static Object findOne(DbSource dbSource,final String dbKey, String sql, Object... param) {
		List<Map<String, Object>> list;

		list = findList(dbSource,dbKey, sql, param);


		if(ListUtils.isNullOrEmpty(list))
		{
			logger.error("Except one, but not find actually");
		}

		if(list.size() > 1)
		{
			logger.error("Except one, but more than one actually");
		}

		return list.get(0);
	}*/



	/**
	 * 直接sql查询 根据clazz返回单个实例
	 * @param dbKey 数据源标识
	 * @param sql 执行sql语句
	 * @param param
	 * @return
	 */
/*	@SuppressWarnings("unchecked")
	public static <T> Object findOne(DbSource dbSource,final String dbKey, String sql, Class<T> clazz, Object... param) {
		Map<String, Object> map = (Map<String, Object>) findOne(dbSource,dbKey, sql, param);
		return ReflectHelper.setAll(clazz, map);
	}*/


	public static List<Map<String, Object>> findList(DbSource dbSource,final String dbKey, String sql, List<Object> param) throws SQLException {
		List<Map<String, Object>> list=new ArrayList<Map<String, Object>>();
		Map<String, Object> map = new HashMap<>();
		DruidPooledConnection conn=null;
		PreparedStatement statement=null;
		ResultSet resultSet=null;
		try {
			conn = getDruidPool(dbSource,dbKey);
			if(conn==null){
				map.put("code",1);
				map.put("msg","数据库连接失败");
				list.add(map);
				return list;
			}

			if (param.size()==0) {
				 statement = conn.prepareStatement(sql);
				 resultSet=statement.executeQuery();
				ResultSetMetaData rsMeta = statement.getMetaData();
				while (resultSet.next()) {
					map = Result2Map(resultSet, rsMeta);
					list.add(map);
				}
			} else {
				 statement = conn.prepareStatement(sql);
				for(int i=1;i<=param.size();i++){
					statement.setString(i,param.get(i-1).toString());
				}
				resultSet=statement.executeQuery();
				ResultSetMetaData rsMeta = statement.getMetaData();
				while (resultSet.next()) {
					map = Result2Map(resultSet, rsMeta);
					list.add(map);
				}
			}
			if(null != conn && null != statement && null != resultSet){
				try {
					resultSet.close();
					statement.close();
					conn.close();
				} catch (SQLException throwables) {
					throwables.printStackTrace();
				}
			}
		} catch (SQLException throwables) {
			logger.info("获取数据失败"+ ExceptionUtil.getExceptionMessage(throwables));
		}finally {
			if(null != conn ) {
				conn.close();
			}
			if(null != statement){
				statement.close();
			}
			if( null != resultSet){
				resultSet.close();
			}
		}
		return list;
	}



	public static void close(DruidPooledConnection connection, PreparedStatement statement, ResultSet resultSet){

	}



	private static Map<String, Object> Result2Map(ResultSet rs, ResultSetMetaData meta) throws SQLException {
		Map<String, Object> map = new HashMap<String, Object>();
		for (int i = 1; i <= meta.getColumnCount(); i++) {
			map.put(meta.getColumnLabel(i), rs.getObject(meta.getColumnLabel(i)));
		}
		return map;
	}



	/**
	 * 通过dbkey,获取数据源
	 * @param dbKey
	 * @return
	 */
	public static DruidDataSource getDbSourceBydbKey(DbSource dynamicSourceEntity,final String dbKey) {
		//先判断缓存中是否存在数据库链接
		DruidDataSource cacheDbSource = ResourceUtil.getCacheBasicDataSource(dbKey);
		if(cacheDbSource!=null && !cacheDbSource.isClosed()){
			logger.debug("--------getDbSourceBydbKey------------------从缓存中获取DB连接-------------------");
			return cacheDbSource;
		}else{
			DruidDataSource dataSource = getJdbcDataSource(dynamicSourceEntity);
			ResourceUtil.putCacheBasicDataSource(dbKey, dataSource);
			logger.info("--------getDbSourceBydbKey------------------创建DB数据库连接-------------------");
			return dataSource;
		}
	}







}
