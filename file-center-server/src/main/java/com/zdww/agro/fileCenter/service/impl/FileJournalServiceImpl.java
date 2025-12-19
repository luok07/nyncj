package com.zdww.agro.fileCenter.service.impl;

import java.util.List;

import com.zdww.agro.fileCenter.core.utils.Convert;
import com.zdww.agro.fileCenter.entity.FileJournal;
import com.zdww.agro.fileCenter.mapper.FileJournalMapper;
import com.zdww.agro.fileCenter.service.IFileJournalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


/**
 * 文件日志Service业务层处理
 * 
 * @author
 * @date 2021-08-06
 */
@Service
public class FileJournalServiceImpl implements IFileJournalService
{
    @Autowired
    private FileJournalMapper fileJournalMapper;

    /**
     * 查询文件日志
     * 
     * @param id 文件日志ID
     * @return 文件日志
     */
    @Override
    public FileJournal selectFileJournalById(Long id)
    {
        return fileJournalMapper.selectFileJournalById(id);
    }

    /**
     * 查询文件日志列表
     * 
     * @param fileJournal 文件日志
     * @return 文件日志
     */
    @Override
    public List<FileJournal> selectFileJournalList(FileJournal fileJournal)
    {
        return fileJournalMapper.selectFileJournalList(fileJournal);
    }

    /**
     * 新增文件日志
     * 
     * @param fileJournal 文件日志
     * @return 结果
     */
    @Override
    public int insertFileJournal(FileJournal fileJournal)
    {
        return fileJournalMapper.insertFileJournal(fileJournal);
    }

    /**
     * 修改文件日志
     * 
     * @param fileJournal 文件日志
     * @return 结果
     */
    @Override
    public int updateFileJournal(FileJournal fileJournal)
    {
        return fileJournalMapper.updateFileJournal(fileJournal);
    }




    /**
     * 删除文件日志信息
     * 
     * @param id 文件日志ID
     * @return 结果
     */
    @Override
    public int deleteFileJournalById(Long id)
    {
        return fileJournalMapper.deleteFileJournalById(id);
    }
}
