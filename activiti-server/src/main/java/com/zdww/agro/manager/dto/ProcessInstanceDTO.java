package com.zdww.agro.manager.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * <div>公司名称 :   </div>
 * <div>项目名称 : HIP     </div>
 * <div>创建时间 : 2021年07月07日      </div>
 * <div>类描述	:  </div> </br>
 *
 * <div>@author guoyunfeng			  </div>
 * <div>@version 1.0  				  </div>
 */
@Data
@ApiModel("流程实例")
public class ProcessInstanceDTO {
    @ApiModelProperty(value = "流程实例ID")
    private String id;
    @ApiModelProperty(value = "流程定义ID")
    private String processDefinitionId;
}
