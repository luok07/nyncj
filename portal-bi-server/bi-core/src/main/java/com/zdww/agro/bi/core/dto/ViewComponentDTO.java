package com.zdww.agro.bi.core.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;

import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;


/**
 * 前端可视化组件
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@Schema(name = "前端dataV组件")
public class ViewComponentDTO {

  @Schema(name = "组件名称")
  private String name;

  @Schema(name = "组件英文名称,不能重复")
  private String ename;

  @Schema(name = "组件说明")
  private String comment;

  @Schema(name = "组件配置")
  private String content;

  @Schema(name = "组件图标")
  private String icon;

  @Schema(name = "组件状态")
  private Integer status;

  @Schema(name = "组件排序")
  private Integer orderNumber;

  @NotNull(message = "组件类型不能为空")
  @Schema(name = "组件类型Id")
  private Long typeId;
  @Schema(name = "是否公共组件,默认不是")
  private Boolean isPublic;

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

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public String getEname() {
    return ename;
  }

  public void setEname(String ename) {
    this.ename = ename;
  }

  public String getComment() {
    return comment;
  }

  public void setComment(String comment) {
    this.comment = comment;
  }

  public String getContent() {
    return content;
  }

  public void setContent(String content) {
    this.content = content;
  }

  public String getIcon() {
    return icon;
  }

  public void setIcon(String icon) {
    this.icon = icon;
  }

  public Integer getStatus() {
    return status;
  }

  public void setStatus(Integer status) {
    this.status = status;
  }

  public Integer getOrderNumber() {
    return orderNumber;
  }

  public void setOrderNumber(Integer orderNumber) {
    this.orderNumber = orderNumber;
  }

  public Long getTypeId() {
    return typeId;
  }

  public void setTypeId(Long typeId) {
    this.typeId = typeId;
  }

  public Boolean getPublic() {
    return isPublic;
  }

  public void setPublic(Boolean aPublic) {
    isPublic = aPublic;
  }

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public String getUpdateUserId() {
    return updateUserId;
  }

  public void setUpdateUserId(String updateUserId) {
    this.updateUserId = updateUserId;
  }

  public String getCreateUserId() {
    return createUserId;
  }

  public void setCreateUserId(String createUserId) {
    this.createUserId = createUserId;
  }

  public LocalDateTime getCreateTime() {
    return createTime;
  }

  public void setCreateTime(LocalDateTime createTime) {
    this.createTime = createTime;
  }

  public LocalDateTime getUpdateTime() {
    return updateTime;
  }

  public void setUpdateTime(LocalDateTime updateTime) {
    this.updateTime = updateTime;
  }

  public Boolean getDeletedFlag() {
    return deletedFlag;
  }

  public void setDeletedFlag(Boolean deletedFlag) {
    this.deletedFlag = deletedFlag;
  }
}
