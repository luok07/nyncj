package com.zdww.agro.bi.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;

@TableName("project_info")
public class Project {
  @TableId(type = IdType.AUTO)
  private Long id;

  /**
   * 项目名称
   */
  private String name;

  /**
   * 项目图标
   */
  private String icon;

  /**
   * 项目描述
   */
  private String description;

  /**
   * 存储空间，KB
   */
  private Integer space;

  /**
   * 状态
   */
  private Integer status;
  /**
   * 工作空间
   */
  private Long workspaceId;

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
