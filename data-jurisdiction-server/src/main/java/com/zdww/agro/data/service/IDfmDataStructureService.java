package com.zdww.agro.data.service;

import com.zdww.agro.data.entity.DbSource;
import com.zdww.agro.data.entity.DfmDataStructure;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

/**
 * 数据访问>数据结构配置Service接口
 * 
 * @author
 * @date 2021-07-24
 */
public interface IDfmDataStructureService 
{
    /**
     * 查询数据访问>数据结构配置
     * 
     * @param id 数据访问>数据结构配置ID
     * @return 数据访问>数据结构配置
     */
    public DfmDataStructure selectDfmDataStructureById(Long id);

    /**
     * 查询数据访问>数据结构配置列表
     * 
     * @param dfmDataStructure 数据访问>数据结构配置
     * @return 数据访问>数据结构配置集合
     */
    public List<DfmDataStructure> selectDfmDataStructureList(DfmDataStructure dfmDataStructure);

    /**
     * 新增数据访问>数据结构配置
     * 
     * @param dfmDataStructure 数据访问>数据结构配置
     * @return 结果
     */
    public int insertDfmDataStructure(DfmDataStructure dfmDataStructure);

    /**
     * 修改数据访问>数据结构配置
     * 
     * @param dfmDataStructure 数据访问>数据结构配置
     * @return 结果
     */
    public int updateDfmDataStructure(DfmDataStructure dfmDataStructure);



    /**
     * 删除数据访问>数据结构配置信息
     * 
     * @param id 数据访问>数据结构配置ID
     * @return 结果
     */
    public int deleteDfmDataStructureById(Long id);


    /**
     * 通过执行sql获得该sql语句中的字段集合
     * @param sql 报表sql
     * @return
     */
    public List<Map<String, Object>> getSqlFields(DbSource dbSource, String sql) throws SQLException;

    public Long[] getAllStructureIdByInterfaceId(Long interfaceId);

    public int delStructureIdByInterfaceId(Long interfaceId);

}
