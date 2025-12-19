package com.zdww.agro.manager.dto;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.ToString;

import java.io.Serializable;

/**
 *  服务参数实体
 * @author by tanson on 2018-07-23.
 */
@Data
@ToString
@TableName("t_service_api_parameter")
@ApiModel(value = "服务接口信息参数实体", description = "服务接口信息参数实体")
@JsonIgnoreProperties(ignoreUnknown = true)
public class ServiceApiParameter implements  Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 参数ID
     */
    @TableId(value="`id`", type= IdType.AUTO)
    @ApiModelProperty("主键")
    private String id;
    /**
     * 接口ID
     */
    @ApiModelProperty("服务接口id")
    private String serviceApiId;
    /**
     * 参数名称
     */
    @TableField("`name`")
    @ApiModelProperty("参数名称")
    private String name;
    /**
     * 参数类型 字符串 字符等
     */
    @TableField("`type`")
    @ApiModelProperty("参数类型 1=字符串,2=数字,3=布尔,4=对象")
    private String type;
    /**
     * 参数位置
     */
    @TableField("`index`")
    @ApiModelProperty("参数位置")
    private Integer index;
    /**
     * 是否必须 0 必须 1 非必须
     */
    @TableField("`required`")
    @ApiModelProperty("是否必须 0 必须 1 非必须")
    private String required;
    /**
     * 参数默认值
     */
    @ApiModelProperty("参数默认值")
    private String defaultValue;
    /**
     * 参数描述
     */
    @TableField("`description`")
    @ApiModelProperty("参数描述")
    private String description;

    /**
     * 参数位置 --1：query，2：header，3：body
     */
    @TableField("`location`")
    @ApiModelProperty("参数位置 --1：query，2：header，3：body")
    private Integer location;

    /**
     * 部门id
     */
    @ApiModelProperty("部门id")
    private String deptId;

    /**
     * 部门名称
     */
    @TableField(exist = false)
    @ApiModelProperty("部门名称")
    private String deptName;

    /**
     * 是否启用部门参数
     */
    @ApiModelProperty("部门参数是否启用，1：启用 0：未启用")
    private String isEnabledDeptParam;

    /**
     * 新增还是替换
     */
    @TableField("`status`")
    @ApiModelProperty("参数状态：0：替换，1：新增")
    private String status;

    /**
     * 来源 ServiceApiParameterResourceEnum 1 聚合 2 编排
     */
    @TableField(value = "`resource`")
    private Integer resource;

    protected Serializable pkVal() {
        return this.id;
    }

}

