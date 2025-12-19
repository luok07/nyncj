package com.zdww.agro.exam.wjmodules.paper.dto.request;

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author mjl
 */
@Data
@ApiModel(value="试卷创建请求类", description="试卷创建请求类")
public class PaperCreateReqNewDTO extends PaperCreateReqDTO {

    @JsonIgnore
    private String userId;

    @ApiModelProperty(value = "用户姓名", required=true)
    private String userName;

    @ApiModelProperty(value = "用户手机号", required=true)
    private String userMobilePhone;

    @ApiModelProperty(value = "答题方式", required=true)
    private String answerType;
}
