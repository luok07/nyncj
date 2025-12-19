package com.zdww.agro.bi.core.controller;


import com.zdww.agro.bi.core.base.BusinessException;
import com.zdww.agro.bi.core.dto.ViewComponentDTO;
import com.zdww.agro.bi.core.service.ViewComponentService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.context.request.NativeWebRequest;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.Objects;
import com.zdww.agro.bi.core.common.Consts;
import com.zdww.agro.bi.core.common.LogAnnotation;
import com.zdww.agro.bi.core.dto.DashboardReleaseDTO;
import com.zdww.agro.bi.core.vo.ResultEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
/**
 * 组件管理 视图接口 实现类
 *
 */
@RestController
@Tag(name="组件管理API")
@RequestMapping(path = "/easysight/biz/v1/viewComponent")
public class ViewComponentController extends BaseController {

    @Resource
    private ViewComponentService viewComponentService;

    @LogAnnotation(appName = Consts.APP_NAME, moduleName = "组件管理", operation = "创建组件")
    @Operation(summary = "创建组件")
    @PostMapping(path = "/create")
    public ResultEntity create(@RequestBody @Valid ViewComponentDTO viewComponent, NativeWebRequest webRequest) throws BusinessException {
        return returnSuccess(viewComponentService.create(viewComponent, webRequest));
    }

    @LogAnnotation(appName = Consts.APP_NAME, moduleName = "组件管理", operation = "修改组件")
    @Operation(summary = "修改组件")
    @PostMapping(path = "/update")
    public ResultEntity update(@RequestBody ViewComponentDTO viewComponent) throws BusinessException {
        Objects.requireNonNull(viewComponent.getId(),"id不能为空");
        return returnSuccess(viewComponentService.update(viewComponent));
    }

    @LogAnnotation(appName = Consts.APP_NAME, moduleName = "组件管理", operation = "创建组件状态")
    @Operation(summary = "修改组件状态")
    @PostMapping(path = "/update/status")
    public ResultEntity updateStatus(Long id, Integer status) throws BusinessException {
        return returnSuccess(viewComponentService.updateStatus(id, status));
    }

    @LogAnnotation(appName = Consts.APP_NAME, moduleName = "组件管理", operation = "删除组件")
    @Operation(summary = "删除组件")
    @Parameter(name = "id", description = "组件id")
    @DeleteMapping(value = "/del/{id}")
    public ResultEntity del(@PathVariable("id") Long id) throws BusinessException {
        viewComponentService.deleteViewComponent(id);
        return returnSuccess(true);
    }

    @LogAnnotation(appName = Consts.APP_NAME, moduleName = "组件管理", operation = "逻辑删除组件")
    @Operation(summary = "逻辑删除组件")
    @Parameter(name = "id", description = "组件id")
    @DeleteMapping(value = "/logicDel/{id}")
    public ResultEntity logicDel(@PathVariable("id") Long id) throws BusinessException {
        viewComponentService.deleteViewComponent(id);
        return returnSuccess(true);
    }

    @Operation(summary = "通过主键查找组件")
    @Parameter(name = "id", description = "组件id")
    @GetMapping(value = "/find/{id}")
    public ResultEntity find(@PathVariable("id") Long id) throws BusinessException {
        return returnSuccess(viewComponentService.findByKey(id));
    }

    @Operation(summary = "查找组件列表")
    @GetMapping(path = "/findAll")
    public ResultEntity findAll(String name, Long typeId, String userId,Boolean isPublic,NativeWebRequest webRequest) throws BusinessException {
        return returnSuccess(viewComponentService.findList(name, typeId, userId,isPublic,webRequest));
    }

    @Operation(summary = "分页查找组件")
    @GetMapping(path = "/page")
    public ResultEntity page(Integer page, Integer size, String name, Long typeId,String userId,Boolean isPublic,NativeWebRequest webRequest) throws BusinessException {
        return returnSuccess(viewComponentService.findPage(page, size, name, typeId,userId, isPublic,webRequest));
    }

    @Operation(summary = "判断英文名称是否存在")
    @GetMapping(path = "/enameExists")
    public ResultEntity enameExists(String ename, Long id) throws BusinessException {
        return returnSuccess(viewComponentService.enameExist(ename, id));
    }

}
