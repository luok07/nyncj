package com.zdww.agro.manager.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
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
public class DeploymentInfo {
    @ApiModelProperty(value = "部署ID")
    private String id;
    @ApiModelProperty(value = "部署名称")
    private String name;
    @ApiModelProperty(value = "部署分类")
    private String category;
    @ApiModelProperty(value = "部署KEY")
    private String key;
    @ApiModelProperty(value = "部署租户")
    private String tenantId;
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    @ApiModelProperty(value = "部署时间")
    private Date deploymentTime;
}
