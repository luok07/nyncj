package com.zdww.agro.manager.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * <div>公司名称 :   </div>
 * <div>项目名称 : HIP     </div>
 * <div>创建时间 : 2021年07月08日      </div>
 * <div>类描述	:  </div> </br>
 *
 * <div>@author guoyunfeng			  </div>
 * <div>@version 1.0  				  </div>
 */
@Data
@ApiModel("模版信息")
public class ModelDTO {
    @ApiModelProperty(value = "id")
    private String id;
    @ApiModelProperty(value = "模版名称")
    private String name;
    @ApiModelProperty(value = "key")
    private String key;
    @ApiModelProperty(value = "分类")
    private String category;
    @ApiModelProperty(value = "创建时间")
    private Date createTime;
    @ApiModelProperty(value = "最后修改时间")
    private Date lastUpdateTime;
    @ApiModelProperty(value = "版本号")
    private String version;
    @ApiModelProperty(value = "metaInfo")
    private String metaInfo;
    @ApiModelProperty(value = "部署id")
    private String deploymentId;
    @ApiModelProperty(value = "租户ID")
    private String tenantId;
}
