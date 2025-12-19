package com.zdww.agro.manager.mapper;

import com.zdww.agro.manager.dto.DynamicFormDTO;
import com.zdww.agro.manager.dto.FormParamDTO;
import com.zdww.agro.manager.dto.ProcessInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * <div>公司名称 :   </div>
 * <div>项目名称 : HIP     </div>
 * <div>创建时间 : 2021年07月19日      </div>
 * <div>类描述	:  </div> </br>
 *
 * <div>@author guoyunfeng			  </div>
 * <div>@version 1.0  				  </div>
 */
@Mapper
public interface ProcessMapper {
    void saveStartInfo(ProcessInfo processInfo);
    String firstForm(String deploymentId);
    String firstFormId(String deploymentId);
    void saveParam(String insetanceId, String jsonParam);
    String getParam(String insetanceId);
}
