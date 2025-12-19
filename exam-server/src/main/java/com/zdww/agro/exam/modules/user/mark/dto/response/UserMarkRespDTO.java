package com.zdww.agro.exam.modules.user.mark.dto.response;

import com.zdww.agro.exam.modules.user.mark.dto.UserMarkDTO;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
* <p>
* 考试记录数据传输类
* </p>
*
* @author ww
* @since 2020-09-21 15:13
*/
@Data
@ApiModel(value="考试记录", description="考试记录")
public class UserMarkRespDTO extends UserMarkDTO {

    private static final long serialVersionUID = 1L;


    @ApiModelProperty(value = "考试名称", required=true)
    private String title;

    @ApiModelProperty(value = "人员名称", required=true)
    private String realName;

    @ApiModelProperty(value = "paperId", required=true)
    private String paperId;

    @ApiModelProperty(value = "考试用户数", required=true)
    private Integer userCount;

    @ApiModelProperty(value = "考试总次数", required=true)
    private Integer tryCountTotal;

    @ApiModelProperty(value = "待阅卷数", required=true)
    private Integer countWaitOpt;
}
