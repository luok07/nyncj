package com.zdww.agro.exam.modules.user.mark.dto.request;

import com.zdww.agro.exam.modules.user.mark.dto.UserMarkDTO;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
* <p>
* 考试记录数据传输类
* </p>
*
* @author lkw
* @since 2023-04-21 11:00
*/
@Data
@ApiModel(value="考试记录", description="考试记录")
public class UserMarkReqDTO extends UserMarkDTO {

    private static final long serialVersionUID = 1L;


    @ApiModelProperty(value = "考试名称", required=true)
    private String title;

    @ApiModelProperty(value = "人员名称", required=true)
    private String realName;


}
