package com.zdww.agro.bi.core.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.ToString;

@Data
@ToString(callSuper = true)
@Schema(name = "组件配置文档")
public class ComponentConfigVO {
    @Schema(name = "id")
    private Long id;
    @Schema(name = "父级id")
    private Long parentId;
    @Schema(name = "名称")
    private String name;
    @Schema(name = "类型")
    private String type;
    @Schema(name = "内容")
    private String items;
    @Schema(name = "默认值")
    private String defaultValue;
    @Schema(name = "描述")
    private String description;
    @Schema(name = "是否有子节点")
    private Boolean hasChild;

}
