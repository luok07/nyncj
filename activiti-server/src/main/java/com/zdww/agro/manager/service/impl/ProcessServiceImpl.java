package com.zdww.agro.manager.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.zdww.agro.manager.dto.DynamicFormDTO;
import com.zdww.agro.manager.dto.FormParamDTO;
import com.zdww.agro.manager.dto.JsonResponse;
import com.zdww.agro.manager.dto.ProcessInfo;
import com.zdww.agro.manager.mapper.ProcessMapper;
import com.zdww.agro.manager.service.ProcessService;
import org.activiti.bpmn.model.BpmnModel;
import org.activiti.bpmn.model.FlowNode;
import org.activiti.bpmn.model.SequenceFlow;
import org.activiti.engine.HistoryService;
import org.activiti.engine.RepositoryService;
import org.activiti.engine.RuntimeService;
import org.activiti.engine.TaskService;
import org.activiti.engine.history.HistoricActivityInstance;
import org.activiti.engine.history.HistoricTaskInstance;
import org.activiti.engine.repository.ProcessDefinition;
import org.activiti.engine.runtime.Execution;
import org.activiti.engine.runtime.ProcessInstance;
import org.activiti.engine.task.Task;
import org.activiti.engine.task.TaskQuery;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import javax.json.JsonObject;
import java.util.*;

/**
 * <div>公司名称 :   </div>
 * <div>项目名称 : HIP     </div>
 * <div>创建时间 : 2021年07月19日      </div>
 * <div>类描述	:  </div> </br>
 *
 * <div>@author guoyunfeng			  </div>
 * <div>@version 1.0  				  </div>
 */
@Service
public class ProcessServiceImpl implements ProcessService {
    @Resource
    private RepositoryService repositoryService;
    @Resource
    private RuntimeService runtimeService;
    @Autowired
    private ProcessMapper processMapper;
    @Resource
    private TaskService taskService;
    @Resource
    private HistoryService historyService;

    @Override
    public String firstForm(String deploymentId) {
        return processMapper.firstForm(deploymentId);
    }

