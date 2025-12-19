package com.zdww.agro.iotserver.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

/**
 * <p>
 * 单位
 * </p>
 *
 * @author songhaozhao
 * @since 2022-12-16
 */
@Getter
@Setter
@Accessors(chain = true)
@TableName("department")
@ApiModel(value = "Department对象", description = "单位")
public class Department implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("单位ID")
    @TableId("unit_id")
    private Long unitId;

    @ApiModelProperty("单位UUID")
    @TableField("unit_uuid")
    private String unitUuid;

    @ApiModelProperty("组ID")
    @TableField("group_uuid")
    private String groupUuid;

    @ApiModelProperty("单位名称")
    @TableField("unit_name")
    private String unitName;

    @ApiModelProperty("单位地址")
    @TableField("unit_address")
    private String unitAddress;

    @ApiModelProperty("单位联系人")
    @TableField("unit_contact")
    private String unitContact;

    @ApiModelProperty("单位状态")
    @TableField("unit_state")
    private String unitState;

    @ApiModelProperty("单位电话")
    @TableField("unit_phone")
    private String unitPhone;

    @ApiModelProperty("单位创建时间")
    @TableField("unit_createtime")
    private String unitCreatetime;

    @ApiModelProperty("在线设备数")
    @TableField("online_device_count")
    private Integer onlineDeviceCount;

    @ApiModelProperty("设备总数")
    @TableField("device_count")
    private Integer deviceCount;


}
