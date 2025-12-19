package com.zdww.agro.manager.service.impl;

import com.zdww.agro.manager.dto.DynamicFormDTO;
import com.zdww.agro.manager.dto.JsonResponse;
import com.zdww.agro.manager.mapper.TaskExMapper;
import com.zdww.agro.manager.service.TaskExService;
import com.zdww.agro.manager.vo.FormMapVo;
import org.activiti.engine.RuntimeService;
import org.activiti.engine.TaskService;
import org.activiti.engine.task.Task;
import org.apache.commons.lang.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

/**
 * <div>公司名称 :   </div>
 * <div>项目名称 : HIP     </div>
 * <div>创建时间 : 2021年07月21日      </div>
 * <div>类描述	:  </div> </br>
 *
 * <div>@author guoyunfeng			  </div>
 * <div>@version 1.0  				  </div>
 */
@Service
public class TaskExServiceImpl implements TaskExService {
    @Resource
    private RuntimeService runtimeService;
    @Resource
    private TaskService taskService;
    @Resource
    private TaskExMapper taskExMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public JsonResponse<Object> removeTask(String taskId) {
        //先完成再删除
        Task task = taskService.createTaskQuery().taskId(taskId).singleResult();
        runtimeService.deleteProcessInstance(task.getProcessInstanceId(),"撤销");
        return JsonResponse.ok();
    }

    @Override
    public JsonResponse<DynamicFormDTO> setDynamicForm(DynamicFormDTO dynamicFormDTO) {
        taskExMapper.setDynamicForm(dynamicFormDTO);
        return JsonResponse.ok(dynamicFormDTO);
    }

    @Override
    public DynamicFormDTO getDynamicForm(Integer id) {
        return taskExMapper.getDynamicForm(id);
    }

    @Override
    public List<FormMapVo> getDynamicFormByResourceId(String resourceId) {
        return taskExMapper.getDynamicFormByResourceId(resourceId);
    }

    @Override
    public JsonResponse<List<DynamicFormDTO>> getDynamicForms(List<Integer> list) {
        return JsonResponse.ok(taskExMapper.getDynamicForms(list));
    }

    @Override
    public JsonResponse<Object> updateDynamicForm(DynamicFormDTO dynamicFormDTO) {
        if(dynamicFormDTO.getId()==null||dynamicFormDTO.getId()==0){
            taskExMapper.setDynamicForm(dynamicFormDTO);
            return JsonResponse.ok(dynamicFormDTO);
        }else{
            taskExMapper.updateDynamicForm(dynamicFormDTO);
        }
        return JsonResponse.ok();
    }

    @Override
    public JsonResponse<Object> removeDynamicForm(Integer id) {
        taskExMapper.removeDynamicForm(id);
        return JsonResponse.ok();
    }

    @Override
    public DynamicFormDTO getParam(String taskId) {
        return taskExMapper.getParam(taskId);
    }
}
