package com.zdww.agro.bi.core.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.io.Serializable;

/**
 * @Classname BaseDto
 * @Description BaseDto
 */
@Schema(name = "BaseDto", description = "分页查询基类信息DTO")
public class BaseDto implements Serializable {

  private static final long serialVersionUID = -5652730918800431925L;

  /**
   * 当前页码
   */
  @Schema(name = "当前页码", description = "pageNo")
  private int pageNo = 1;

  /**
   * 每页数量
   */
  @Schema(name = "每页数量", description = "pageSize")
  private int pageSize = 10;

  public int getPageNo() {
    return pageNo;
  }

  public void setPageNo(int pageNo) {
    this.pageNo = pageNo;
  }

  public int getPageSize() {
    return pageSize;
  }

  public void setPageSize(int pageSize) {
    this.pageSize = pageSize;
  }
}
