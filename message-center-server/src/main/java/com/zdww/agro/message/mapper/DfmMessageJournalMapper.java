package com.zdww.agro.message.mapper;

import com.zdww.agro.message.entity.DfmMessageJournal;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 【请填写功能名称】Mapper接口
 * 
 * @author
 * @date 2021-08-05
 */
@Mapper
public interface DfmMessageJournalMapper 
{
    /**
     * 查询【请填写功能名称】
     * 
     * @param id 【请填写功能名称】ID
     * @return 【请填写功能名称】
     */
    public DfmMessageJournal selectDfmMessageJournalById(Long id);

    /**
     * 查询【请填写功能名称】列表
     * 
     * @param dfmMessageJournal 【请填写功能名称】
     * @return 【请填写功能名称】集合
     */
    public List<DfmMessageJournal> selectDfmMessageJournalList(DfmMessageJournal dfmMessageJournal);

    /**
     * 新增【请填写功能名称】
     * 
     * @param dfmMessageJournal 【请填写功能名称】
     * @return 结果
     */
    public int insertDfmMessageJournal(DfmMessageJournal dfmMessageJournal);

    /**
     * 修改【请填写功能名称】
     * 
     * @param dfmMessageJournal 【请填写功能名称】
     * @return 结果
     */
    public int updateDfmMessageJournal(DfmMessageJournal dfmMessageJournal);

    /**
     * 删除【请填写功能名称】
     * 
     * @param id 【请填写功能名称】ID
     * @return 结果
     */
    public int deleteDfmMessageJournalById(Long id);

    /**
     * 批量删除【请填写功能名称】
     * 
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    public int deleteDfmMessageJournalByIds(String[] ids);
}
