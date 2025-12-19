package com.zdww.agro.manager.controller;

import com.zdww.agro.manager.dto.*;
import com.zdww.agro.manager.service.ProcessService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.activiti.bpmn.model.*;
import org.activiti.engine.*;
import org.activiti.engine.history.*;
import org.activiti.engine.task.Task;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.*;

/**
 * <div>公司名称 :   </div>
 * <div>项目名称 : HIP     </div>
 * <div>创建时间 : 2021年07月05日      </div>
 * <div>类描述	:  </div> </br>
 *
 * <div>@author guoyunfeng			  </div>
 * <div>@version 1.0  				  </div>
 */
@Slf4j
@RestController
@RequestMapping("/process")
@Api(value = "流程定义", tags = {"流程定义"})
public class ProcessController {
    @Resource
    private RepositoryService repositoryService;
    @Resource
    private RuntimeService runtimeService;
    @Resource
    private TaskService taskService;
    @Resource
    private HistoryService historyService;
    @Autowired
    private ProcessService processService;

    @ApiOperation(value = "通过deploymentId获取第一个动态表单", notes = "通过deploymentId获取第一个动态表单")
    @GetMapping("/firstForm/{deploymentId}")
    public JsonResponse<String> firstForm(@PathVariable("deploymentId") String deploymentId){
        return JsonResponse.ok(processService.firstForm(deploymentId));
    }

    @ApiOperation(value = "通过deploymentId获取第一个动态表单Id", notes = "通过deploymentId获取第一个动态表单Id")
    @GetMapping("/firstFormId/{deploymentId}")
    public JsonResponse<String> firstFormId(@PathVariable("deploymentId") String deploymentId){
        return JsonResponse.ok(processService.firstFormId(deploymentId));
    }

    @ApiOperation(value = "通过deploymentId启动一个任务", notes = "通过deploymentId启动一个任务")
    @PostMapping("/startByDeploymentId/{deploymentId}/{userId}")
    public JsonResponse<ProcessInfo> startByDeploymentId(@PathVariable("deploymentId") String deploymentId,
                                                         @PathVariable("userId") String userId){
        return JsonResponse.ok(processService.startByDeploymentId(deploymentId,userId));
    }

    @ApiOperation(value = "带参启动一个任务", notes = "带参启动一个任务")
    @PostMapping("/startByParam/{deploymentId}/{userId}")
    public JsonResponse<ProcessInfo> startByParam(@PathVariable("deploymentId") String deploymentId,
                                                  @PathVariable("userId") String userId,
                                                  @RequestBody Map<String,Object> variables){
        return JsonResponse.ok(processService.startByParam(deploymentId,userId,variables));
    }

    @ApiOperation(value = "启动且执行第一个自己的节点", notes = "启动且执行第一个自己的节点")
    @PostMapping("/startAndComplete/{deploymentId}/{userId}")
    public JsonResponse<ProcessInfo> startAndComplete(@PathVariable("deploymentId") String deploymentId,
                                                  @PathVariable("userId") String userId,
                                                  @RequestBody Map<String,Object> variables){
        return JsonResponse.ok(processService.startAndComplete(deploymentId,userId,variables));
    }

    @ApiOperation(value = "完成任务", notes = "完成任务")
    @PutMapping("/complete/{taskId}")
    public JsonResponse<Object> complete(@PathVariable("taskId") String taskId){
        taskService.complete(taskId);
        return JsonResponse.ok();
    }

    @ApiOperation(value = "带参完成任务", notes = "带参完成任务")
    @PutMapping ("/compleByParam/{taskId}")
    public JsonResponse<Object> compleByParam(@PathVariable("taskId") String taskId,
                                              @RequestBody Map<String,Object> variables){
        processService.saveParam(taskId,variables);
        return JsonResponse.ok();
    }
    @ApiOperation(value = "通过instanceId获取参数", notes = "通过instanceId获取参数")
    @GetMapping ("/getParam/{instanceId}")
    public JsonResponse<List<FormParamDTO>> getParam(@PathVariable("instanceId") String instanceId){
        return JsonResponse.ok(processService.getParam(instanceId));
    }
    @ApiOperation(value = "回退执行任务(自由流)", notes = "回退执行任务(自由流)")
    @PutMapping ("/revoke/{instanceId}/{userId}")
    public JsonResponse<Object> revoke(@PathVariable("instanceId") String instanceId,
                                       @PathVariable("userId") String userId){
        return processService.revoke(instanceId,userId);
    }

