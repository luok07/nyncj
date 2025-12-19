package com.zdww.agro.manager.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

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
@ApiModel("流程历史任务")
public class HisTaskInstance {
    @ApiModelProperty(value = "签名")
    private String assignee;
    @ApiModelProperty(value = "任务名称")
    private String name;
    @ApiModelProperty(value = "任务ID")
    private String id;
    @ApiModelProperty(value = "流程实例ID")
    private String processInstanceId;
    @ApiModelProperty(value = "流程开始时间")
    private Date startTime;
    @ApiModelProperty(value = "是否挂起")
    private Boolean isSuspended;
    @ApiModelProperty(value = "分组")
    private String category;
    @ApiModelProperty(value = "父任务id")
    private String parentTaskId;
    @ApiModelProperty(value = "执行ID")
    private String executionId;
}
