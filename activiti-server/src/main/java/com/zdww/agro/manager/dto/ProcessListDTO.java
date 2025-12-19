package com.zdww.agro.manager.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * <div>公司名称 :   </div>
 * <div>项目名称 : HIP     </div>
 * <div>创建时间 : 2021年07月20日      </div>
 * <div>类描述	:  </div> </br>
 *
 * <div>@author guoyunfeng			  </div>
 * <div>@version 1.0  				  </div>
 */
@Data
@ApiModel("页面要展示的流程例表")
public class ProcessListDTO {
    @ApiModelProperty(value = "流程实例id")
    private String processInstanceId;
    @ApiModelProperty(value = "部署id")
    private String deploymentId;
    @ApiModelProperty(value = "创建人的ID")
    private String createUserId;
    @ApiModelProperty(value = "创建人的名字")
    private String createUserName;
    @ApiModelProperty(value = "启动时间")
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    private Date startTime;
    @ApiModelProperty(value = "流程名称")
    private String name;
    @ApiModelProperty(value = "当前步骤名称")
    private String currentStep;
    @ApiModelProperty(value = "当前用户ID")
    private String currentUserId;
    @ApiModelProperty(value = "当前用户名字")
    private String currentUserName;
    @ApiModelProperty(value = "当前任务的id")
    private String taskId;
    @ApiModelProperty(value = "撤消理由")
    private String reson;
    @ApiModelProperty(value = "当前状态")
    private String currentStatu;
    @ApiModelProperty(value = "所有参数")
    private String jsonParam;
    @ApiModelProperty(value = "jsonParam转对象")
    private List<FormParamDTO> jsonObject;
}
