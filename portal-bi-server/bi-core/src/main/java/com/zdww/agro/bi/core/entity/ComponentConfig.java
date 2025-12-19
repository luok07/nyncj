package com.zdww.agro.bi.core.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

@Schema(name = "com-wee-easysight-module-sys-entity-ComponentConfig")
@Data
@Accessors(chain = true)
@AllArgsConstructor
@NoArgsConstructor
@TableName(value = "component_config")
public class ComponentConfig implements Serializable {

  private static final long serialVersionUID = -7426410642058120825L;

  private Long id;
  private Long parentId;
  private String name;
  private String type;
  private String items;
  private String defaultValue;
  private String description;
  private Boolean hasChild;

}
