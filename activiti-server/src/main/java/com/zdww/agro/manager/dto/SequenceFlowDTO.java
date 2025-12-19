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
@ApiModel("连线名称")
public class SequenceFlowDTO {
    @ApiModelProperty(value = "连线名称")
    private String name;
    @ApiModelProperty(value = "连线表达式")
    private String conditionExpression;
    @ApiModelProperty(value = "连线下一任务节点")
    private String targetRef;
}