    @ApiOperation(value = "通过instanceId查找当前任务", notes = "通过instanceId查找当前任务")
    @GetMapping ("/findTaskByInstanceId/{instanceId}")
    public JsonResponse<ArrayList<HisTaskInstance>> findTaskByInstanceId(@PathVariable("instanceId") String instanceId){
        List<Task> list = taskService.createTaskQuery().processInstanceId(instanceId).active().list();
        ArrayList<HisTaskInstance> result = new ArrayList<>();
        for(Task t:list){
            HisTaskInstance hisTaskInstance = new HisTaskInstance();
            BeanUtils.copyProperties(t,hisTaskInstance);
            result.add(hisTaskInstance);
        }
        return JsonResponse.ok(result);
    }

    @ApiOperation(value = "通过processDefinitionId挂起流程定义信息", notes = "通过processDefinitionId挂起流程定义信息")
    @PutMapping ("/suspendById/{processDefinitionId}")
    public JsonResponse<Object> suspendById(@PathVariable("processDefinitionId") String processDefinitionId){
        return processService.suspendById(processDefinitionId);
    }

    @ApiOperation(value = "通过processDefinitionId激活流程", notes = "通过流程的id激活流程")
    @PutMapping ("/activateById/{processDefinitionId}")
    public JsonResponse<Object> activateById(@PathVariable("processDefinitionId") String processDefinitionId){
        return processService.activateById(processDefinitionId);
    }

    @ApiOperation(value = "通过流程实例id查询是流程是否结束", notes = "通过流程实例id查询是流程是否结束")
    @GetMapping ("/isProcessEnd/{processInstanceId}")
    public JsonResponse<Boolean> isProcessEnd(@PathVariable("processInstanceId") String processInstanceId){
        long count = runtimeService.createExecutionQuery()
                .processInstanceId(processInstanceId)
                .count();
        return JsonResponse.ok(count<=0);
    }

    @ApiOperation(value = "通过taskId设置全局变量", notes = "通过taskId设置全局变量")
    @PostMapping ("/variables/{taskId}")
    public JsonResponse<Boolean> variables(@PathVariable("taskId") String taskId,
                                           @RequestBody Map<String,String> map){
        for(Map.Entry<String,String> entry:map.entrySet()){
            taskService.setVariableLocal(taskId,  entry.getKey(), entry.getValue());
        }
        return JsonResponse.ok();
    }

    @ApiOperation(value = "通过taskId获取全局变量", notes = "通过taskId获取全局变量")
    @GetMapping ("/variables/{taskId}")
    public JsonResponse<Map<String, Object>> variables(@PathVariable("taskId") String taskId){
        Map<String, Object> result = taskService.getVariables(taskId);
        return JsonResponse.ok(result);
    }

    @ApiOperation(value = "通过processInstanceId获取历史全局变量", notes = "通过processInstanceId获取历史全局变量")
    @GetMapping ("/findHistoryVariable/{processInstanceId}")
    public JsonResponse<HashMap<String, Object>> findHistoryVariable(@PathVariable("processInstanceId") String processInstanceId){
        List<HistoricVariableInstance> list = historyService.createHistoricVariableInstanceQuery()
                .processInstanceId(processInstanceId)
                .list();
        HashMap<String, Object> result = new HashMap<>(16);
        if (!CollectionUtils.isEmpty(list)) {
            for (HistoricVariableInstance taskInstance : list) {
                result.put(taskInstance.getVariableName(),taskInstance.getValue());
            }
        }
        return JsonResponse.ok(result);
    }

    @ApiOperation(value = "通过deploymentId查询当前任务所处状态", notes = "通过deploymentId查询当前任务所处状态")
    @GetMapping ("/currentTask/{deploymentId}")
    public JsonResponse<Object> currentTask(@PathVariable("deploymentId") String deploymentId){
        List<Task> list = taskService.createTaskQuery().deploymentId(deploymentId).list();
        ArrayList<HisTaskInstance> result = new ArrayList<>();
        for(Task t:list){
            HisTaskInstance hisTaskInstance = new HisTaskInstance();
            BeanUtils.copyProperties(t,hisTaskInstance);
            result.add(hisTaskInstance);
        }
        return JsonResponse.ok(result);
    }

    @ApiOperation(value = "将任务委派给其它人", notes = "将任务委派给其它人")
    @PutMapping ("/delegateTask/{taskId}/{assgignee}")
    public JsonResponse<Object> delegateTask(@PathVariable("taskId") String taskId,
                                             @PathVariable("assgignee") String assgignee){
        taskService.delegateTask(taskId, assgignee);
        return JsonResponse.ok();
    }

    @ApiOperation(value = "将任务转办给其它人", notes = "将任务转办给其它人")
    @PutMapping ("/transfer/{taskId}/{userId}")
    public JsonResponse<Object> transfer(@PathVariable("taskId") String taskId,
                                         @PathVariable("userId") String userId){
        taskService.setAssignee(taskId, userId);
        return JsonResponse.ok();
    }

