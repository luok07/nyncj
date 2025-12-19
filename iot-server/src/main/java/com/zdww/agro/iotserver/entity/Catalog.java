package com.zdww.agro.iotserver.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

/**
 * <p>
 * 资源类别
 * </p>
 *
 * @author songhaozhao
 * @since 2022-12-16
 */
@Getter
@Setter
@Accessors(chain = true)
@TableName("catalog")
@ApiModel(value = "Catalog对象", description = "资源类别")
public class Catalog implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty("类别数目")
    @TableId("catalog_number")
    private String catalogNumber;

    @ApiModelProperty("类别名称")
    @TableField("catalog_name")
    private String catalogName;

    @ApiModelProperty("类型")
    @TableField("catalog_type")
    private Integer catalogType;

    @ApiModelProperty("图标")
    @TableField("icon")
    private String icon;

    @ApiModelProperty("是否启用")
    @TableField("state")
    private String state;


}
