package com.zdww.agro.manager.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * <div>公司名称 :   </div>
 * <div>项目名称 : HIP     </div>
 * <div>创建时间 : 2021年07月26日      </div>
 * <div>类描述	:  </div> </br>
 *
 * <div>@author guoyunfeng			  </div>
 * <div>@version 1.0  				  </div>
 */
@Data
@ApiModel("查询task")
public class TaskVo {
    @ApiModelProperty(value = "用户id")
    private Integer userId;
    @ApiModelProperty(value = "第几页")
    private Integer pageNo;
    @ApiModelProperty(value = "页面大小")
    private Integer pageSize;
    @ApiModelProperty(value = "候选用户")
    private Integer candidateUserId;
    @ApiModelProperty(value = "候选组")
    private Integer candidateGroup;
}