    @Override
    public String firstFormId(String deploymentId) {
        return processMapper.firstFormId(deploymentId);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public ProcessInfo startByDeploymentId(String deploymentId,String userId) {
        ProcessDefinition processDefinition = repositoryService.createProcessDefinitionQuery().deploymentId(deploymentId).singleResult();
        ProcessInstance processInstance = runtimeService.startProcessInstanceById(processDefinition.getId());
        ProcessInfo processInfo = new ProcessInfo();
        BeanUtils.copyProperties(processInstance,processInfo);
        processInfo.setUserId(userId);
        processInfo.setDeploymentId(deploymentId);
        processMapper.saveStartInfo(processInfo);
        return processInfo;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public ProcessInfo startByParam(String deploymentId, String userId, Map<String, Object> variables) {
        ProcessDefinition processDefinition = repositoryService.createProcessDefinitionQuery().deploymentId(deploymentId).singleResult();
        ProcessInstance processInstance = runtimeService.startProcessInstanceById(processDefinition.getId(),variables);
        ProcessInfo processInfo = new ProcessInfo();
        BeanUtils.copyProperties(processInstance,processInfo);
        processInfo.setUserId(userId);
        processInfo.setDeploymentId(deploymentId);
        processMapper.saveStartInfo(processInfo);
        if(variables!=null&&variables.size()>0){
            //保存参数
            FormParamDTO param = new FormParamDTO();
            if(StringUtils.isNotBlank((String) variables.get("formId"))){
                param.setFormId(Integer.parseInt((String)variables.get("formId")));
            }
            param.setJsonParam(JSONObject.toJSONString(variables));
            param.setAssignee(userId);
            param.setStart(true);
            param.setUpdateTime(new Date());
            ArrayList<FormParamDTO> formParamDTOS = new ArrayList<>();
            formParamDTOS.add(param);
            processMapper.saveParam(processInstance.getId(),JSONObject.toJSONString(formParamDTOS));
        }
        return processInfo;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public ProcessInfo startAndComplete(String deploymentId, String userId, Map<String, Object> variables) {
        ProcessDefinition processDefinition = repositoryService.createProcessDefinitionQuery().deploymentId(deploymentId).singleResult();
        ProcessInstance processInstance = runtimeService.startProcessInstanceById(processDefinition.getId(),variables);
        ProcessInfo processInfo = new ProcessInfo();
        BeanUtils.copyProperties(processInstance,processInfo);
        processInfo.setUserId(userId);
        processInfo.setDeploymentId(deploymentId);
        processMapper.saveStartInfo(processInfo);
        processDefinition.getId();
        Task task = taskService.createTaskQuery()
                .processInstanceId(processInstance.getId())
                .singleResult();
        taskService.complete(task.getId());
        if(variables!=null&&variables.size()>0){
            //保存参数
            FormParamDTO param = new FormParamDTO();
            param.setTaskId(task.getId());
            if(StringUtils.isNotBlank((String) variables.get("formId"))){
                param.setFormId(Integer.parseInt((String)variables.get("formId")));
            }
            param.setJsonParam(JSONObject.toJSONString(variables));
            param.setAssignee(userId);
            param.setStart(true);
            param.setUpdateTime(new Date());
            ArrayList<FormParamDTO> formParamDTOS = new ArrayList<>();
            formParamDTOS.add(param);
            processMapper.saveParam(processInstance.getId(),JSONObject.toJSONString(formParamDTOS));
        }
        return processInfo;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public JsonResponse<Object> revoke(String instanceId, String userId) {
        Task task = taskService.createTaskQuery().processInstanceId(instanceId).singleResult();
        if(task==null) {
            return JsonResponse.badRequest("流程未启动或已执行完成，无法撤回");
        }
        List<HistoricTaskInstance> htiList = historyService.createHistoricTaskInstanceQuery()
                .processInstanceId(instanceId)
                .orderByTaskCreateTime()
                .asc()
                .list();
        String myTaskId = null;
        HistoricTaskInstance myTask = null;
        /* 循环历史流程节点，找到第一个流程 */
        for(HistoricTaskInstance hti : htiList) {
            /* 能扩展吧 */
            if(userId.equals(hti.getAssignee())) {
                myTaskId = hti.getId();
                myTask = hti;
                break;
            }
        }
        if(null==myTaskId) {
            return JsonResponse.badRequest("该任务非当前用户提交，无法撤回");
        }
        String processDefinitionId = myTask.getProcessDefinitionId();
        BpmnModel bpmnModel = repositoryService.getBpmnModel(processDefinitionId);
        String myActivityId = null;
        List<HistoricActivityInstance> haiList = historyService.createHistoricActivityInstanceQuery()
                .executionId(myTask.getExecutionId()).finished().list();

        for(HistoricActivityInstance hai : haiList) {
            if(hai.getTaskId() != null && myTaskId.equals(hai.getTaskId())) {
                myActivityId = hai.getActivityId();
                break;
            }
        }
        if(myActivityId==null){
            return JsonResponse.error("无数据");
        }
        FlowNode myFlowNode = (FlowNode) bpmnModel.getMainProcess().getFlowElement(myActivityId);
        Execution execution = runtimeService.createExecutionQuery().executionId(task.getExecutionId()).singleResult();
        String activityId = execution.getActivityId();
        FlowNode flowNode = (FlowNode) bpmnModel.getMainProcess().getFlowElement(activityId);
        //记录原活动方向
        List<SequenceFlow> oriSequenceFlows = new ArrayList<>();
        oriSequenceFlows.addAll(flowNode.getOutgoingFlows());
        //清理活动方向
        flowNode.getOutgoingFlows().clear();
        //建立新方向
        List<SequenceFlow> newSequenceFlowList = new ArrayList<>();
        SequenceFlow newSequenceFlow = new SequenceFlow();
        newSequenceFlow.setId("newSequenceFlowId");
        newSequenceFlow.setSourceFlowElement(flowNode);
        newSequenceFlow.setTargetFlowElement(myFlowNode);
        newSequenceFlowList.add(newSequenceFlow);
        flowNode.setOutgoingFlows(newSequenceFlowList);
        taskService.addComment(task.getId(), task.getProcessInstanceId(), "撤回");
        Map<String,Object> currentVariables = new HashMap<>();
        currentVariables.put("inputUser", userId);
        //完成任务
        taskService.complete(task.getId(),currentVariables);
        task = taskService.createTaskQuery().processInstanceId(instanceId).singleResult();
        taskService.setAssignee(task.getId(), userId);
        //恢复原方向
        flowNode.setOutgoingFlows(oriSequenceFlows);
        //设置回退标识
        return JsonResponse.ok();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public JsonResponse<Object> suspendById(String processDefinitionId) {
        ProcessDefinition processDefinition = repositoryService.createProcessDefinitionQuery()
//                .processDefinitionKey(key)
                .processDefinitionId(processDefinitionId)
                .latestVersion()
                .singleResult();
        if(!processDefinition.isSuspended()){
            repositoryService.suspendProcessDefinitionById(processDefinition.getId(),true,null);
        }else{
            return JsonResponse.ok("当前流程已是挂起状态");
        }
        return JsonResponse.ok();
    }

    @Override
    public JsonResponse<Object> activateById(String processDefinitionId) {
        ProcessDefinition processDefinition = repositoryService.createProcessDefinitionQuery()
//                .processDefinitionKey(key)
                .processDefinitionId(processDefinitionId)
                .latestVersion()
                .singleResult();
        if(processDefinition.isSuspended()){
            repositoryService.activateProcessDefinitionById(processDefinition.getId(),true
                    ,null);
        }else {
            return JsonResponse.ok("当前流程已是激活状态");
        }
        return JsonResponse.ok();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void saveParam(String taskId,Map<String,Object> variables) {
        if(variables==null||variables.size()==0){
            return ;
        }
        Task task = taskService.createTaskQuery().taskId(taskId).singleResult();
        //获取所有参数
        String paramList = processMapper.getParam(task.getProcessInstanceId());
        //追加参数并返回
        List<FormParamDTO> formParamDTOS;
        if(paramList!=null&&!"".equals(paramList)){
            formParamDTOS = JSONObject.parseArray(paramList, FormParamDTO.class);
        }else {
            formParamDTOS = new ArrayList<>();
        }
            FormParamDTO param = new FormParamDTO();
            param.setTaskId(taskId);
            if(StringUtils.isNotBlank((String) variables.get("formId"))){
                param.setFormId(Integer.parseInt((String)variables.get("formId")));
            }
            param.setJsonParam(JSONObject.toJSONString(variables));
            param.setAssignee(task.getAssignee());
            param.setStart(false);
            param.setUpdateTime(new Date());
            formParamDTOS.add(param);
            processMapper.saveParam(task.getProcessInstanceId(),JSONObject.toJSONString(formParamDTOS));

        taskService.complete(taskId, variables);
    }

    @Override
    public List<FormParamDTO> getParam(String instanceId) {
        String param = processMapper.getParam(instanceId);
        if(param!=null&&!"".equals(param)){
            return JSONObject.parseArray(param, FormParamDTO.class);
        }
        return null;
    }
}
