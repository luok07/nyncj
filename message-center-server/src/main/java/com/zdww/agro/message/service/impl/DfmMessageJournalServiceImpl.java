package com.zdww.agro.message.service.impl;

import java.util.List;

import com.zdww.agro.message.core.utils.Convert;
import com.zdww.agro.message.entity.DfmMessageJournal;
import com.zdww.agro.message.mapper.DfmMessageJournalMapper;
import com.zdww.agro.message.service.IDfmMessageJournalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


/**
 * 【请填写功能名称】Service业务层处理
 * 
 * @author
 * @date 2021-08-05
 */
@Service
public class DfmMessageJournalServiceImpl implements IDfmMessageJournalService
{
    @Autowired
    private DfmMessageJournalMapper dfmMessageJournalMapper;

    /**
     * 查询【请填写功能名称】
     * 
     * @param id 【请填写功能名称】ID
     * @return 【请填写功能名称】
     */
    @Override
    public DfmMessageJournal selectDfmMessageJournalById(Long id)
    {
        return dfmMessageJournalMapper.selectDfmMessageJournalById(id);
    }

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param dfmMessageJournal 【请填写功能名称】
     * @return 【请填写功能名称】
     */
    @Override
    public List<DfmMessageJournal> selectDfmMessageJournalList(DfmMessageJournal dfmMessageJournal)
    {
        return dfmMessageJournalMapper.selectDfmMessageJournalList(dfmMessageJournal);
    }

    /**
     * 新增【请填写功能名称】
     * 
     * @param dfmMessageJournal 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int insertDfmMessageJournal(DfmMessageJournal dfmMessageJournal)
    {
        return dfmMessageJournalMapper.insertDfmMessageJournal(dfmMessageJournal);
    }

    /**
     * 修改【请填写功能名称】
     * 
     * @param dfmMessageJournal 【请填写功能名称】
     * @return 结果
     */
    @Override
    public int updateDfmMessageJournal(DfmMessageJournal dfmMessageJournal)
    {
        return dfmMessageJournalMapper.updateDfmMessageJournal(dfmMessageJournal);
    }

    /**
     * 删除【请填写功能名称】对象
     * 
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    @Override
    public int deleteDfmMessageJournalByIds(String ids)
    {
        return dfmMessageJournalMapper.deleteDfmMessageJournalByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除【请填写功能名称】信息
     * 
     * @param id 【请填写功能名称】ID
     * @return 结果
     */
    @Override
    public int deleteDfmMessageJournalById(Long id)
    {
        return dfmMessageJournalMapper.deleteDfmMessageJournalById(id);
    }
}
