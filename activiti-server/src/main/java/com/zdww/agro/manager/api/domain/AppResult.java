package com.zdww.agro.manager.api.domain;

import lombok.Data;

import java.util.List;
import java.util.Map;

/**
 * <div>公司名称 :   </div>
 * <div>项目名称 : HIP     </div>
 * <div>创建时间 : 2021年08月01日      </div>
 * <div>类描述	:  </div> </br>
 *
 * <div>@author guoyunfeng			  </div>
 * <div>@version 1.0  				  </div>
 */
@Data
public class AppResult {
    private int code;
    private String message;
    private List<Map<String,Object>> body;
}
