package com.zdww.agro.data.service;

import com.zdww.agro.data.entity.DataaccessInterface;
import com.zdww.agro.data.entity.DfmDataStructure;

import java.util.List;


/**
 * 数据访问接口Service接口
 * 
 * @author
 * @date 2021-07-23
 */
public interface IDataaccessInterfaceService 
{
    /**
     * 查询数据访问接口
     * 
     * @param interfaceId 数据访问接口ID
     * @return 数据访问接口
     */
    public DataaccessInterface selectDataaccessInterfaceById(Long interfaceId);

    /**
     * 查询数据访问接口列表
     * 
     * @param dataaccessInterface 数据访问接口
     * @return 数据访问接口集合
     */
    public List<DataaccessInterface> selectDataaccessInterfaceList(DataaccessInterface dataaccessInterface);

    /**
     * 新增数据访问接口
     * 
     * @param dataaccessInterface 数据访问接口
     * @return 结果
     */
    public int insertDataaccessInterface(DataaccessInterface dataaccessInterface);

    /**
     * 修改数据访问接口
     * 
     * @param dataaccessInterface 数据访问接口
     * @return 结果
     */
    public int updateDataaccessInterface(DataaccessInterface dataaccessInterface);

    /**
     * 批量删除数据访问接口
     * 
     * @param interfaceIds 需要删除的数据访问接口ID
     * @return 结果
     */
    public int deleteDataaccessInterfaceByIds(Long[] interfaceIds);

    /**
     * 删除数据访问接口信息
     * 
     * @param interfaceId 数据访问接口ID
     * @return 结果
     */
    public int deleteDataaccessInterfaceById(Long interfaceId);

    String getMysql(List<DfmDataStructure> dfmDataStructureList);

    String getSqlserver(List<DfmDataStructure> dfmDataStructureList);

    String getOracle(List<DfmDataStructure> dfmDataStructureList);

}
