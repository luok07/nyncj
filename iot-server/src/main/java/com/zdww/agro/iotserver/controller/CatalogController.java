package com.zdww.agro.iotserver.controller;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.zdww.agro.iotserver.dto.HttpResult;
import com.zdww.agro.iotserver.entity.Catalog;
import com.zdww.agro.iotserver.service.CatalogService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * <p>
 * 资源类别 前端控制器
 * </p>
 *
 * @author songhaozhao
 * @since 2022-12-16
 */
@RestController
@RequestMapping("/catalog")
public class CatalogController {

    @Autowired
    private CatalogService catalogService;

    @GetMapping(value = "/list")
    @ApiOperation(value = "设备类型列表")
    public HttpResult<List<Catalog>> getList() {
        List<Catalog> list = catalogService.list();
        return HttpResult.ok(list);
    }




}
