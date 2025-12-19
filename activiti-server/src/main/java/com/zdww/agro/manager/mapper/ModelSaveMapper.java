package com.zdww.agro.manager.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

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

@Mapper
public interface ModelSaveMapper {
    void saveFirstForm(@Param("formId") String formId,@Param("modelId") String modelId);
    void saveDeploymentMap(@Param("modelId") String modelId, @Param("deploymentId") String deploymentId);
    void saveFormMap(List<Map<String,Object>> list);
    String modelId(String deploymentId);
}
