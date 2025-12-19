package com.zdww.agro.fileCenter.controller;

import com.zdww.agro.fileCenter.entity.FileJournal;
import com.zdww.agro.fileCenter.service.IFileJournalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

/**
 * 【请填写功能名称】Controller
 * 
 * @author
 * @date 2021-08-05
 */
@Controller
@RequestMapping("/fileJournal")
public class FileJournalController
{
    @Autowired
    private IFileJournalService fileJournalService;

    /**
     * 查询日志列表
     */
    @GetMapping("/list")
    @ResponseBody
    public List<FileJournal> list(FileJournal FileJournal)
    {
        List<FileJournal> list = fileJournalService.selectFileJournalList(FileJournal);
        return list;
    }


}
