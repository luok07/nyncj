package com.zdww.agro.manager.controller;

import com.alibaba.fastjson.JSONObject;
import com.zdww.agro.manager.dto.*;
import com.zdww.agro.manager.service.TaskExService;
import com.zdww.agro.manager.vo.FormMapVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.activiti.engine.*;
import org.activiti.engine.history.HistoricTaskInstance;
import org.activiti.engine.task.Task;
import org.activiti.engine.task.TaskQuery;
import org.springframework.beans.BeanUtils;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;


/**
 * <div>公司名称 :   </div>
 * <div>项目名称 : HIP     </div>
 * <div>创建时间 : 2021年07月11日      </div>
 * <div>类描述	:  </div> </br>
 *
 * <div>@author guoyunfeng			  </div>
 * <div>@version 1.0  				  </div>
 */
@Slf4j
@RestController
@RequestMapping("/task")
@Api(value = "任务管理", tags = {"任务管理"})
public class TaskController {
    @Resource
    private RuntimeService runtimeService;
    @Resource
    private TaskService taskService;
    @Resource
    private TaskExService taskExService;
    @Resource
    private HistoryService historyService;

    @ApiOperation(value = "通过userId查找未执行任务", notes = "通过userId查找未执行任务")
    @GetMapping("/task/{userId}/{pageNo}/{pageSize}")
    public JsonResponse<ArrayList<ProcessTask>> task(@PathVariable("userId") String userId,
                                                     @PathVariable ("pageNo") Integer pageNo,
                                                     @PathVariable ("pageSize") Integer pageSize){
        TaskQuery taskQuery = taskService.createTaskQuery().taskAssignee(userId);
        long count = taskQuery.count();

        List<Task> list = taskQuery
                .orderByTaskCreateTime()
                .asc()
                .listPage((pageNo-1)*pageSize,pageSize);
        ArrayList<ProcessTask> result = new ArrayList<>();
        for(Task t:list){
            ProcessTask processTask = new ProcessTask();
            BeanUtils.copyProperties(t,processTask);
            result.add(processTask);
        }
        return JsonResponse.ok(result,count);
    }

    @ApiOperation(value = "通过候选用户的ID获取候选任务", notes = "通过候选用户的ID获取候选任务")
    @GetMapping("/candidate/{candidateUserId}/{pageNo}/{pageSize}")
    public JsonResponse<ArrayList<ProcessTask>> candidate(@PathVariable ("candidateUserId") String candidateUserId,
                                                          @PathVariable ("pageNo") Integer pageNo,
                                                          @PathVariable ("pageSize") Integer pageSize){
        TaskQuery taskQuery = taskService.createTaskQuery().taskCandidateUser(candidateUserId);
        long count = taskQuery.count();
        List<Task> list = taskQuery
                .orderByTaskCreateTime()
                .asc()
                .listPage((pageNo-1)*pageSize,pageSize);
        ArrayList<ProcessTask> result = new ArrayList<>();
        for(Task t:list){
            ProcessTask processTask = new ProcessTask();
            BeanUtils.copyProperties(t,processTask);
            result.add(processTask);
        }
        return JsonResponse.ok(result,count);
    }

    @ApiOperation(value = "通过多个角色ID查询组任务", notes = "通过多个角色ID查询组任务")
    @GetMapping("/group/{pageNo}/{pageSize}")
    public JsonResponse<ArrayList<ProcessTask>> group(@PathVariable ("pageNo") Integer pageNo,
                                                      @PathVariable ("pageSize") Integer pageSize,
                                                      @RequestParam List<String> roleId){
        TaskQuery taskQuery = taskService.createTaskQuery().taskCandidateGroupIn(roleId);
        long count = taskQuery.count();
        List<Task> list = taskQuery
                .orderByTaskCreateTime()
                .asc()
                .listPage((pageNo-1)*pageSize,pageSize);
        ArrayList<ProcessTask> result = new ArrayList<>();
        for(Task t:list){
            ProcessTask processTask = new ProcessTask();
            BeanUtils.copyProperties(t,processTask);
            result.add(processTask);
        }
        return JsonResponse.ok(result,count);
    }

    @ApiOperation(value = "通过taskId查找任务", notes = "通过taskId查找任务")
    @GetMapping("/byTaskId/{taskId}")
    public JsonResponse<ProcessTask> task(@PathVariable("taskId") String taskId){
        return JsonResponse.ok(getTaskById(taskId));
    }

    private ProcessTask getTaskById(String taskId){
        Task task = taskService.createTaskQuery().taskId(taskId).active().singleResult();
        ProcessTask processTask = new ProcessTask();
        BeanUtils.copyProperties(task,processTask);
        return processTask;
    }

    @ApiOperation(value = "终止任务", notes = "终止任务")
    @DeleteMapping("/byInstanceId/{processInstanceId}/{reason}")
    public JsonResponse<ProcessInfo> taskByInstanceId(@PathVariable("processInstanceId") String processInstanceId,
                                                      @PathVariable("reason") String reason){
        try {
            runtimeService.deleteProcessInstance(processInstanceId,reason);
        } catch (Exception e) {
            return JsonResponse.badRequest("无此任务或任务已终止");
        }
        return JsonResponse.ok();
    }

