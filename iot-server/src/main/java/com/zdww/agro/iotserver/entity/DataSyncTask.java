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
 * 
 * </p>
 *
 * @author songhaozhao
 * @since 2022-12-19
 */
@Getter
@Setter
@Accessors(chain = true)
@TableName("data_sync_task")
@ApiModel(value = "DataSyncTask对象", description = "")
public class DataSyncTask implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("主键")
    @TableId("id")
    private Integer id;

    @ApiModelProperty("任务名称")
    @TableField("name")
    private String name;

    @ApiModelProperty("任务编码")
    @TableField("code")
    private String code;

    @ApiModelProperty("cron表达式")
    @TableField("crons")
    private String crons;

    @ApiModelProperty("任务描述（备注）")
    @TableField("remark")
    private String remark;

    @ApiModelProperty("任务状态 1运行 0停止")
    @TableField("state")
    private String state;

}
