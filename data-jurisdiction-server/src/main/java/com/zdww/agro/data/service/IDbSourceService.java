package com.zdww.agro.data.service;


import com.zdww.agro.data.entity.DbSource;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

/**
 * 多数据源管理Service接口
 * 
 * @author wumh
 * @date 2021-07-21
 */
public interface IDbSourceService 
{
    /**
     * 查询多数据源管理
     * 
     * @param id 多数据源管理ID
     * @return 多数据源管理
     */
    public DbSource selectDbSourceById(Long id);

    /**
     * 查询多数据源管理列表
     * 
     * @param dbSource 多数据源管理
     * @return 多数据源管理集合
     */
    public List<DbSource> selectDbSourceList(DbSource dbSource);

    /**
     * 新增多数据源管理
     * 
     * @param dbSource 多数据源管理
     * @return 结果
     */
    public int insertDbSource(DbSource dbSource);

    /**
     * 修改多数据源管理
     * 
     * @param dbSource 多数据源管理
     * @return 结果
     */
    public int updateDbSource(DbSource dbSource);

    /**
     * 批量删除多数据源管理
     * 
     * @param ids 需要删除的多数据源管理ID
     * @return 结果
     */
    public int deleteDbSourceByIds(Long[] ids);

    /**
     * 删除多数据源管理信息
     * 
     * @param id 多数据源管理ID
     * @return 结果
     */
    public int deleteDbSourceById(Long id);

    Connection connectDatabase(DbSource dbSource) throws SQLException;
}