    @ApiOperation(value = "查询组任务", notes = "查询组任务")
    @GetMapping ("/findMyGroupTask/{candidate}")
    public JsonResponse<ArrayList<ProcessTask>> findMyGroupTask(@PathVariable ("candidate") String candidate){
        List<Task> list =
                taskService.createTaskQuery()
                        /* 查询任务代理人 */
//                        .taskAssignee(candidate)
                        /* 查询任务拥有者 */
//                        .taskOwner()
                        /*  查询任务候选人*/
//                        .taskCandidateUser(candidate)
                        .taskCandidateOrAssigned(candidate)
//                        .taskCandidateUser(candidate)
                        .list();
        ArrayList<ProcessTask> processTasks = new ArrayList<>();
        for (Task task : list) {
            ProcessTask processTask = new ProcessTask();
            BeanUtils.copyProperties(task,processTask);
        }
        return JsonResponse.ok(processTasks);
    }

    @ApiOperation(value = "任务拾取-把组任务/候选人变成个人任务", notes = "任务拾取-把组任务/候选人变成个人任务")
    @PutMapping ("/claim/{taskId}/{userId}")
    public JsonResponse<Object> claim(@PathVariable ("taskId") String taskId,
                                      @PathVariable ("userId") String userId){
        taskService.claim(taskId, userId);
        return JsonResponse.ok();
    }

    @ApiOperation(value = "任务释放-个人任务转组任务", notes = "任务释放-个人任务转组任务")
    @PutMapping ("/toGroup/{taskId}")
    public JsonResponse<Object> toGroup(@PathVariable ("taskId") String taskId){
        taskService.claim(taskId, null);
        return JsonResponse.ok();
    }

    @ApiOperation(value = "查询连线与对应节点", notes = "查询连线与对应节点")
    @GetMapping ("/findOutLine/{taskId}")
    public JsonResponse<ArrayList<SequenceFlowDTO>> findOutLine(@PathVariable ("taskId") String taskId){
        Task task = taskService.createTaskQuery().taskId(taskId).singleResult();
        String processDefinitionId = task.getProcessDefinitionId();
        //获取bpmnModel对象
        BpmnModel bpmnModel = repositoryService.getBpmnModel(processDefinitionId);
        FlowElement flowElement = bpmnModel.getFlowElement(task.getTaskDefinitionKey());
        ArrayList<SequenceFlowDTO> result = new ArrayList<>();
        if (flowElement instanceof UserTask) {
            UserTask userTask = (UserTask) flowElement;
            //获取连线信息
            List<SequenceFlow> incomingFlows = userTask.getOutgoingFlows();
            for (SequenceFlow s : incomingFlows) {
                if (s.getConditionExpression() != null) {
                    SequenceFlowDTO sequenceFlowDTO = new SequenceFlowDTO();
                    BeanUtils.copyProperties(s,sequenceFlowDTO);
                    result.add(sequenceFlowDTO);
                }
            }
        }
        return JsonResponse.ok(result);
    }
//    @ApiOperation(value = "增加组成员", notes = "增加组成员")
//    @PutMapping ("/groupUser/{taskId}/{userId}")
//    public JsonResponse<Object> addGroupUser(@PathVariable ("taskId") String taskId,
//                                             @PathVariable ("userId") String userId){
//        taskService.addCandidateUser(taskId, userId);
//        return JsonResponse.ok();
//    }

//    @ApiOperation(value = "删除组成员", notes = "删除组成员")
//    @DeleteMapping("/groupUser/{taskId}/{userId}")
//    public JsonResponse<Object> groupUser(@PathVariable ("taskId") String taskId,
//                                             @PathVariable ("userId") String userId){
//        taskService.deleteCandidateUser(taskId, userId);
//        return JsonResponse.ok();
//    }

//    @ApiOperation(value = "查询正在执行的任务办理人表", notes = "查询正在执行的任务办理人表")
//    @GetMapping ("/findRunPersonTask/{taskId}")
//    public JsonResponse<ArrayList<IdentityLinkDTO>> findRunPersonTask(@PathVariable ("taskId") String taskId){
//        List<IdentityLink> identityLinksForTask = taskService.getIdentityLinksForTask(taskId);
//        ArrayList<IdentityLinkDTO> result = new ArrayList<>();
//        if (!CollectionUtils.isEmpty(identityLinksForTask)) {
//            for (IdentityLink identityLink : identityLinksForTask) {
//                IdentityLinkDTO identityLinkDTO = new IdentityLinkDTO();
//                BeanUtils.copyProperties(identityLink,identityLinkDTO);
//                result.add(identityLinkDTO);
//            }
//        }
//        return JsonResponse.ok(result);
//    }
}
