package com.zdww.agro.bi.core.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.time.LocalDateTime;

/**
 * 仪表盘组件配置信息
 *
 */
@Data
@ToString(callSuper = true)
@Schema(name = "组件发布配置信息")
public class DashboardComponentReleaseDTO{

    @Schema(name = "UI组件id")
    private Long componentId;

    @Schema(name = "组件名称")
    private String componentName;

    @Schema(name = "发布版本id")
    private Long releaseId;

    @Schema(name = "组件配置")
    private String setting;

    @Schema(name = "查询语句配置")
    private String queryContent;

    @Schema(name = "数据集Id")
    private Long dataSetId;

    @Schema(name = "顺序")
    private Integer orderNumber;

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
