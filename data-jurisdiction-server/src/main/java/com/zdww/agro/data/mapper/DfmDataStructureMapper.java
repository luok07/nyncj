package com.zdww.agro.data.mapper;

import com.zdww.agro.data.entity.DfmDataStructure;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 数据访问>数据结构配置Mapper接口
 * 
 * @author
 * @date 2021-07-24
 */
@Mapper
public interface DfmDataStructureMapper 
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
     * 删除数据访问>数据结构配置
     * 
     * @param id 数据访问>数据结构配置ID
     * @return 结果
     */
    public int deleteDfmDataStructureById(Long id);

    /**
     * 批量删除数据访问>数据结构配置
     * 
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    public int deleteDfmDataStructureByIds(String[] ids);

    Long[] getAllStructureIdByInterfaceId(Long interfaceId);

    int delStructureIdByIds(Long[] ids);

    int delStructureIdByInterfaceId(Long interfaceId);
}
