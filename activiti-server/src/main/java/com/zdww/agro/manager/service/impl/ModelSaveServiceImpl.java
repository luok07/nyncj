package com.zdww.agro.manager.service.impl;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.zdww.agro.manager.mapper.ModelSaveMapper;
import com.zdww.agro.manager.service.ModelSaveService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

/**
 * <div>公司名称 :   </div>
 * <div>项目名称 : HIP     </div>
 * <div>创建时间 : 2021年07月22日      </div>
 * <div>类描述	:  </div> </br>
 *
 * <div>@author guoyunfeng			  </div>
 * <div>@version 1.0  				  </div>
 */
@Service
public class ModelSaveServiceImpl implements ModelSaveService {

    @Resource
    private ModelSaveMapper modelSaveMapper;


    @Override
    public void saveModel(String formId, String modelId) {
        formId="null".equals(formId)?null:formId;
        modelSaveMapper.saveFirstForm(formId,modelId);
    }

    @Override
    public void saveDeploymentMap(String modelId, String deploymentId) {
        modelSaveMapper.saveDeploymentMap(modelId,deploymentId);
    }

    @Override
    public void saveFormMap(String formMap) {
        if(formMap==null||"".equals(formMap)){
            return ;
        }
        List<Map<String, Object>> maps = JSON.parseObject(formMap, new TypeReference<List<Map<String, Object>>>() {});
        if(maps==null||maps.size()==0){
            return ;
        }
        modelSaveMapper.saveFormMap(maps);
    }
}
