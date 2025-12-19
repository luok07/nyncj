package com.zdww.agro.governanceserver.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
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
 * @since 2023-02-13
 */
@Getter
@Setter
@Accessors(chain = true)
@TableName("ssp_excellent_case")
@ApiModel(value = "SspExcellentCase对象", description = "")
public class SspExcellentCase implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("主键ID")
    @TableId("id")
    private String id;

    @ApiModelProperty("案例标题")
    @TableField("title")
    private String title;

    @ApiModelProperty("内容")
    @TableField("content")
    private String content;

    @ApiModelProperty("创建人")
    @TableField("create_by")
    private String createBy;

    @ApiModelProperty("创建时间")
    @TableField("create_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss" , timezone = "GMT+8" )
    private Date createTime;

    @ApiModelProperty("更新人")
    @TableField("update_by")
    private String updateBy;

    @ApiModelProperty("更新时间")
    @TableField("update_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss" , timezone = "GMT+8" )
    private Date updateTime;

    @ApiModelProperty("审核状态  0未审核 1审核通过 -1审核不通过")
    @TableField("check_state")
    private String checkState;

    @ApiModelProperty("审核意见")
    @TableField("check_remark")
    private String checkRemark;

    @ApiModelProperty("审核人")
    @TableField("check_by")
    private String checkBy;

    @ApiModelProperty("审核时间")
    @TableField("check_time")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss" , timezone = "GMT+8" )
    private Date checkTime;

    @ApiModelProperty("发布状态  0暂存 1发布")
    @TableField("publish_state")
    private String publishState;

    @ApiModelProperty("封面图片文件ID")
    @TableField("image_id")
    private String imageId;

    @ApiModelProperty("排序")
    @TableField("order_num")
    private Integer orderNum;

    @ApiModelProperty("数据是否有效 1有效 0无效")
    @TableField("state")
    private String state;

    @ApiModelProperty("问题类型")
    @TableField("problem_type")
    private String problemType;


    @TableField(exist = false)
    private String userKey;
    @TableField(exist = false)
    private String imageUrl;
    /* 发布人 */
    @TableField(exist = false)
    private String publishUserName;
    /* 地区 */
    @TableField(exist = false)
    private String areaName;

}
