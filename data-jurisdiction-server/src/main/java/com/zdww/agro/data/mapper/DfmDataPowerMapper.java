package com.zdww.agro.data.mapper;

import com.zdww.agro.data.entity.DfmDataPower;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 数据权限Mapper接口
 * 
 * @author
 * @date 2021-07-24
 */
@Mapper
public interface DfmDataPowerMapper 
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
     * 删除数据权限
     * 
     * @param id 数据权限ID
     * @return 结果
     */
    public int deleteDfmDataPowerById(Long id);

    /**
     * 批量删除数据权限
     * 
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    public int deleteDfmDataPowerByIds(String[] ids);

    int deleteDfmDataPowerByInterfaceId(Long interfaceId);
}
