package com.zdww.agro.bi.core.controller;


import com.zdww.agro.bi.core.base.BusinessException;
import com.zdww.agro.bi.core.common.Consts;
import com.zdww.agro.bi.core.common.LogAnnotation;
import com.zdww.agro.bi.core.dto.DashboardReleaseDTO;
import com.zdww.agro.bi.core.entity.DashboardRelease;
import com.zdww.agro.bi.core.service.DashboardReleaseService;
import com.zdww.agro.bi.core.util.BeanUtils;
import com.zdww.agro.bi.core.vo.DashboardReleaseVO;
import com.zdww.agro.bi.core.vo.ResultEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import javax.annotation.Resource;
import java.util.Objects;

/**
 * 仪表盘 视图接口 实现类
 *
 */
@RestController
@Tag(name="改发布版本管理API")
@RequestMapping(path = "/easysight/biz/v1/dashboardRelease")
public class DashboardReleaseController extends BaseController {

    @Resource
    private com.zdww.agro.bi.core.service.DashboardReleaseService DashboardReleaseService;


    @LogAnnotation(appName = Consts.APP_NAME, moduleName = "仪表盘发布版本管理", operation = "修改发布版本")
    @Operation(summary = "修改发布版本")
    @PostMapping(path = "/update")
    public ResultEntity update(@RequestBody DashboardReleaseDTO dashboard) throws BusinessException {
        Objects.requireNonNull(dashboard.getId(),"仪表盘id不能为空");
        DashboardRelease dashboardRelease = BeanUtils.copy(dashboard, DashboardRelease.class);
        DashboardReleaseService.updateDashboardRelease(dashboardRelease);
        DashboardReleaseVO re = BeanUtils.copy(dashboardRelease, DashboardReleaseVO.class);
        return returnSuccess(re);
    }

    @LogAnnotation(appName = Consts.APP_NAME, moduleName = "仪表盘发布版本管理", operation = "删除发布版本")
    @Operation(summary = "删除改发布版本")
    @Parameter(name = "id", description = "改发布版本id")
    @DeleteMapping(value = "/del/{id}")
    public ResultEntity del(@PathVariable("id") Long id) {
        DashboardReleaseService.deleteDashboardById(id);
        return returnSuccess(true);
    }

    @LogAnnotation(appName = Consts.APP_NAME, moduleName = "仪表盘发布版本管理", operation = "逻辑删除发布版本")
    @Operation(summary = "逻辑删除改发布版本")
    @Parameter(name = "id", description = "改发布版本id")
    @DeleteMapping(value = "/logicDel/{id}")
    public ResultEntity logicDel(@PathVariable("id") Long id) {
        DashboardReleaseService.logicDelByDashboardId(id);
        return returnSuccess(true);
    }

    @Operation(summary = "通过主键查找改发布版本")
    @Parameter(name = "id", description = "改发布版本id")
    @GetMapping(value = "/find/{id}")
    public ResultEntity find(@PathVariable("id") Long id) throws BusinessException {
        return returnSuccess(DashboardReleaseService.findByKey(id));
    }

    @Operation(summary = "查找改发布版本列表")
    @GetMapping(path = "/findAll")
    public ResultEntity findAll( Long projectId, Long dashboardId,Long version) {
        return returnSuccess(DashboardReleaseService.findList(projectId, dashboardId, version));
    }

    @Operation(summary = "分页查找改发布版本")
    @GetMapping(path = "/page")
    public ResultEntity page(Integer page, Integer size, Long projectId, Long dashboardId,Long version) {
        return returnSuccess(DashboardReleaseService.findPage(page, size,projectId, dashboardId, version));
    }

    @LogAnnotation(appName = Consts.APP_NAME, moduleName = "仪表盘发布版本管理", operation = "历史版本下线")
    @Operation(summary = "下线")
    @GetMapping(path = "/offline")
    public ResultEntity offline(Long id) {
        DashboardRelease release = new DashboardRelease();
        release.setId(id);
        release.setIsPublish(false);
        DashboardReleaseService.updateDashboardRelease(release);
        return returnSuccess(true);
    }

    @LogAnnotation(appName = Consts.APP_NAME, moduleName = "仪表盘发布版本管理", operation = "历史版本上线")
    @Operation(summary = "上线")
    @GetMapping(path = "/online")
    public ResultEntity online(Long id) {
        DashboardRelease release = new DashboardRelease();
        release.setId(id);
        release.setIsPublish(true);
        DashboardReleaseService.updateDashboardRelease(release);
        return returnSuccess(true);
    }
}
