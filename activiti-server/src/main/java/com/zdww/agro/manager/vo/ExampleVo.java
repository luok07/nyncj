package com.zdww.agro.manager.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.util.Date;

/**
 * <div>公司名称 :   </div>
 * <div>项目名称 : HIP     </div>
 * <div>创建时间 : 2021年07月30日      </div>
 * <div>类描述	:  </div> </br>
 *
 * <div>@author guoyunfeng			  </div>
 * <div>@version 1.0  				  </div>
 */
@Data
@ApiModel("示例相关参数")
public class ExampleVo {
    @ApiModelProperty(value = "第几页",required = true)
    @NotNull
    private Integer pageNo;
    @NotNull
    @ApiModelProperty(value = "页面大小",required = true)
    private Integer pageSize;
    @ApiModelProperty(value = "userId",required = true)
    @NotNull
    private String userId;
    @NotNull
    @ApiModelProperty(value = "类型",required = true)
    private String type;
    @ApiModelProperty(value = "查询")
    private String query;
    @ApiModelProperty(value = "是否显示参数")
    private boolean param;
    @ApiModelProperty(value = "发起人名字")
    private String sourceName;
    @ApiModelProperty(value = "流程名")
    private String processName;
    @ApiModelProperty(value = "开始时间")
    private Date startTime;
    @ApiModelProperty(value = "开始时间")
    private Date endTime;
}
