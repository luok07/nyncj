package com.zdww.agro.governanceserver.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author liushubo
 * @date 2022/9/30
 */
@Data
@ApiModel("通用vo")
public class CommonVo {

    /**
     * 名称
     */
    @ApiModelProperty("名称")
    private String name;
    /**
     * 数量
     */
    @ApiModelProperty("数量")
    private String num;
}
