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
import org.springframework.data.annotation.Id;

@Getter
@Setter
@Accessors(chain = true)
@TableName("send_to_province_log")
@ApiModel(value = "向省平台推送结果日志对象")
public class SendToProvinceLog {
    private static final long serialVersionUID = 1L;

    @ApiModelProperty("主键")
    @TableId(type = IdType.AUTO)
    @Id
    private Integer id;

    @ApiModelProperty("设备编号")
    @TableField("sbbh")
    private String sbbh;

    @ApiModelProperty("同步结果")
    @TableField("content")
    private String content;

    @ApiModelProperty("原始监测指标")
    @TableField("origin_monitor_target")
    private String originMonitorTarget;

    @ApiModelProperty("监测指标")
    @TableField("monitor_target")
    private String monitorTarget;

    @ApiModelProperty("同步时间")
    @TableField("start_time")
    private String startTime;

}
