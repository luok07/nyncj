package com.zdww.agro.exam.modules.paper.dto.response;

import com.zdww.agro.exam.modules.paper.dto.PaperDTO;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
* <p>
* 试卷请求类
* </p>
*
* @author ww
* @since 2020-05-25 17:31
*/
@Data
@ApiModel(value="试卷列表响应类", description="试卷列表响应类")
public class PaperListRespDTO extends PaperDTO {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "人员", required=true)
    private String realName;

    @ApiModelProperty(value = "姓名", required=true)
    private String userName;

    @ApiModelProperty(value = "手机号", required=true)
    private String userMobilePhone;
}
