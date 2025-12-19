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
@ApiModel("历史办理人")
public class HistoricIdentityLinkDTO {
    @ApiModelProperty(value = "类型")
    private String type;
    @ApiModelProperty(value = "用户id")
    private String userId;
    @ApiModelProperty(value = "组id")
    private String groupId;
    @ApiModelProperty(value = "taskId")
    private String taskId;
    @ApiModelProperty(value = "processInstanceId")
    private String processInstanceId;
}