    @ApiOperation(value = "通过taskId终止任务", notes = "通过taskId终止任务")
    @DeleteMapping("/byTaskId/{taskId}")
    public JsonResponse<Object> removeTask(@PathVariable("taskId") String taskId){
        return taskExService.removeTask(taskId);
    }

    @ApiOperation(value = "通过deploymentId查找每个实例所在节点", notes = "通过deploymentId查找每个实例所在节点")
    @GetMapping("/instanceList/{deploymentId}/{pageNo}/{pageSize}")
    public JsonResponse<ArrayList<ProcessTask>> instanceList(@PathVariable("deploymentId") String deploymentId,
                                                       @PathVariable ("pageNo") Integer pageNo,
                                                       @PathVariable ("pageSize") Integer pageSize){
        TaskQuery taskQuery = taskService.createTaskQuery().deploymentId(deploymentId);
        long count = taskQuery.count();
        List<Task> list = taskQuery
                .orderByTaskCreateTime()
                .desc()
                .listPage((pageNo-1)*pageSize,pageSize);

        ArrayList<ProcessTask> tasks = new ArrayList<>();
        for(Task t:list){
            ProcessTask processTask = new ProcessTask();
            BeanUtils.copyProperties(t,processTask);
            tasks.add(processTask);
        }
        return JsonResponse.ok(tasks,count);
    }

    @ApiOperation(value = "通过taskId查找表单", notes = "通过taskId查找表单")
    @GetMapping("/dynamicFormByTaskId/{taskId}")
    public JsonResponse<DynamicFormDTO> getDynamicFormByTaskId(@PathVariable("taskId") String taskId){
        ProcessTask taskById = getTaskById(taskId);
        return JsonResponse.ok(taskExService.getDynamicForm(Integer.parseInt(taskById.getFormKey())));
    }

    @ApiOperation(value = "通过instanceId获取当前和过去节点的表单和参数", notes = "通过instanceId获取当前和过去节点的表单和参数")
    @GetMapping("/allDynamicForms/{instanceId}")
    public JsonResponse<ArrayList<DynamicFormDTO>> allDynamicForms(@PathVariable("instanceId") String instanceId){
        List<HistoricTaskInstance> htiList = historyService.createHistoricTaskInstanceQuery()
                .processInstanceId(instanceId)
                .orderByTaskCreateTime()
                .asc()
                .list();
        /* 循环历史流程节点，找到第一个流程 */
        ArrayList<DynamicFormDTO> result = new ArrayList<>();
        for(HistoricTaskInstance his : htiList) {
            //获取动态表单参数
            String taskId = his.getId();
            HistoricTaskInstance historicTaskInstance = historyService.createHistoricTaskInstanceQuery().taskId(taskId).singleResult();
            if(null!=historicTaskInstance.getFormKey()){
                //动态表单
                DynamicFormDTO dynamicForm = taskExService.getDynamicForm(Integer.parseInt(historicTaskInstance.getFormKey()));
                //获取变量
                //TODO
                DynamicFormDTO param = taskExService.getParam(taskId);
                if(null!=dynamicForm&&null!=param){
                    if(null!=param.getJsonParam()){
                        Map<String,Object> map = JSONObject.parseObject(param.getJsonParam());
                        dynamicForm.setVariables(map);
                    }
                    dynamicForm.setRevoke(param.isRevoke());
                }
                //保存结果
                result.add(dynamicForm);
            }
        }
        return JsonResponse.ok(result);
    }

    @ApiOperation(value = "增加表单", notes = "增加表单")
    @PostMapping("/dynamicForm")
    public JsonResponse<DynamicFormDTO> setDynamicForm(@RequestBody DynamicFormDTO dynamicFormDTO){
        return taskExService.setDynamicForm(dynamicFormDTO);
    }

    @ApiOperation(value = "通过表单id查找表单", notes = "通过表单id查找表单")
    @GetMapping("/dynamicForm/{id}")
    public JsonResponse<DynamicFormDTO> getDynamicForm(@PathVariable("id") Integer id){
        return JsonResponse.ok(taskExService.getDynamicForm(id));
    }

    @ApiOperation(value = "通过表单id查找表单", notes = "通过表单id查找表单")
    @GetMapping("/dynamicFormByResourceId/{resourceId}")
    public JsonResponse<List<FormMapVo>> getDynamicFormByResourceId(@PathVariable("resourceId") String resourceId){
        return JsonResponse.ok(taskExService.getDynamicFormByResourceId(resourceId));
    }

    @ApiOperation(value = "通过多个表单id查找表单", notes = "通过多个表单id查找表单")
    @GetMapping("/dynamicFormList")
    public JsonResponse<List<DynamicFormDTO>> getDynamicForms(@RequestParam List<Integer> ids){
        return taskExService.getDynamicForms(ids);
    }

    @ApiOperation(value = "修改表单", notes = "修改表单")
    @PutMapping("/dynamicForm")
    public JsonResponse<Object> updateDynamicForm(@RequestBody DynamicFormDTO dynamicFormDTO){
        return taskExService.updateDynamicForm(dynamicFormDTO);
    }

    @ApiOperation(value = "删除表单", notes = "删除表单")
    @DeleteMapping("/dynamicForm/{id}")
    public JsonResponse<Object> removeDynamicForm(@PathVariable("id") Integer id){
        return taskExService.removeDynamicForm(id);
    }
}
