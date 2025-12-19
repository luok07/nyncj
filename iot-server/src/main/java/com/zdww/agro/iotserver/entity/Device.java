package com.zdww.agro.iotserver.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Date;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.Accessors;

/**
 * <p>
 * 设备信息
 * </p>
 *
 * @author songhaozhao
 * @since 2022-12-16
 */
@Getter
@Setter
@Accessors(chain = true)
@ToString
@TableName("device")
@ApiModel(value = "Device对象", description = "设备信息")
public class Device implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("主键ID")
    @TableId("id")
    private Long id;

    @ApiModelProperty("设备ID编号")
    @TableField("sbbh")
    private String sbbh;

    @ApiModelProperty("设备名称")
    @TableField("sbmc")
    private String sbmc;

    @ApiModelProperty("密钥")
    @TableField("secretkey")
    private String secretkey;

    @ApiModelProperty("用户ID")
    @TableField("user_uuid")
    private String userUuid;

    @ApiModelProperty("设备在线状态")
    @TableField("onlinestate")
    private Integer onlinestate;

    @ApiModelProperty("数据有效性")
    @TableField("state")
    private String state;

    @ApiModelProperty("经度")
    @TableField("lat")
    private String lat;

    @ApiModelProperty("纬度")
    @TableField("lng")
    private String lng;

    @ApiModelProperty("数据最后更新时间")
    @TableField("lastdatatime")
    private Date lastdatatime;

    @ApiModelProperty("表单net地址")
    @TableField("chart_url_net")
    private String chartUrlNet;

    @ApiModelProperty("表单地址")
    @TableField("chart_url")
    private String chartUrl;

    @ApiModelProperty("单位ID")
    @TableField("unit_uuid")
    private String unitUuid;

    @ApiModelProperty("UUID")
    @TableField("uuid")
    private String uuid;

    @ApiModelProperty("端口")
    @TableField("carport")
    private String carport;

    @TableField("isfee")
    private String isfee;

    @ApiModelProperty("创建时间")
    @TableField("createtime")
    private Date createtime;

    @ApiModelProperty("资源子类")
    @TableField("catalog_child")
    private String catalogChild;

    @ApiModelProperty("设备类别")
    @TableField("sblb")
    private Integer sblb;

    @TableField("azwz")
    private String azwz;

    @ApiModelProperty("产品ID")
    @TableField("product_uuid")
    private String productUuid;

    @ApiModelProperty("更新时间")
    @TableField("updatetime")
    private Date updatetime;

    @ApiModelProperty("装备ID")
    @TableField("equip_uuid")
    private String equipUuid;

    @ApiModelProperty("设备状态")
    @TableField("sbzt")
    private String sbzt;

    @ApiModelProperty("资源父类 智慧农业 07")
    @TableField("catalog_parent")
    private String catalogParent;

    @ApiModelProperty("最新的设备采集数据")
    @TableField("lastdata")
    private String lastdata;

    @ApiModelProperty("自定义名称")
    @TableField("custom_name")
    private String customName;

    @ApiModelProperty("监控指标")
    @TableField("monitor_target")
    private String monitorTarget;

    @ApiModelProperty("监控农产品")
    @TableField("monitor_crop")
    private String monitorCrop;

    @ApiModelProperty("主体Id")
    @TableField("org_id")
    private Integer orgId;

    @ApiModelProperty("采集频率")
    @TableField("collect_frequency")
    private Integer collectFrequency;

    @ApiModelProperty("是否向省平台推送")
    @TableField("is_send_province")
    private String isSendProvince;

    @ApiModelProperty("设备类型")
    @TableField(exist = false)
    private String deviceTypeName;

    @ApiModelProperty("所属单位")
    @TableField(exist = false)
    private String belongUnit;

    @ApiModelProperty("所属主体")
    @TableField(exist = false)
    private String orgName;


}
