package com.zdww.agro.bi.core.controller;


import com.zdww.agro.bi.core.base.BusinessException;
import com.zdww.agro.bi.core.dto.ProjectDTO;
import com.zdww.agro.bi.core.service.ProjectService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.context.request.NativeWebRequest;
import com.zdww.agro.bi.core.common.Consts;
import com.zdww.agro.bi.core.common.LogAnnotation;
import com.zdww.agro.bi.core.dto.DashboardReleaseDTO;
import com.zdww.agro.bi.core.vo.ResultEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.Date;
import java.util.Objects;

/**
 * 项目管理 视图接口 实现类
 *
 */
@RestController
@Tag(name = "项目管理API")
@RequestMapping(path = "/easysight/biz/v1/project")
public class ProjectController extends BaseController {

    @Resource
    private ProjectService projectService;

    @LogAnnotation(appName = Consts.APP_NAME, moduleName = "项目管理", operation = "创建项目")
    @Operation(summary = "创建项目")
    @PostMapping(path = "/create")
    public ResultEntity create(@RequestBody @Valid ProjectDTO project, NativeWebRequest webRequest) throws BusinessException {
        return returnSuccess(projectService.create(project,webRequest));
    }

    @LogAnnotation(appName = Consts.APP_NAME, moduleName = "项目管理", operation = "修改项目")
    @Operation(summary = "修改项目")
    @PostMapping(path = "/update")
    public ResultEntity update(@RequestBody ProjectDTO project,NativeWebRequest webRequest) throws BusinessException {
        Objects.requireNonNull(project.getId(),"id不能为空");
        return returnSuccess(projectService.update(project,webRequest));
    }

    @LogAnnotation(appName = Consts.APP_NAME, moduleName = "项目管理", operation = "更新状态")
    @Operation(summary = "修改项目状态")
    @PostMapping(path = "/update/status")
    public ResultEntity updateStatus(Long id, Integer status) {
        return returnSuccess(projectService.updateStatus(id, status));
    }

    @LogAnnotation(appName = Consts.APP_NAME, moduleName = "项目管理", operation = "删除项目")
    @Operation(summary = "删除项目")
    @Parameter(name = "id", description = "项目id")
    @DeleteMapping(value = "/del/{id}")
    public ResultEntity del(@PathVariable("id") Long id,NativeWebRequest webRequest) throws BusinessException {
        projectService.del(id,webRequest);
        return returnSuccess(true);
    }

    @LogAnnotation(appName = Consts.APP_NAME, moduleName = "项目管理", operation = "逻辑修改项目")
    @Operation(summary = "逻辑删除项目")
    @Parameter(name = "id", description = "项目id")
    @DeleteMapping(value = "/logicDel/{id}")
    public ResultEntity logicDel(@PathVariable("id") Long id) {
        projectService.deleteProjectInfoById(id);
        return returnSuccess(true);
    }

    @Operation(summary = "通过主键查找项目")
    @Parameter(name = "id", description = "项目id")
    @GetMapping(value = "/find/{id}")
    public ResultEntity find(@PathVariable("id") Long id) throws BusinessException {
        return returnSuccess(projectService.findByKey(id));
    }

    @Operation(summary = "查找项目列表")
    @GetMapping(path = "/findAll")
    public ResultEntity findAll(String name, Long workspaceId, String userId, Integer status, Boolean isFull,NativeWebRequest webRequest) {
        return returnSuccess(projectService.findList(name, workspaceId, userId, status, isFull,webRequest));
    }

    @Operation(summary = "分页查找项目")
    @GetMapping(path = "/page")
    public ResultEntity page(Integer page, Integer size, String name, Long workspaceId, Date startTime, Date endTime, String userId, Integer status, Boolean del,NativeWebRequest webRequest) {
        return returnSuccess(projectService.findPage(page, size, name, workspaceId, startTime, endTime, userId, status, del,webRequest));
    }


}
