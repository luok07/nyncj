package com.zdww.agro.exam.modules.statistic.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;

@Data
@Accessors(chain = true)
@ApiModel(value="通用配置", description="通用配置")
public class WjQuAnswerDTO implements Serializable {

    private static final long serialVersionUID = 1L;


    @ApiModelProperty(value = "答案ID")
    private String answerId;

    @ApiModelProperty(value = "题目ID")
    private String quId;

    @ApiModelProperty(value = "选项图片")
    private String image;

    @ApiModelProperty(value = "答案内容")
    private String content;


    @ApiModelProperty(value = "此选项选择人数")
    private Integer checkNum;

}
