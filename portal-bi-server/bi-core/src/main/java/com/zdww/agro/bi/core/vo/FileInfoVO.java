package com.zdww.agro.bi.core.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@ToString(callSuper = true)
@Schema(name = "文件信息")
public class FileInfoVO implements Serializable {

  private static final long serialVersionUID = -9167708103420880986L;
  @Schema(name = "文件名")
  private String name;
  @Schema(name = "文件类型")
  private String type;
  @Schema(name = "文件大小")
  private Long size;
  @Schema(name = "文件唯一标志key")
  private String fileKey;
  @Schema(name = "相对路径")
  private String relativePath;
  @Schema(name = "绝对路径")
  private String absolutePath;
  @Schema(name = "资源地址")
  private String fetchUrl;
  @Schema(name = "下载地址")
  private String downloadUrl;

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
