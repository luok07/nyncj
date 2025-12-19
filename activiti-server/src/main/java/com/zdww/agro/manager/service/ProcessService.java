package com.zdww.agro.manager.service;

import com.zdww.agro.manager.dto.FormParamDTO;
import com.zdww.agro.manager.dto.JsonResponse;
import com.zdww.agro.manager.dto.ProcessInfo;
import org.apache.ibatis.annotations.Param;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Map;

/**
 * <div>公司名称 :   </div>
 * <div>项目名称 : HIP     </div>
 * <div>创建时间 : 2021年07月19日      </div>
 * <div>类描述	:  </div> </br>
 *
 * <div>@author guoyunfeng			  </div>
 * <div>@version 1.0  				  </div>
 */
public interface ProcessService {
    String firstForm(String deploymentId);
    String firstFormId(String deploymentId);
    ProcessInfo startByDeploymentId(String deploymentId,String userId);
    ProcessInfo startByParam(String deploymentId,String userId,Map<String,Object> variables);
    ProcessInfo startAndComplete(String deploymentId,String userId,Map<String,Object> variables);
    JsonResponse<Object> revoke(String instanceId, String userId);
    JsonResponse<Object> suspendById(String processDefinitionId);
    JsonResponse<Object> activateById(String processDefinitionId);
    void saveParam(String taskId,Map<String,Object> variables);
    List<FormParamDTO> getParam(String instanceId);
}
