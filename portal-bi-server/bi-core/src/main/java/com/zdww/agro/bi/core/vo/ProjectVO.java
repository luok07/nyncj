package com.zdww.agro.bi.core.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.beans.factory.annotation.Value;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 项目视图
 */
@Data
@Schema(name = "项目视图")
public class ProjectVO implements Serializable {

  private static final long serialVersionUID = -9163428709320946733L;
  @Value("0")
  @Schema(name = "仪表盘数量")
  private Integer num;

  @Schema(name = "用户类型")
  private String memberType;

  @Schema(name = "项目名称")
  private String name;

  @Schema(name = "项目描述")
  private String description;

  @Schema(name = "项目图标")
  private String icon;

  @Schema(name = "项目状态")
  private Integer status;

  @Schema(name = "存储空间，KB")
  private Integer space;

  @Schema(name = "工作空间")
  private Long workspaceId;

  @JsonFormat(shape = JsonFormat.Shape.STRING)
  @Schema(name = "主键id，新增操作不用传递，修改操作必须传递")
  private Long id;

  @Schema(name = "修改者id")
  private String updateUserId;

  @Schema(name = "创建者id")
  private String createUserId;

  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
  @Schema(name = "创建时间")
  private LocalDateTime createTime;

  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
  @Schema(name = "修改时间")
  private LocalDateTime updateTime;

  @Schema(name = "逻辑删除标志")
  private Boolean deletedFlag;
}
