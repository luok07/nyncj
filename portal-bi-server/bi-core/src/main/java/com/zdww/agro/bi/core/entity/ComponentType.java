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
 * 组件类型信息
 *
 */
@Data
@ToString(callSuper = true)
@TableName(value = "component_type")
public class ComponentType implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 组件类型名称
     */
    private String name;

    /**
     * 组件类型英文名称，名称唯一
     */
    private String ename;

    /**
     * 组件类型描述
     */
    private String comment;
    /**
     * 上级
     */
    private Long parentId;
    /**
     * 排序
     */
    private Integer orderNumber;
    /**
     * 图标
     */
    private String icon;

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
