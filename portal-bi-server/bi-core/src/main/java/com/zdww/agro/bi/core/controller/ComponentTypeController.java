package com.zdww.agro.bi.core.controller;


import com.zdww.agro.bi.core.base.BusinessException;
import com.zdww.agro.bi.core.common.Consts;
import com.zdww.agro.bi.core.common.LogAnnotation;
import com.zdww.agro.bi.core.dto.ComponentTypeDTO;
import com.zdww.agro.bi.core.entity.ComponentType;
import com.zdww.agro.bi.core.service.ComponentTypeService;
import com.zdww.agro.bi.core.util.BeanUtils;
import com.zdww.agro.bi.core.vo.ResultEntity;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.Objects;

/**
 * 组件类型 视图接口 实现类
 */
@RestController
@Tag(name = "组件类型管理API")
@RequestMapping("/easysight/biz/v1/componentType")
public class ComponentTypeController extends BaseController {

  @Resource
  private ComponentTypeService componentTypeService;

  @LogAnnotation(appName = Consts.APP_NAME, moduleName = "组件类型管理", operation = "创建组件类型")
  @Operation(summary = "创建类型")
  @PostMapping(path = "/create")
  public ResultEntity create(@RequestBody @Valid ComponentTypeDTO componentTypeDTO)
      throws BusinessException {
    ComponentType componentType = BeanUtils.copy(componentTypeDTO, ComponentType.class);
    if (componentTypeService.enameExist(componentTypeDTO.getEname(), componentType.getId())) {
      return returnFail("英文名称已经存在");
    }
    componentTypeService.saveComponentType(componentType);
    return returnSuccess();
  }

  @LogAnnotation(appName = Consts.APP_NAME, moduleName = "组件类型管理", operation = "修改组件类型")
  @Operation(summary = "修改组件类型")
  @PostMapping(path = "/update")
  public ResultEntity update(@RequestBody ComponentTypeDTO componentTypeDTO)
      throws BusinessException {
    Objects.requireNonNull(componentTypeDTO.getId(), "id不能为空");
    ComponentType componentType = BeanUtils.copy(componentTypeDTO, ComponentType.class);
    if (componentTypeService.enameExist(componentTypeDTO.getEname(), componentType.getId())) {
      return returnFail("英文名称已经存在");
    }
    componentTypeService.updateComponentType(componentType);
    return returnSuccess();
  }

  @LogAnnotation(appName = Consts.APP_NAME, moduleName = "组件类型管理", operation = "删除组件类型")
  @Operation(summary = "删除组件类型")
  @Parameter(name = "id", description = "组件类型id")
  @DeleteMapping(value = "/del/{id}")
  public ResultEntity del(@PathVariable("id") Long id) {
    componentTypeService.deleteComponentType(id);
    return returnSuccess();
  }

  @Operation(summary = "通过主键查找组件类型")
  @Parameter(name = "id", description = "组件类型id")
  @GetMapping(value = "/find/{id}")
  public ResultEntity find(@PathVariable("id") Long id) throws BusinessException {
    return returnSuccess(BeanUtils.copy(componentTypeService.findById(id), ComponentTypeDTO.class));
  }

  @Operation(summary = "查找组件类型列表")
  @GetMapping(path = "/findAll")
  public ResultEntity findAll(String name, String userId, Long parentId) {
    return returnSuccess(componentTypeService.findAll(name, userId, parentId));
  }

  @Operation(summary = "分页查找组件类型")
  @GetMapping(path = "/page")
  public ResultEntity page(Integer page, Integer size, String name, String userId, Long parentId) {
    return returnSuccess(componentTypeService.findPage(page, size, name, userId, parentId));
  }

}
