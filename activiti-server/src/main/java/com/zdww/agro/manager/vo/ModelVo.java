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
public class ModelVo {
    @ApiModelProperty(value = "name")
    private String name;
    @ApiModelProperty(value = "category")
    private String category;
    @ApiModelProperty(value = "key")
    private String key;
    @ApiModelProperty(value = "formId")
    private String formId;
    @ApiModelProperty(value = "json_xml")
    private String json_xml;
    @ApiModelProperty(value = "svg_xml")
    private String svg_xml;
    @ApiModelProperty(value = "formMap")
    private String formMap;
}
