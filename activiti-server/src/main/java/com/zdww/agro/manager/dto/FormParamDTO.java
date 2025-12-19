package com.zdww.agro.manager.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * <div>公司名称 :   </div>
 * <div>项目名称 : HIP     </div>
 * <div>创建时间 : 2021年07月29日      </div>
 * <div>类描述	:  </div> </br>
 *
 * <div>@author guoyunfeng			  </div>
 * <div>@version 1.0  				  </div>
 */
@Data
@ApiModel("动态表单参数")
public class FormParamDTO {
    @ApiModelProperty(value = "taskId")
    private String taskId;
    @ApiModelProperty(value = "参数")
    private String jsonParam;
    @ApiModelProperty(value = "签名")
    private String assignee;
    @ApiModelProperty(value = "上报时间")
    @JsonFormat(pattern="yyyy-MM-dd HH:mm:ss")
    private Date updateTime;
    @ApiModelProperty(value = "开始标识")
    private boolean start;
    @ApiModelProperty(value = "表单Id")
    private int formId;
}
