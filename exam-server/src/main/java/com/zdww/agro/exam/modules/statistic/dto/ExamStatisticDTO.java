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
public class ExamStatisticDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "考试id")
    private String id;

    @ApiModelProperty(value = "考试名称", required=true)
    private String title;

    @ApiModelProperty(value = "考试人次")
    private Integer examPersonTime;

    @ApiModelProperty(value = "考试人数")
    private Integer examPersonNum;

    @ApiModelProperty(value = "考试通过人数")
    private Integer passPersonNum;

    @ApiModelProperty(value = "通过率")
    private Double passRate;

}
