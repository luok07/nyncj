package com.zdww.agro.manager.service;

/**
 * <div>公司名称 :   </div>
 * <div>项目名称 : HIP     </div>
 * <div>创建时间 : 2021年07月22日      </div>
 * <div>类描述	:  </div> </br>
 *
 * <div>@author guoyunfeng			  </div>
 * <div>@version 1.0  				  </div>
 */
public interface ModelSaveService {
    void saveModel(String formId, String modelId);
    void saveDeploymentMap(String modelId,String deploymentId);
    void saveFormMap(String formMap);
}
