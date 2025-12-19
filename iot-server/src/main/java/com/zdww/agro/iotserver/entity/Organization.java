package com.zdww.agro.iotserver.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.io.Serializable;

@Getter
@Setter
@Accessors(chain = true)
@TableName("organization")
@ApiModel(value = "organization对象", description = "主体信息")
public class Organization implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("主键ID")
    @TableId(type = IdType.AUTO)
    private Long orgId;

    @ApiModelProperty("统一社会信用代码")
    @TableField("org_no")
    private String orgNo;

    @ApiModelProperty("主体名称")
    @TableField("org_name")
    private String orgName;

    @ApiModelProperty("地址")
    @TableField("address")
    private String address;


    @ApiModelProperty("创建时间")
    @TableField("create_time")
    private String createTime;

    @ApiModelProperty("地区编码")
    @TableField("area_code")
    private String areaCode;

    @ApiModelProperty("所属地区名称")
    @TableField(exist = false)
    private String areaName;
}
