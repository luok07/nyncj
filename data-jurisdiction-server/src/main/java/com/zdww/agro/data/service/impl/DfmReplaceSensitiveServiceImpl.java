package com.zdww.agro.data.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.zdww.agro.data.mapper.DfmReplaceSensitiveMapper;
import com.zdww.agro.data.entity.DfmReplaceSensitive;
import com.zdww.agro.data.service.IDfmReplaceSensitiveService;

/**
 * 字段脱敏规则Service业务层处理
 * 
 * @author
 * @date 2021-07-24
 */
@Service
public class DfmReplaceSensitiveServiceImpl implements IDfmReplaceSensitiveService 
{
    @Autowired
    private DfmReplaceSensitiveMapper dfmReplaceSensitiveMapper;

    /**
     * 查询字段脱敏规则
     * 
     * @param id 字段脱敏规则ID
     * @return 字段脱敏规则
     */
    @Override
    public DfmReplaceSensitive selectDfmReplaceSensitiveById(Long id)
    {
        return dfmReplaceSensitiveMapper.selectDfmReplaceSensitiveById(id);
    }

    /**
     * 查询字段脱敏规则列表
     * 
     * @param dfmReplaceSensitive 字段脱敏规则
     * @return 字段脱敏规则
     */
    @Override
    public List<DfmReplaceSensitive> selectDfmReplaceSensitiveList(DfmReplaceSensitive dfmReplaceSensitive)
    {
        return dfmReplaceSensitiveMapper.selectDfmReplaceSensitiveList(dfmReplaceSensitive);
    }

    /**
     * 新增字段脱敏规则
     * 
     * @param dfmReplaceSensitive 字段脱敏规则
     * @return 结果
     */
    @Override
    public int insertDfmReplaceSensitive(DfmReplaceSensitive dfmReplaceSensitive)
    {
        return dfmReplaceSensitiveMapper.insertDfmReplaceSensitive(dfmReplaceSensitive);
    }

    /**
     * 修改字段脱敏规则
     * 
     * @param dfmReplaceSensitive 字段脱敏规则
     * @return 结果
     */
    @Override
    public int updateDfmReplaceSensitive(DfmReplaceSensitive dfmReplaceSensitive)
    {
        return dfmReplaceSensitiveMapper.updateDfmReplaceSensitive(dfmReplaceSensitive);
    }



    /**
     * 删除字段脱敏规则信息
     * 
     * @param id 字段脱敏规则ID
     * @return 结果
     */
    public int deleteDfmReplaceSensitiveById(Long id)
    {
        return dfmReplaceSensitiveMapper.deleteDfmReplaceSensitiveById(id);
    }
}
