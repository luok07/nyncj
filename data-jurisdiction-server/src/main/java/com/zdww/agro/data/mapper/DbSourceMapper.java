package com.zdww.agro.data.mapper;
import com.zdww.agro.data.entity.DbSource;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 多数据源管理Mapper接口
 * 
 * @author wumh
 * @date 2021-07-21
 */
@Mapper
public interface DbSourceMapper 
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
     * 删除多数据源管理
     * 
     * @param id 多数据源管理ID
     * @return 结果
     */
    public int deleteDbSourceById(Long id);

    /**
     * 批量删除多数据源管理
     * 
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    public int deleteDbSourceByIds(Long[] ids);
}
