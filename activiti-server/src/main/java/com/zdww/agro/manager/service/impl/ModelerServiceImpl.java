package com.zdww.agro.manager.service.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.zdww.agro.manager.mapper.ModelSaveMapper;
import com.zdww.agro.manager.service.ModelerService;
import lombok.extern.slf4j.Slf4j;
import org.activiti.engine.HistoryService;
import org.activiti.engine.RepositoryService;
import org.activiti.engine.RuntimeService;
import org.activiti.engine.repository.Model;
import org.activiti.engine.runtime.ProcessInstance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.Map;

/**
 * <div>公司名称 :   </div>
 * <div>项目名称 : HIP     </div>
 * <div>创建时间 : 2021年07月08日      </div>
 * <div>类描述	:  </div> </br>
 *
 * <div>@author guoyunfeng			  </div>
 * <div>@version 1.0  				  </div>
 */
@Service
@Slf4j
public class ModelerServiceImpl implements ModelerService {
    @Autowired
    private RepositoryService repositoryService;
    @Autowired
    private ObjectMapper objectMapper;
    @Autowired
    private HistoryService historyService;
    @Autowired
    private RuntimeService runtimeService;
    @Autowired
    private ModelSaveMapper modelSaveMapper;
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Map<String, String> deleteModeler(String modelId) {
        Model modelData = repositoryService.getModel(modelId);
        Map<String, String> map = new HashMap<>();
        if(null != modelData && null !=modelData.getKey()){
            try {
                ProcessInstance pi = runtimeService.createProcessInstanceQuery().processDefinitionKey(modelData.getKey()).singleResult();
                if(null != pi&&null!= pi.getId()) {
                    runtimeService.deleteProcessInstance(pi.getId(), "");
                    historyService.deleteHistoricProcessInstance(pi.getId());
                }
                map.put("code", "SUCCESS");
            } catch (Exception e) {
                log.error("删除流程实例服务异常：{}",e);
                map.put("code", "FAILURE");
            }
        }
        repositoryService.deleteModel(modelId);
        return map;
    }

    @Override
    public String modelId(String deploymentId) {
        return modelSaveMapper.modelId(deploymentId);
    }
}
