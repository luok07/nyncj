package com.zdww.agro.message.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.zdww.agro.message.entity.MessageQuota;
import com.zdww.agro.message.service.IMessageQuotaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;


/**
 * 文件配额管理Controller
 * 
 * @author wumh
 * @date 2021-08-06
 */
@Controller
@RequestMapping("/messageQuota")
public class MessageQuotaController
{
    @Autowired
    private IMessageQuotaService messageQuotaService;

    /**
     * 查询信息配额列表
     */
    @GetMapping("/list")
    @ResponseBody
    public List<MessageQuota> list(MessageQuota messageQuota)
    {
        List<MessageQuota> list = messageQuotaService.selectMessageQuotaList(messageQuota);
        return list;
    }


    /**
     * 新增信息配额
     */
    @PostMapping("/add")
    @ResponseBody
    public Map<String,Object> add(@RequestBody MessageQuota messageQuota)
    {
        Map<String,Object> j=new HashMap<String,Object>();
        MessageQuota MessageQuotaCh=new MessageQuota();
        MessageQuotaCh.setAppId(messageQuota.getAppName());
        List<MessageQuota> messageQuotaList = messageQuotaService.selectMessageQuotaList(MessageQuotaCh);
        if(messageQuotaList.size()>0){
            j.put("code",1);
            j.put("msg","该应用配额已存在");
        }else{
            messageQuota.setUsedQuantity(new Long(0));
            messageQuota.setSurplus(messageQuota.getTotalCapacity());
            int row =messageQuotaService.insertMessageQuota(messageQuota);
            if(row>0){
                j.put("code",0);
                j.put("msg","新增成功");
            }else{
                j.put("code",1);
                j.put("msg","新增失败");
            }
        }
        return j;
    }

    @PostMapping("/edit")
    @ResponseBody
    public Map<String,Object> editSave(@RequestBody MessageQuota messageQuota)
    {
        Map<String,Object> j=new HashMap<String,Object>();
        int row=messageQuotaService.updateMessageQuota(messageQuota);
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
        int row=messageQuotaService.deleteMessageQuotaById(id);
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
