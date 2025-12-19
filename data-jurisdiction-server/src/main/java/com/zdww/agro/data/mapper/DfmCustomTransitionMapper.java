package com.zdww.agro.data.mapper;

import com.zdww.agro.data.entity.DfmCustomTransition;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 自定义规则Mapper接口
 * 
 * @author
 * @date 2021-07-24
 */
@Mapper
public interface DfmCustomTransitionMapper 
{
    /**
     * 查询自定义规则
     * 
     * @param id 自定义规则ID
     * @return 自定义规则
     */
    public DfmCustomTransition selectDfmCustomTransitionById(Long id);

    /**
     * 查询自定义规则列表
     * 
     * @param dfmCustomTransition 自定义规则
     * @return 自定义规则集合
     */
    public List<DfmCustomTransition> selectDfmCustomTransitionList(DfmCustomTransition dfmCustomTransition);

    /**
     * 新增自定义规则
     * 
     * @param dfmCustomTransition 自定义规则
     * @return 结果
     */
    public int insertDfmCustomTransition(DfmCustomTransition dfmCustomTransition);

    /**
     * 修改自定义规则
     * 
     * @param dfmCustomTransition 自定义规则
     * @return 结果
     */
    public int updateDfmCustomTransition(DfmCustomTransition dfmCustomTransition);

    /**
     * 删除自定义规则
     * 
     * @param id 自定义规则ID
     * @return 结果
     */
    public int deleteDfmCustomTransitionById(Long id);

    /**
     * 批量删除自定义规则
     * 
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    public int deleteDfmCustomTransitionByIds(String[] ids);

    int delTransitionByIds(Long[] ids);
}
