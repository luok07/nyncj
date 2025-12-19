package com.zdww.agro.bi.core.controller;

import com.zdww.agro.bi.core.base.BusinessException;
import com.zdww.agro.bi.core.common.Consts;
import com.zdww.agro.bi.core.common.LogAnnotation;
import com.zdww.agro.bi.core.dto.DashboardReleaseDTO;
import com.zdww.agro.bi.core.dto.IndustryTypeDTO;
import com.zdww.agro.bi.core.entity.IndustryType;
import com.zdww.agro.bi.core.service.IndustryTypeService;
import com.zdww.agro.bi.core.util.BeanUtils;
import com.zdww.agro.bi.core.vo.IndustryTypeVO;
import com.zdww.agro.bi.core.vo.ResultEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.Date;
import java.util.Objects;

/**
 * 行业类别 视图接口 实现类
 *
 */
@RestController
@Tag(name="行业类别管理API")
@RequestMapping(path = "/easysight/biz/v1/industryType")
public class IndustryTypeController extends BaseController {

    @Resource
    private IndustryTypeService industryTypeService;

    @LogAnnotation(appName = Consts.APP_NAME, moduleName = "行业类别管理", operation = "创建行业类别")
    @Operation(summary = "创建行业类别")
    @PostMapping(path = "/create")
    public ResultEntity create(@RequestBody @Valid IndustryTypeDTO componentTypeDTO) throws BusinessException {
        IndustryType industryType = BeanUtils.copy(componentTypeDTO, IndustryType.class);
        industryTypeService.saveIndustryType(industryType);
        return returnSuccess(true);
    }

    @LogAnnotation(appName = Consts.APP_NAME, moduleName = "行业类别管理", operation = "修改行业类别")
    @Operation(summary = "修改行业类别")
    @PostMapping(path = "/update")
    public ResultEntity update(@RequestBody IndustryTypeDTO componentTypeDTO) throws BusinessException {
        Objects.requireNonNull(componentTypeDTO.getId(),"id不能为空");
        IndustryType componentType = BeanUtils.copy(componentTypeDTO, IndustryType.class);
        industryTypeService.updateIndustryType(componentType);
        return returnSuccess(true);
    }

    @LogAnnotation(appName = Consts.APP_NAME, moduleName = "行业类别管理", operation = "删除行业类别")
    @Operation(summary = "删除行业类别")
    @Parameter(name = "id", description = "行业类别id")
    @DeleteMapping(value = "/del/{id}")
    public ResultEntity del(@PathVariable("id") Long id) {
    	industryTypeService.deleteIndustryType(id);
        return returnSuccess(null);
    }

    @Operation(summary = "通过主键查找行业类别")
    @Parameter(name = "id", description = "行业类别id")
    @GetMapping(value = "/find/{id}")
    public ResultEntity find(@PathVariable("id") Long id) throws BusinessException {
        return returnSuccess(BeanUtils.copy(industryTypeService.findById(id), IndustryTypeVO.class));
    }

    @Operation(summary = "查找行业类别列表")
    @GetMapping(path = "/findAll")
    public ResultEntity findAll(String name, String userId) {
        return returnSuccess(industryTypeService.findAll(name, userId));
    }

    @Operation(summary = "分页查找行业类别")
    @GetMapping(path = "/page")
    public ResultEntity page(Integer page, Integer size, String name, Date startTime, Date endTime, String userId) {
        return returnSuccess(industryTypeService.findPage(page, size, name, startTime, endTime, userId));
    }

}
