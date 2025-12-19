package com.zdww.agro.data.mapper;

import com.zdww.agro.data.entity.DfmDesensitizationRule;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;


/**
 * 【请填写功能名称】Mapper接口
 * 
 * @author
 * @date 2021-07-27
 */
@Mapper
public interface DfmDesensitizationRuleMapper 
{
    /**
     * 查询【请填写功能名称】
     * 
     * @param id 【请填写功能名称】ID
     * @return 【请填写功能名称】
     */
    public DfmDesensitizationRule selectDfmDesensitizationRuleById(Long id);

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param dfmDesensitizationRule 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public List<DfmDesensitizationRule> selectDfmDesensitizationRuleList(DfmDesensitizationRule dfmDesensitizationRule);

    /**
     * 新增【请填写功能名称】
     * 
     * @param dfmDesensitizationRule 【请填写功能名称】
     * @return 结果
     */
    public int insertDfmDesensitizationRule(DfmDesensitizationRule dfmDesensitizationRule);

    /**
     * 修改【请填写功能名称】
     * 
     * @param dfmDesensitizationRule 【请填写功能名称】
     * @return 结果
     */
    public int updateDfmDesensitizationRule(DfmDesensitizationRule dfmDesensitizationRule);

    /**
     * 删除【请填写功能名称】
     * 
     * @param id 【请填写功能名称】ID
     * @return 结果
     */
    public int deleteDfmDesensitizationRuleById(Long id);

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    public int deleteDfmDesensitizationRuleByIds(String[] ids);
}
