package com.zdww.agro.manager.service;

import com.zdww.agro.manager.dto.DynamicFormDTO;
import com.zdww.agro.manager.dto.JsonResponse;
import com.zdww.agro.manager.vo.FormMapVo;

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
public interface TaskExService {

    JsonResponse<Object> removeTask(String taskId);

    JsonResponse<DynamicFormDTO> setDynamicForm(DynamicFormDTO dynamicFormDTO);

    DynamicFormDTO getDynamicForm(Integer id);

    List<FormMapVo> getDynamicFormByResourceId(String resourceId);

    JsonResponse<List<DynamicFormDTO>> getDynamicForms(List<Integer> list);

    JsonResponse<Object> updateDynamicForm(DynamicFormDTO dynamicFormDTO);

    JsonResponse<Object> removeDynamicForm(Integer id);

    DynamicFormDTO getParam(String taskId);
}
