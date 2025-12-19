package com.zdww.agro.message.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.zdww.agro.message.entity.MessageQuota;
import com.zdww.agro.message.entity.MessageTemplate;
import com.zdww.agro.message.service.IMessageTemplateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;


/**
 * 消息模板Controller
 * 
 * @author wumh
 * @date 2021-08-07
 */
@Controller
@RequestMapping("/template")
public class MessageTemplateController
{

    @Autowired
    private IMessageTemplateService messageTemplateService;

    /**
     * 查询信息配额列表
     */
    @GetMapping("/list")
    @ResponseBody
    public List<MessageTemplate> list(MessageTemplate messageTemplate)
    {
        List<MessageTemplate> list = messageTemplateService.selectMessageTemplateList(messageTemplate);
        return list;
    }


    /**
     * 新增信息配额
     */
    @PostMapping("/add")
    @ResponseBody
    public Map<String,Object> add(@RequestBody MessageTemplate messageTemplate)
    {
        Map<String,Object> j=new HashMap<String,Object>();
            int row =messageTemplateService.insertMessageTemplate(messageTemplate);
            if(row>0){
                j.put("code",0);
                j.put("msg","新增成功");
            }else{
                j.put("code",1);
                j.put("msg","新增失败");
            }
        return j;
    }

    @PostMapping("/edit")
    @ResponseBody
    public Map<String,Object> editSave(@RequestBody MessageTemplate messageTemplate)
    {
        Map<String,Object> j=new HashMap<String,Object>();
        int row=messageTemplateService.updateMessageTemplate(messageTemplate);
        if(row>0){
            j.put("code",0);
            j.put("msg","修改成功");
        }else{
            j.put("code",1);
            j.put("msg","修改失败");
        }
        return j;
    }

    /**
     * 删除多数据源管理
     */
    @GetMapping("/remove/{id}")
    @ResponseBody
    public Map<String,Object> remove(@PathVariable("id") Long id)
    {
        Map<String,Object> j=new HashMap<String,Object>();
        int row=messageTemplateService.deleteMessageTemplateById(id);
        if(row>0){
            j.put("code",0);
            j.put("msg","删除成功");
        }else{
            j.put("code",1);
            j.put("msg","删除失败");
        }

        return j;
    }



}
