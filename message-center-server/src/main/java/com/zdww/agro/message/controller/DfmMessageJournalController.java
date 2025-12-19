package com.zdww.agro.message.controller;

import java.util.List;
import java.util.Map;

import com.zdww.agro.message.entity.DfmMessageJournal;
import com.zdww.agro.message.service.IDfmMessageJournalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;


/**
 * 消息日志Controller
 * 
 * @author
 * @date 2021-08-05
 */
@Controller
@RequestMapping("/journal")
public class DfmMessageJournalController
{

    @Autowired
    private IDfmMessageJournalService dfmMessageJournalService;

    /**
     * 查询日志列表
     */
    @GetMapping("/list")
    @ResponseBody
    public List<DfmMessageJournal> list(DfmMessageJournal dfmMessageJournal)
    {
        List<DfmMessageJournal> list = dfmMessageJournalService.selectDfmMessageJournalList(dfmMessageJournal);
        return list;
    }


}
