package com.zdww.agro.manager.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * <div>公司名称 :   </div>
 * <div>项目名称 : HIP     </div>
 * <div>创建时间 : 2021年07月23日      </div>
 * <div>类描述	:  </div> </br>
 *
 * <div>@author guoyunfeng			  </div>
 * <div>@version 1.0  				  </div>
 */
@Data
@ApiModel("流程历史任务")
public class AccountVo {
    @ApiModelProperty(value = "第几页")
    private Integer pageNo;
    @ApiModelProperty(value = "页面大小")
    private Integer pageSize;
    @ApiModelProperty(value = "用户帐号")
    private String loginAccount;
    @ApiModelProperty(value = "机构ID")
    private String mechanismId;
    @ApiModelProperty(value = "用户状态")
    private String userState;
    @ApiModelProperty(value = "角色ID")
    private List<String> roleIds;
}
