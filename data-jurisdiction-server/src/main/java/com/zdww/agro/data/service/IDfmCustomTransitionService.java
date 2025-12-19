package com.zdww.agro.data.service;

import com.zdww.agro.data.entity.DfmCustomTransition;

import java.util.List;

/**
 * 自定义规则Service接口
 * 
 * @author
 * @date 2021-07-24
 */
public interface IDfmCustomTransitionService 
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
     * 删除自定义规则信息
     * 
     * @param id 自定义规则ID
     * @return 结果
     */
    public int deleteDfmCustomTransitionById(Long id);

    int delTransitionByIds(Long[] ids);
}
