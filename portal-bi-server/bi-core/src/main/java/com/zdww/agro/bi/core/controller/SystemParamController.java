package com.zdww.agro.bi.core.controller;


import com.zdww.agro.bi.core.base.BusinessException;
import com.zdww.agro.bi.core.dto.SystemParamDTO;
import com.zdww.agro.bi.core.entity.SystemParam;
import com.zdww.agro.bi.core.service.SystemParamService;
import com.zdww.agro.bi.core.util.BeanUtils;
import com.zdww.agro.bi.core.vo.SystemParamVO;
import org.springframework.web.bind.annotation.*;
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
import java.time.LocalDateTime;
import java.util.Date;
import java.util.Objects;

@RestController
@Tag(name="系统参数管理API")
@RequestMapping(path = "/easysight/biz/v1/systemParam")
public class SystemParamController extends BaseController {

    @Resource
    private SystemParamService systemParamService;

    @LogAnnotation(appName = Consts.APP_NAME, moduleName = "参数管理", operation = "创建参数")
    @Operation(summary = "创建系统参数")
    @PostMapping(path = "/create")
    public ResultEntity create(@RequestBody @Valid SystemParamDTO param) throws BusinessException {
        SystemParam systemParam = BeanUtils.copy(param, SystemParam.class);
        LocalDateTime now = LocalDateTime.now();
        systemParam.setCreateTime(now);
        systemParam.setUpdateTime(now);
        systemParamService.saveSystemParam(systemParam);
        return returnSuccess(BeanUtils.copy(systemParam, SystemParamVO.class));
    }

    @LogAnnotation(appName = Consts.APP_NAME, moduleName = "参数管理", operation = "修改参数")
    @Operation(summary = "修改系统参数")
    @PostMapping(path = "/update")
    public ResultEntity update(@RequestBody SystemParamDTO param) throws BusinessException {
        Objects.requireNonNull(param.getId(),"id不能为空");
        SystemParam systemParam = BeanUtils.copy(param, SystemParam.class);
        LocalDateTime now = LocalDateTime.now();
        systemParam.setUpdateTime(now);
        systemParamService.updateSystemParam(systemParam);
        return returnSuccess(BeanUtils.copy(systemParam, SystemParamVO.class));
    }

    @LogAnnotation(appName = Consts.APP_NAME, moduleName = "参数管理", operation = "删除参数")
    @Operation(summary = "删除系统参数")
    @Parameter(name = "id", description = "系统参数id")
    @DeleteMapping(value = "/del/{id}")
    public ResultEntity del(@PathVariable("id") Long id) {
        systemParamService.deleteSystemParamById(id);
        return returnSuccess(null);
    }

    @LogAnnotation(appName = Consts.APP_NAME, moduleName = "参数管理", operation = "逻辑删除参数")
    @Operation(summary = "逻辑删除系统参数")
    @Parameter(name = "id", description = "系统参数id")
    @DeleteMapping(value = "/logicDel/{id}")
    public ResultEntity logicDel(@PathVariable("id") Long id) {
        SystemParam systemParam = new SystemParam();
        systemParam.setId(id);
        systemParam.setDeletedFlag(true);
        systemParam.setUpdateTime(LocalDateTime.now());
        systemParamService.updateSystemParam(systemParam);
        return returnSuccess(null);
    }

    @Operation(summary = "通过主键查找系统参数")
    @Parameter(name = "id", description = "系统参数id")
    @GetMapping(value = "/find/{id}")
    public ResultEntity find(@PathVariable("id") Long id) throws BusinessException {
        SystemParam systemParam = systemParamService.findById(id);
        return returnSuccess(BeanUtils.copy(systemParam, SystemParamVO.class));
    }

    @Operation(summary = "查找系统参数列表")
    @GetMapping(path = "/findAll")
    public ResultEntity findAll(String name, String code, String userId) {
        return returnSuccess(BeanUtils.copyListToList(systemParamService.find(name, code, userId), SystemParamVO.class));
    }

    @Operation(summary = "分页查找系统参数")
    @GetMapping(path = "/page")
    public ResultEntity page(Integer page, Integer size, String name, String code, Date startTime, Date endTime, String userId) {
        return returnSuccess(systemParamService.findPage(page, size, name, code, startTime, endTime, userId));
    }
}
