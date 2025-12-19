package com.zdww.agro.iotserver.controller;

import com.zdww.agro.iotserver.dto.HttpResult;
import com.zdww.agro.iotserver.service.DeviceService;
import com.zdww.agro.iotserver.vo.*;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/bg-device-data")
public class BgDeviceDataController {

    @Autowired
    private DeviceService deviceService;

    @GetMapping(value = "/device-list")
    @ApiOperation(value = "根据类型查询设备列表")
    public HttpResult<List<DeviceVO>> deviceList(@RequestParam("deviceType") String deviceType) {
        List<DeviceVO> list = deviceService.deviceList(deviceType);
        return HttpResult.ok(list);
    }

    @GetMapping(value = "/lastdata")
    @ApiOperation(value = "查询设备实时数据")
    public HttpResult<LastDataVO> lastdata(@RequestParam("id") Long id) {
        LastDataVO lastdata = deviceService.lastdata(id);
        return HttpResult.ok(lastdata);
    }

    // WTemp dissolveO

    @GetMapping(value = "/waterMonitorData")
    @ApiOperation(value = "查询水质设备监测数据")
    public HttpResult<WaterMonitorDataVO> waterMonitorData(@RequestParam("id") Long id) {
        WaterMonitorDataVO data = deviceService.waterMonitorData(id);
        return HttpResult.ok(data);
    }


    @GetMapping(value = "/data-list")
    @ApiOperation(value = "设备数据分析")
    public HttpResult<DeviceStatictisVO> dataList(@RequestParam("id") Long id) {
        DeviceStatictisVO dataList = deviceService.dataList(id);
        return HttpResult.ok(dataList);
    }

}
