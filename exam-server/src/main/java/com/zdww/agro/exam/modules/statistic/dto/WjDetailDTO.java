package com.zdww.agro.exam.modules.statistic.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.List;

@Data
@Accessors(chain = true)
@ApiModel(value="通用配置", description="通用配置")
public class WjDetailDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "题目Id")
    private String quId;

    @ApiModelProperty(value = "题目内容")
    private String content;

    @ApiModelProperty(value = "排序")
    private Integer sort;

    @ApiModelProperty(value = "题目内容")
    private List<WjQuAnswerDTO> answerDTOList;

    @ApiModelProperty(value = "题型")
    private String quType;
}
