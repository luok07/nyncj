package com.zdww.agro.manager.service;

import com.zdww.agro.manager.dto.JsonResponse;
import com.zdww.agro.manager.dto.ProcessListDTO;
import com.zdww.agro.manager.vo.ExampleVo;

import java.util.List;

/**
 * <div>公司名称 :   </div>
 * <div>项目名称 : HIP     </div>
 * <div>创建时间 : 2021年07月18日      </div>
 * <div>类描述	:  </div> </br>
 *
 * <div>@author guoyunfeng			  </div>
 * <div>@version 1.0  				  </div>
 */
public interface ExampleService {
    JsonResponse<List<ProcessListDTO>> getLaunch(ExampleVo exampleVo);

    JsonResponse<List<ProcessListDTO>> getPending(ExampleVo exampleVo);

    JsonResponse<List<ProcessListDTO>> getCompleted(ExampleVo exampleVo);
}
