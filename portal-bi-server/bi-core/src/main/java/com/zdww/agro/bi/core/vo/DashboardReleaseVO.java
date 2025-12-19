package com.zdww.agro.bi.core.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.zdww.agro.bi.core.dto.DashboardComponentReleaseDTO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 仪表盘视图
 *
 */
@Data
@ToString(callSuper = true)
@Schema(name = "仪表盘视图")
public class DashboardReleaseVO{

    @Schema(name = "公开访问链接")
    private String publicUrl;
    @Schema(name = "公开访问key")
    private String publicKey;

    @Schema(name = "仪表盘名称")
    private String name;

    @Schema(name = "缩略图")
    private String miniImage;

    @Schema(name = "基础配置")
    private String setting;

    @NotNull(message = "必须指定项目")
    @Schema(name = "项目id")
    private Long projectId;

    @Schema(name = "仪表盘id")
    private Long dashboardId;

    @Schema(name = "仪表盘状态，0-未发布，1-发布，2-模板公开")
    private Integer status;

    @Schema(name = "是否模板")
    private Boolean isTemplate;

    @Schema(name = "说明")
    private String comment;

    @Schema(name = "行业Id")
    private Long industryId;
    @Schema(name = "是否公共")
    private Boolean isPublic;
    @Schema(name = "是否发布")
    private Boolean isPublish;
    @Schema(name = "版本")
    private Long version;
    @Schema(name = "组件列表")
    private List<DashboardComponentReleaseDTO> components;
    @Schema(name = "生效开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime startTime;
    @Schema(name = "生效截止时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime endTime;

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
