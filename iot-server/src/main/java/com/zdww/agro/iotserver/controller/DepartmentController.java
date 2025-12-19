package com.zdww.agro.iotserver.controller;


import com.zdww.agro.iotserver.dto.HttpResult;
import com.zdww.agro.iotserver.entity.Catalog;
import com.zdww.agro.iotserver.entity.Department;
import com.zdww.agro.iotserver.service.DepartmentService;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * <p>
 * 单位 前端控制器
 * </p>
 *
 * @author songhaozhao
 * @since 2022-12-16
 */
@RestController
@RequestMapping("/department")
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;

    @GetMapping(value = "/list")
    @ApiOperation(value = "单位列表")
    public HttpResult<List<Department>> getList() {
        List<Department> list = departmentService.list();
        return HttpResult.ok(list);
    }

    @GetMapping(value = "/dataUnit")
    @ApiOperation(value = "已对接数据单位")
    public HttpResult<List<Department>> dataUnit() {
        List<Department> list = departmentService.dataUnit();
        return HttpResult.ok(list);
    }

}
