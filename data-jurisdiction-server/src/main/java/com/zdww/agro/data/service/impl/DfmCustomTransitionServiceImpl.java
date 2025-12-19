package com.zdww.agro.data.service.impl;

import com.zdww.agro.data.entity.DfmCustomTransition;
import com.zdww.agro.data.mapper.DfmCustomTransitionMapper;
import com.zdww.agro.data.service.IDfmCustomTransitionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 自定义规则Service业务层处理
 * 
 * @author
 * @date 2021-07-24
 */
@Service
public class DfmCustomTransitionServiceImpl implements IDfmCustomTransitionService
{
    @Autowired
    private DfmCustomTransitionMapper dfmCustomTransitionMapper;
    @Autowired
    private RedisTemplate redisTemplate;
    /**
     * 查询自定义规则
     * 
     * @param id 自定义规则ID
     * @return 自定义规则
     */
    @Override
    public DfmCustomTransition selectDfmCustomTransitionById(Long id)
    {
        return dfmCustomTransitionMapper.selectDfmCustomTransitionById(id);
    }

    /**
     * 查询自定义规则列表
     * 
     * @param dfmCustomTransition 自定义规则
     * @return 自定义规则
     */
    @Override
    public List<DfmCustomTransition> selectDfmCustomTransitionList(DfmCustomTransition dfmCustomTransition)
    {
        return dfmCustomTransitionMapper.selectDfmCustomTransitionList(dfmCustomTransition);
    }

    /**
     * 新增自定义规则
     * 
     * @param dfmCustomTransition 自定义规则
     * @return 结果
     */
    @Override
    public int insertDfmCustomTransition(DfmCustomTransition dfmCustomTransition)
    {
        redisTemplate.delete("customTransition");
        return dfmCustomTransitionMapper.insertDfmCustomTransition(dfmCustomTransition);
    }

    /**
     * 修改自定义规则
     * 
     * @param dfmCustomTransition 自定义规则
     * @return 结果
     */
    @Override
    public int updateDfmCustomTransition(DfmCustomTransition dfmCustomTransition)
    {
        redisTemplate.delete("customTransition");
        return dfmCustomTransitionMapper.updateDfmCustomTransition(dfmCustomTransition);
    }



    /**
     * 删除自定义规则信息
     * 
     * @param id 自定义规则ID
     * @return 结果
     */
    public int deleteDfmCustomTransitionById(Long id)
    {
        redisTemplate.delete("customTransition");
        return dfmCustomTransitionMapper.deleteDfmCustomTransitionById(id);
    }

    @Override
    public int delTransitionByIds(Long[] ids) {
        return dfmCustomTransitionMapper.delTransitionByIds(ids);
    }
}
