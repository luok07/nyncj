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
 * 仪表盘组件--发布版本
 *
 */
@Data
@ToString(callSuper = true)
@TableName(value = "dashboard_component_release")
public class DashboardComponentRelease implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * UI组件id
     */
    private Long componentId;

    /**
     * 组件名称
     */
    private String componentName;

    /**
     * 仪表盘id
     */
    private Long releaseId;

    /**
     * 组件配置
     */
    private String setting;
    /**
     * 查询语句配置
     */
    private String queryContent;

    /**
     * 数据集Id
     */
    private Long dataSetId;

    /**
     * 顺序
     */
    private Integer orderNumber;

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
