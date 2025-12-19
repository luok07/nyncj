package com.zdww.agro.exam.wjmodules.qu.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
* <p>
* 问题题目请求类
* </p>
*
* @author lsp
* @since 2022-09-30 13:23
*/
@Data
@ApiModel(value="问题题目", description="问题题目")
public class QuListResultDTO extends QuDTO {

    @ApiModelProperty(value = "归属题库", required=true)
    private List<QuRepoDTO> repoDtoList;
}
