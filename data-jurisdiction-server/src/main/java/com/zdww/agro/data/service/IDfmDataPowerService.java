package com.zdww.agro.data.service;

import com.zdww.agro.data.entity.DfmDataPower;

import java.util.List;

/**
 * 数据权限Service接口
 * 
 * @author
 * @date 2021-07-24
 */
public interface IDfmDataPowerService 
{
    /**
     * 查询数据权限
     * 
     * @param id 数据权限ID
     * @return 数据权限
     */
    public DfmDataPower selectDfmDataPowerById(Long id);

    /**
     * 查询数据权限列表
     * 
     * @param dfmDataPower 数据权限
     * @return 数据权限集合
     */
    public List<DfmDataPower> selectDfmDataPowerList(DfmDataPower dfmDataPower);

    /**
     * 新增数据权限
     * 
     * @param dfmDataPower 数据权限
     * @return 结果
     */
    public int insertDfmDataPower(DfmDataPower dfmDataPower);

    /**
     * 修改数据权限
     * 
     * @param dfmDataPower 数据权限
     * @return 结果
     */
    public int updateDfmDataPower(DfmDataPower dfmDataPower);


    /**
     * 删除数据权限信息
     * 
     * @param id 数据权限ID
     * @return 结果
     */
    public int deleteDfmDataPowerById(Long id);

    int deleteDfmDataPowerByInterfaceId(Long interfaceId);

    public List<DfmDataPower> selectPowerList(DfmDataPower dfmDataPower);

}
