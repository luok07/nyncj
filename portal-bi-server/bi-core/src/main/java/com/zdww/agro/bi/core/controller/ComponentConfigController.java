package com.zdww.agro.bi.core.controller;

import com.zdww.agro.bi.core.service.ComponentConfigService;
import com.zdww.agro.bi.core.vo.ResultEntity;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * 组件配置
 */
@Tag(name = "组件配置")
@RestController
@RequestMapping("/easysight/biz/v1/componentConfig")
public class ComponentConfigController extends BaseController {

    @Resource
    private ComponentConfigService componentConfigService;

    @GetMapping("/list")
    public ResultEntity list(Long parentId, Integer page, Integer size) {
        return returnSuccess(componentConfigService.findPage(page, size, parentId));
    }
}
