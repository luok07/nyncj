package com.zdww.agro.manager.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.Map;

/**
 * <div>公司名称 :   </div>
 * <div>项目名称 : HIP     </div>
 * <div>创建时间 : 2021年07月21日      </div>
 * <div>类描述	:  </div> </br>
 *
 * <div>@author guoyunfeng			  </div>
 * <div>@version 1.0  				  </div>
 */
@Data
@ApiModel("动态表单相关")
public class DynamicFormDTO {
    @ApiModelProperty(value = "表单的id")
    private Integer id;
    @ApiModelProperty(value = "表单的json数据")
    private String jsonForm;
    @ApiModelProperty(value = "参数")
    private String jsonParam;
    @ApiModelProperty(value = "所有的参数及对应的值")
    private Map<String,Object> variables;
    @ApiModelProperty(value = "撤回标识")
    private boolean revoke;
    @ApiModelProperty(value = "更新时间")
    private Date updateTime;
}
