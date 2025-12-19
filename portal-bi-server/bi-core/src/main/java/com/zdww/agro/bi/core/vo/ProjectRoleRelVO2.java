package com.zdww.agro.bi.core.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

@Data
@Schema(name = "项目视图")
public class ProjectRoleRelVO2 implements Serializable {

    private static final long serialVersionUID = -9163428709320946733L;

    @Schema(name = "主键")
    private Long id;

    @Schema(name = "项目主键")
    private Long projectId;

    @Schema(name = "角色id")
    private String roleId;

    @Schema(name = "应用编码")
    private String appCode;

    @Schema(name = "应用所属角色")
    private List<Map<String,Object>> roleList;


}
