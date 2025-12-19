package com.zdww.agro.fileCenter.service;

import com.zdww.agro.fileCenter.entity.FileJournal;

import java.util.List;

/**
 * 文件日志Service接口
 * 
 * @author
 * @date 2021-08-06
 */
public interface IFileJournalService 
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
     * 删除文件日志信息
     * 
     * @param id 文件日志ID
     * @return 结果
     */
    public int deleteFileJournalById(Long id);
}
