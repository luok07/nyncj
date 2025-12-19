package com.zdww.agro.data.service.impl;
import com.zdww.agro.data.entity.DbSource;
import com.zdww.agro.data.mapper.DbSourceMapper;
import com.zdww.agro.data.service.IDbSourceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * 多数据源管理Service业务层处理
 * 
 * @author wumh
 * @date 2021-07-21
 */
@Service
public class DbSourceServiceImpl implements IDbSourceService
{
    @Autowired
    private DbSourceMapper dbSourceMapper;
    @Autowired
    private RedisTemplate redisTemplate;
    /**
     * 查询多数据源管理
     * 
     * @param id 多数据源管理ID
     * @return 多数据源管理
     */
    @Override
    public DbSource selectDbSourceById(Long id)
    {
        DbSource dbSource=(DbSource)redisTemplate.opsForValue().get("dbSource_"+id);
        if (dbSource==null){
            dbSource= dbSourceMapper.selectDbSourceById(id);
            //放入缓存中
            redisTemplate.opsForValue().set("dbSource_"+id, dbSource, 5, TimeUnit.MINUTES);
        }
        return dbSource;
    }





    /**
     * 查询多数据源管理列表
     * 
     * @param dbSource 多数据源管理
     * @return 多数据源管理
     */
    @Override
    public List<DbSource> selectDbSourceList(DbSource dbSource)
    {
        return dbSourceMapper.selectDbSourceList(dbSource);
    }

    /**
     * 新增多数据源管理
     * 
     * @param dbSource 多数据源管理
     * @return 结果
     */
    @Override
    public int insertDbSource(DbSource dbSource)
    {
        return dbSourceMapper.insertDbSource(dbSource);
    }

    /**
     * 修改多数据源管理
     * 
     * @param dbSource 多数据源管理
     * @return 结果
     */
    @Override
    public int updateDbSource(DbSource dbSource)
    {
        return dbSourceMapper.updateDbSource(dbSource);
    }

    /**
     * 批量删除多数据源管理
     * 
     * @param ids 需要删除的多数据源管理ID
     * @return 结果
     */
    @Override
    public int deleteDbSourceByIds(Long[] ids)
    {
        return dbSourceMapper.deleteDbSourceByIds(ids);
    }

    /**
     * 删除多数据源管理信息
     * 
     * @param id 多数据源管理ID
     * @return 结果
     */
    @Override
    public int deleteDbSourceById(Long id)
    {
        return dbSourceMapper.deleteDbSourceById(id);
    }

    @Override
    public Connection connectDatabase(DbSource dbSource) throws SQLException {
        return DriverManager.getConnection(dbSource.getDataSourceUrl(),dbSource.getDatabaseUserName(), dbSource.getDatabasePassword());
    }
}
