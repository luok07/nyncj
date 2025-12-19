package com.zdww.agro.fileCenter.mapper;

import com.zdww.agro.fileCenter.entity.FileJournal;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 文件日志Mapper接口
 * 
 * @author
 * @date 2021-08-06
 */
@Mapper
public interface FileJournalMapper 
{
    /**
     * 查询文件日志
     * 
     * @param id 文件日志ID
     * @return 文件日志
     */
    public FileJournal selectFileJournalById(Long id);

    /**
     * 查询文件日志列表
     * 
     * @param fileJournal 文件日志
     * @return 文件日志集合
     */
    public List<FileJournal> selectFileJournalList(FileJournal fileJournal);

    /**
     * 新增文件日志
     * 
     * @param fileJournal 文件日志
     * @return 结果
     */
    public int insertFileJournal(FileJournal fileJournal);

    /**
     * 修改文件日志
     * 
     * @param fileJournal 文件日志
     * @return 结果
     */
    public int updateFileJournal(FileJournal fileJournal);

    /**
     * 删除文件日志
     * 
     * @param id 文件日志ID
     * @return 结果
     */
    public int deleteFileJournalById(Long id);

    /**
     * 批量删除文件日志
     * 
     * @param ids 需要删除的数据ID
     * @return 结果
     */
    public int deleteFileJournalByIds(String[] ids);
}
