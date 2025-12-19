package com.zdww.agro.iotserver.controller;

import com.zdww.agro.iotserver.dto.HttpResult;
import com.zdww.agro.iotserver.entity.Catalog;
import com.zdww.agro.iotserver.entity.DeviceArea;
import com.zdww.agro.iotserver.service.CatalogService;
import com.zdww.agro.iotserver.service.DeviceAreaService;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/deviceArea")
public class DeviceAreaController {


    @Autowired
    private DeviceAreaService deviceAreaService;

    @GetMapping(value = "/list")
    @ApiOperation(value = "设备所属地区列表")
    public HttpResult<List<DeviceArea>> getList() {
        List<DeviceArea> list = deviceAreaService.list();
        return HttpResult.ok(list);
    }
}
