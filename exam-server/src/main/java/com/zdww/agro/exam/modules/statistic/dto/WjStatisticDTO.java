package com.zdww.agro.exam.modules.statistic.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.io.Serializable;

/**
* <p>
* 通用配置请求类
* </p>
*
* @author ww
* @since 2020-04-17 09:12
*/
@Data
@ApiModel(value="通用配置", description="通用配置")
public class WjStatisticDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "examId")
    private String id;

    @ApiModelProperty(value = "问卷名称")
    private String title;

    @ApiModelProperty(value = "问卷类型")
    private Integer openType;

    @ApiModelProperty(value = "参与人数")
    private Integer participatePersonNum;


    
}
