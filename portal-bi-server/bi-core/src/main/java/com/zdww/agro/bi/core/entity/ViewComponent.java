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
 * 前端可视化组件
 *
 */
@Data
@ToString(callSuper = true)
@TableName(value = "view_component")
public class ViewComponent implements Serializable {

	private static final long serialVersionUID = -6172503370661801208L;
	/**
     * 组件名称
     */
    private String name;
    /**
     * 组件类型英文名称，名称唯一
     */
    private String ename;
    /**
     * 组件说明
     */
    private String comment;
    /**
     * 组件配置
     */
    private String content;
    /**
     * 组件图标
     */
    private String icon;
    /**
     * 组件状态,0-私有，1-公开
     */
    private Integer status;
    /**
     * 组件排序
     */
    private Integer orderNumber;
    /**
     * 组件类型
     */
    private Long typeId;
    /**
     * 是否公共组件,默认不是
     */
    private Boolean isPublic;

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
