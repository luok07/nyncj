package com.zdww.agro.manager.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * <div>公司名称 :   </div>
 * <div>项目名称 : HIP     </div>
 * <div>创建时间 : 2021年07月06日      </div>
 * <div>类描述	:  </div> </br>
 *
 * <div>@author guoyunfeng			  </div>
 * <div>@version 1.0  				  </div>
 */
@Data
@ApiModel("流程信息")
public class ProcessInfo {
    @ApiModelProperty(value = "实例id")
    private String processInstanceId;
    @ApiModelProperty(value = "流程定义key")
    private String userId;
    @ApiModelProperty(value = "deploymentId")
    private String deploymentId;
    @ApiModelProperty(value = "流程定义ID")
    private String processDefinitionId;
    @ApiModelProperty(value = "流程定义key")
    private String processDefinitionKey;
}
