package com.zdww.agro.iotserver.controller;

import com.zdww.agro.iotserver.dto.HttpResult;
import com.zdww.agro.iotserver.entity.Catalog;
import com.zdww.agro.iotserver.service.DeviceService;
import com.zdww.agro.iotserver.vo.*;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/bg-device-condition")
public class BgDeviceConditionController {

    @Autowired
    private DeviceService deviceService;

    @GetMapping(value = "/type-distribute")
    @ApiOperation(value = "设备分类情况")
    public HttpResult<List<DeviceTypeDistributeVO>> typeDistribute() {
        List<DeviceTypeDistributeVO> list = deviceService.typeDistribute();
        return HttpResult.ok(list);
    }

    @GetMapping(value = "/detail-list")
    @ApiOperation(value = "设备明细情况")
    public HttpResult<List<DeviceDetailVO>> detailList() {
        List<DeviceDetailVO> list = deviceService.detailList();
        return HttpResult.ok(list);
    }

    @GetMapping(value = "/state-count")
    @ApiOperation(value = "设备在线离线数")
    public HttpResult<DeviceStateVO> stateCount() {
        DeviceStateVO deviceStateVO = deviceService.stateCount();
        return HttpResult.ok(deviceStateVO);
    }


    @GetMapping(value = "/city-count")
    @ApiOperation(value = "设备分布")
    public HttpResult<List<DeciveCityVO>> deviceCityCount() {
        List<DeciveCityVO> list = deviceService.deviceCityCount();
        return HttpResult.ok(list);
    }


    @GetMapping(value = "/area-count")
    @ApiOperation(value = "设备区域分布")
    public HttpResult<List<DeciveCityVO>> deviceAreaCount() {
        List<DeciveCityVO> list = deviceService.deviceCityCount();
        return HttpResult.ok(list);
    }

    @GetMapping(value = "/last-data-list")
    @ApiOperation(value = "设备实时数据")
    public HttpResult<List<DeviceLastData>> lastDataList() {
        List<DeviceLastData> list = deviceService.lastDataList();
        return HttpResult.ok(list);
    }

    @GetMapping(value = "/device-catalog-num")
    @ApiOperation(value = "设备类型汇总")
    public HttpResult<List<DeviceCatalogVO>> deviceCatalogNumCount() {
        List<DeviceCatalogVO> list = deviceService.deviceCatalogNumCount();
        return HttpResult.ok(list);
    }

    @GetMapping(value = "/garden-count")
    @ApiOperation(value = "查询主体的设备数量")
    public HttpResult<Integer> gardenCount(String gardenName) {
        Integer gardenCount = deviceService.gardenCount(gardenName);
        return HttpResult.ok(gardenCount);
    }

    @GetMapping(value = "/garden-device-data")
    @ApiOperation(value = "查询主体最近更新数据的设备的感知数据")
    public HttpResult<DeviceLastDataVO> gardenDeviceData(String gardenName) {
        DeviceLastDataVO lastdata = deviceService.gardenDeviceData(gardenName);
        if(lastdata != null){
            return HttpResult.ok(lastdata);
        }
        return HttpResult.error(201,"该主体没有设备");
    }

}
