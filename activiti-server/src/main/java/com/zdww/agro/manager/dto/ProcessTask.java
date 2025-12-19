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
@ApiModel("流程任务")
public class ProcessTask {
    @ApiModelProperty(value = "流程实例id")
    private String id;
    @ApiModelProperty(value = "流程名称")
    private String name;
    @ApiModelProperty(value = "任务办理人")
    private String assignee;
    @ApiModelProperty(value = "流程实例ID")
    private String processInstanceId;
    @ApiModelProperty(value = "流程定义ID")
    private String processDefinitionId;
    @ApiModelProperty(value = "执行对象ID")
    private String executionId;
    @ApiModelProperty(value = "表单key")
    private String formKey;
}
