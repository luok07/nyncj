package com.zdww.agro.manager.controller;

import com.zdww.agro.manager.dto.HisTaskInstance;
import com.zdww.agro.manager.dto.HistoricIdentityLinkDTO;
import com.zdww.agro.manager.dto.JsonResponse;
import com.zdww.agro.manager.dto.ProcessInstanceHis;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.activiti.engine.HistoryService;
import org.activiti.engine.history.*;
import org.apache.ibatis.annotations.Delete;
import org.springframework.beans.BeanUtils;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

/**
 * <div>公司名称 :   </div>
 * <div>项目名称 : HIP     </div>
 * <div>创建时间 : 2021年07月19日      </div>
 * <div>类描述	:  </div> </br>
 *
 * <div>@author guoyunfeng			  </div>
 * <div>@version 1.0  				  </div>
 */
@Slf4j
@RestController
@RequestMapping("/history")
@Api(value = "历史相关", tags = {"历史相关"})
public class HistoryController {
    @Resource
    private HistoryService historyService;

    @ApiOperation(value = "通过deploymentId查找历史流程实例", notes = "通过deploymentId查找历史流程实例")
    @GetMapping("/historyProcessInstance/{deploymentId}")
    public JsonResponse<ArrayList<ProcessInstanceHis>> getHistoryProcessInstance(@PathVariable("deploymentId") String deploymentId){
        HistoricProcessInstanceQuery historicProcessInstanceQuery = historyService.createHistoricProcessInstanceQuery();
        //通过流程名来查询
        if(deploymentId!=null&&!"".equals(deploymentId)){
            historicProcessInstanceQuery.deploymentId(deploymentId);
        }
        List<HistoricProcessInstance> list =historicProcessInstanceQuery.list();
        ArrayList<ProcessInstanceHis> result = new ArrayList<>();
        for(HistoricProcessInstance h:list){
            ProcessInstanceHis processInstanceHis = new ProcessInstanceHis();
            BeanUtils.copyProperties(h,processInstanceHis);
            result.add(processInstanceHis);
        }
        return JsonResponse.ok(result);
    }

    @ApiOperation(value = "删除历史流程实例", notes = "删除历史流程实例")
    @DeleteMapping("/histProcessInstance/{instanceId}")
    public JsonResponse<ArrayList<ProcessInstanceHis>> deleteHistoryInstance(@PathVariable("instanceId") String instanceId){
        historyService.deleteHistoricProcessInstance(instanceId);
        return JsonResponse.ok();
    }

    @ApiOperation(value = "删除历史任务", notes = "删除历史任务")
    @DeleteMapping("/histProcessTask/{taskId}")
    public JsonResponse<ArrayList<ProcessInstanceHis>> deleteHistProcessTask(@PathVariable("taskId") String taskId){
        historyService.deleteHistoricTaskInstance(taskId);
        return JsonResponse.ok();
    }

    @ApiOperation(value = "通过流程instanceId查询历史节点", notes = "通过流程instanceId查询历史节点")
    @GetMapping ("/historyTask/{instanceId}")
    public JsonResponse<List<HisTaskInstance>> revoke2(@PathVariable("instanceId") String instanceId){
        List<HistoricTaskInstance> htiList = historyService.createHistoricTaskInstanceQuery()
                .processInstanceId(instanceId)
                .orderByTaskCreateTime()
                .asc()
                .list();
        /* 循环历史流程节点，找到第一个流程 */
        ArrayList<HisTaskInstance> result = new ArrayList<>();
        for(HistoricTaskInstance his : htiList) {
            HisTaskInstance hti = new HisTaskInstance();
            BeanUtils.copyProperties(his,hti);
            result.add(hti);
        }
        return JsonResponse.ok(result);
    }

    @ApiOperation(value = "通过userId查找历史任务", notes = "通过userId查找历史任务")
    @GetMapping ("/findHistoryTask/{userId}/{pageNo}/{pageSize}")
    public JsonResponse<ArrayList<HisTaskInstance>> findHisTaskByName(@PathVariable("userId") String userId,
                                                                      @PathVariable ("pageNo") Integer pageNo,
                                                                      @PathVariable ("pageSize") Integer pageSize){
        HistoricTaskInstanceQuery historicTaskInstanceQuery = historyService.createHistoricTaskInstanceQuery();
        if(userId!=null&&!"".equals(userId)){
            historicTaskInstanceQuery.taskAssignee(userId);
        }
        List<HistoricTaskInstance> list = historicTaskInstanceQuery
                .orderByHistoricTaskInstanceStartTime()
                .desc()
                .listPage((pageNo-1)*pageSize,pageSize);
        return getArrayListJsonResponse(list);
    }

    private JsonResponse<ArrayList<HisTaskInstance>> getArrayListJsonResponse(List<HistoricTaskInstance> list) {
        ArrayList<HisTaskInstance> result = new ArrayList<>();
        for(HistoricTaskInstance h:list){
            HisTaskInstance hisTaskInstance = new HisTaskInstance();
            BeanUtils.copyProperties(h,hisTaskInstance);
            result.add(hisTaskInstance);
        }
        return JsonResponse.ok(result);
    }

    @ApiOperation(value = "查询历史任务的办理人表", notes = "查询历史任务的办理人表")
    @GetMapping ("/findHisPersonTask/{instanceId}")
    public JsonResponse<ArrayList<HistoricIdentityLinkDTO>> findHisPersonTask(@PathVariable("instanceId") String instanceId){
        List<HistoricIdentityLink> list = historyService.getHistoricIdentityLinksForProcessInstance(instanceId);
        ArrayList<HistoricIdentityLinkDTO> result = new ArrayList<>();
        for(int i = 0 ;i<list.size();i++){
            if(i==(list.size()-1)){
                continue;
            }
            HistoricIdentityLinkDTO historicIdentityLinkDTO = new HistoricIdentityLinkDTO();
            BeanUtils.copyProperties(list.get(i),historicIdentityLinkDTO);
            result.add(historicIdentityLinkDTO);
        }
        return JsonResponse.ok(result);
    }

    @ApiOperation(value = "查找所有历史流程实例", notes = "查找所有历史流程实例")
    @GetMapping ("/findhistProcessInstance/{pageNo}/{pageSize}")
    public JsonResponse<ArrayList<ProcessInstanceHis>> findhistProcessInstance(@PathVariable ("pageNo") Integer pageNo,
                                                                               @PathVariable ("pageSize") Integer pageSize){
        List<HistoricProcessInstance> list = historyService.createHistoricProcessInstanceQuery()
                .orderByProcessInstanceEndTime()
                .desc()
                .listPage((pageNo-1)*pageSize,pageSize);
        ArrayList<ProcessInstanceHis> result = new ArrayList<>();
        for(HistoricProcessInstance h:list){
            ProcessInstanceHis processInstanceHis = new ProcessInstanceHis();
            BeanUtils.copyProperties(h,processInstanceHis);
            result.add(processInstanceHis);
        }
        return JsonResponse.ok(result);
    }

}
