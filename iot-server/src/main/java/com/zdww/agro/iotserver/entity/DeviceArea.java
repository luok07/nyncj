package com.zdww.agro.iotserver.entity;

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
@TableName("device_area")
@ApiModel(value = "设备所属地区对象", description = "地区信息")
public class DeviceArea implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("主键ID")
    @TableId("area_id")
    private Long areaId;


    @ApiModelProperty("地区代码")
    @TableField("area_code")
    private String areaCode;

    @ApiModelProperty("地区名称")
    @TableField("area_name")
    private String areaName;
}
