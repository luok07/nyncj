package com.zdww.agro.bi.core.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

/**
 * dataV组件视图
 *
 */
@Data
@Schema(name = "dataV组件视图")
public class ViewComponentVO{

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

}
