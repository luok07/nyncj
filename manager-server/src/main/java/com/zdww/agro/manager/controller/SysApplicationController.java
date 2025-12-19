package com.zdww.agro.manager.controller;

import com.zdww.agro.manager.model.PageResult;
import com.zdww.agro.manager.model.SysApplication;
import com.zdww.agro.manager.service.SysApplicationService;
import com.zdww.agro.manager.utils.TimeHelper;
import com.zdww.agro.manager.utils.UUIDTool;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 系统管理 - 应用管理
 *
 * @author shiwh
 */
@RestController
@RequestMapping("/application")
public class SysApplicationController {

    private Logger logger = LoggerFactory.getLogger(SysApplicationController.class);

    @Autowired
    private SysApplicationService sysApplicationService;


    /**
     * 查询多个应用
     * @param map
     * @return
     */
    @PostMapping(value = "/getApplicationInfoList")
    public PageResult getApplicationList(@RequestBody Map<String, String> map){
        int page = 0;
        int pageSize = 0;
        String applicationName = "";
        String applicationState = "";
        if(map.containsKey("page")){
            page = Integer.parseInt(map.get("page"));
        }
        if(map.containsKey("pageSize")){
            pageSize = Integer.parseInt(map.get("pageSize"));
        }
        if(map.containsKey("applicationName")){
            applicationName = map.get("applicationName");
        }
        if(map.containsKey("applicationState")){
            applicationState = map.get("applicationState");
        }
        PageResult pageResult = new PageResult();
        try{
            pageResult.setData(sysApplicationService.getApplicationList(applicationName, applicationState,pageSize, page * pageSize));
            List<SysApplication> list = sysApplicationService.getApplicationList(applicationName, applicationState,0, 0);
            pageResult.setTotalCount(list.size());
        }catch (Exception e){
            logger.error("获取多个应用信息异常：" + e.getMessage());
        }
        return pageResult;
    }

    /**
     * 查询单个应用
     * @param map
     * @return
     */
    @PostMapping(value = "/getApplicationOne")
    public SysApplication getApplicationOne(@RequestBody Map<String, String> map){
        String applicationName = "";
        String applicationCode = "";
        String applicationId = "";
        if(map.containsKey("applicationName")){
            applicationName = map.get("applicationName");
        }
        if(map.containsKey("applicationCode")){
            applicationCode = map.get("applicationCode");
        }
        if(map.containsKey("applicationId")){
            applicationId = map.get("applicationId");
        }
        SysApplication sysApplication = null;
        try{
            sysApplication = sysApplicationService.getApplicationOne(applicationName,applicationCode,applicationId);
        }catch (Exception e){
            logger.error("获取单个应用信息异常：" + e.getMessage());
        }
        return sysApplication;

    }

    /**
     * 保存应用信息
     * @param sysApplication
     * @return
     */
    @PostMapping(value = "/addApplication")
    public int addApplication(@RequestBody SysApplication sysApplication){
        sysApplication.setApplicationId(UUIDTool.getUUID());
        sysApplication.setApplicationState("1");
        sysApplication.setCreateTime(TimeHelper.getCurrentTime());
        int result = 0;
        try{
            result = sysApplicationService.saveApplication(sysApplication);
        }catch (Exception e){
            logger.error("保存应用信息异常：" + e.getMessage());
        }
        return result;
    }

    /**
     * 更新应用信息
     * @param sysApplication
     * @return
     */
    @PostMapping(value = "/updateApplication")
    public int updateApplication(@RequestBody SysApplication sysApplication){
        sysApplication.setCreateTime(TimeHelper.getCurrentTime());
        int result = 0;
        try{
            result = sysApplicationService.updateApplication(sysApplication);
        }catch (Exception e){
            logger.error("更新应用信息异常：" + e.getMessage());
        }
        return result;
    }

    /**
     * 删除应用信息
     * @param applicationId
     * @return
     */
    @GetMapping(value = "/deleteApplication")
    public int deleteApplication(@RequestParam String applicationId){
        int result = 0;
        try{
            result = sysApplicationService.deleteApplication(applicationId);
        }catch (Exception e){
            logger.error("删除应用信息异常：" + e.getMessage());
        }
        return result;
    }

}
