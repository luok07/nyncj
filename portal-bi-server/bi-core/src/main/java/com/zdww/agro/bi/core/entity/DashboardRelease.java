package com.zdww.agro.bi.core.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.ToString;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 仪表盘--发布版本
 *
 */
@Data
@ToString(callSuper = true)
@TableName(value = "dashboard_release")
public class DashboardRelease implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 仪表盘名称
     */
    private String name;

    /**
     * 缩略图
     */
    private String miniImage;

    /**
     * 基础页面设置
     */
    private String setting;

    /**
     * 项目id
     */
    private Long projectId;

    /**
     * 仪表盘id
     */
    private Long dashboardId;

    /**
     * 公开访问链接
     */
    private String publicUrl;
    /**
     * 公开访问key
     */
    private String publicKey;
    /**
     * 说明
     */
    private String comment;
    /**
     * 是否模板
     */
    private Boolean isTemplate;
    /**
     * 行业id
     */
    private Long industryId;
    /**
     * 是否公共模板
     */
    private Boolean isPublic;
    /**
     * 是否公开
     */
    private Boolean isPublish;
    /**
     * 版本
     */
    private Long version;
    /**
     * 生效开始时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime startTime;
    /**
     * 生效截止时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime endTime;

    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 删除标识
     */
    private Boolean deletedFlag;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime createTime;

    /**
     * 最后修改时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime updateTime;
    /**
     * 创建人id
     */
    private String createUserId;

    /**
     * 最后更新人id
     */
    private String updateUserId;
}
