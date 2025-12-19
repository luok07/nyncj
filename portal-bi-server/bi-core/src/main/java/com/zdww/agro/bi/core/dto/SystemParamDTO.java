package com.zdww.agro.bi.core.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

import java.time.LocalDateTime;

@Data
@ToString(callSuper = true)
@Schema(name = "系统参数信息")
public class SystemParamDTO{
    @Schema(name = "参数名")
    private String name;
    @Schema(name = "参数编码")
    private String paramCode;
    @Schema(name = "参数值")
    private String paramValue;
    @Schema(name = "说明")
    private String comment;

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
