package com.zdww.agro.iotserver.controller;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.gsww.iot.api.OpenIotApi;
import com.gsww.iot.model.VideoDeviceData;
import com.zdww.agro.iotserver.dto.DeviceDTO;
import com.zdww.agro.iotserver.dto.HttpResult;
import com.zdww.agro.iotserver.entity.Device;
import com.zdww.agro.iotserver.service.DeviceService;
import com.zdww.agro.iotserver.vo.DeviceInfoVO;
import com.zdww.agro.iotserver.vo.DevicePageVO;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.HashMap;
import java.util.List;

/**
 * <p>
 * 设备信息 前端控制器
 * </p>
 *
 * @author songhaozhao
 * @since 2022-12-16
 */
@RestController
@RequestMapping("/device")
public class DeviceController {

    @Autowired
    private DeviceService deviceService;


    @GetMapping("/page")
    @ApiOperation("设备分页列表")
    public HttpResult page(@ApiParam(name = "pageNo", value = "页码") @RequestParam(value = "pageNo", required = false, defaultValue = "1") Long pageNo,
                           @ApiParam(name = "pageSize", value = "页面大小") @RequestParam(value = "pageSize", required = false, defaultValue = "10") Long pageSize,
                           @ApiParam(name = "deviceState", value = "设备状态") @RequestParam(value = "deviceState", required = false) String deviceState,
                           @ApiParam(name = "deviceName", value = "设备名称") @RequestParam(value = "deviceName", required = false) String deviceName,
                           @ApiParam(name = "deviceCode", value = "设备编码") @RequestParam(value = "deviceCode", required = false) String deviceCode,
                           @ApiParam(name = "unitUuid", value = "单位ID") @RequestParam(value = "unitUuid", required = false) String unitUuid,
                           @ApiParam(name = "deviceType", value = "设备类型") @RequestParam(value = "deviceType", required = false) String deviceType) {

        Page<Device> page = deviceService.pageList(pageNo, pageSize, deviceName, deviceCode, deviceState, unitUuid, deviceType);
        return HttpResult.ok(page);
    }


    @GetMapping("/pageList")
    @ApiOperation("设备分页列表")
    public HttpResult pageList(@ApiParam(name = "pageNo", value = "页码") @RequestParam(value = "pageNo", required = false, defaultValue = "1") Long pageNo,
                               @ApiParam(name = "pageSize", value = "页面大小") @RequestParam(value = "pageSize", required = false, defaultValue = "10") Long pageSize,
                               @ApiParam(name = "deviceState", value = "设备状态") @RequestParam(value = "deviceState", required = false) String deviceState,
                               @ApiParam(name = "deviceName", value = "设备名称") @RequestParam(value = "deviceName", required = false) String deviceName,
                               @ApiParam(name = "deviceCode", value = "设备编码") @RequestParam(value = "deviceCode", required = false) String deviceCode,
                               @ApiParam(name = "areaCode", value = "地区编码") @RequestParam(value = "areaCode", required = false) String areaCode,
                               @ApiParam(name = "deviceType", value = "设备类型") @RequestParam(value = "deviceType", required = false) String deviceType,
                               @ApiParam(name = "orgName", value = "主体名称") @RequestParam(value = "orgName", required = false) String orgName) {

        List<DevicePageVO> list = deviceService.getList(pageNo, pageSize, deviceName, deviceCode, deviceState, areaCode, deviceType,orgName);
        Integer count = deviceService.getCount(deviceName, deviceCode, deviceState, areaCode, deviceType,orgName);
        HashMap<String,Object> map = new HashMap<>();
        map.put("records",list);
        map.put("total",count);
        map.put("current",pageNo);
        return HttpResult.ok(map);
    }

    @GetMapping("/detail")
    @ApiOperation("设备详情")
    public HttpResult detail(@ApiParam(name = "sbbh", value = "设备编号") @RequestParam(value = "sbbh") String sbbh) {

        DeviceInfoVO deviceInfoVO = deviceService.getDetail(sbbh);
        return HttpResult.ok(deviceInfoVO);
    }

    @GetMapping("/export")
    @ApiOperation("设备分页列表")
    public void exportExcel(HttpServletResponse response,
                            @ApiParam(name = "deviceState", value = "设备状态") @RequestParam(value = "deviceState", required = false) String deviceState,
                            @ApiParam(name = "deviceName", value = "设备名称") @RequestParam(value = "deviceName", required = false) String deviceName,
                            @ApiParam(name = "deviceCode", value = "设备编码") @RequestParam(value = "deviceCode", required = false) String deviceCode,
                            @ApiParam(name = "unitUuid", value = "单位ID") @RequestParam(value = "unitUuid", required = false) String unitUuid,
                            @ApiParam(name = "deviceType", value = "设备类型") @RequestParam(value = "deviceType", required = false) String deviceType) {

        deviceService.exportExcel(response, deviceName, deviceCode, deviceState, unitUuid, deviceType);
    }


    @GetMapping("/getVideoUrl")
    @ApiOperation("获取摄像头播放地址")
    public HttpResult getVideoUrl(@ApiParam(name = "sbbh", value = "设备编号") @RequestParam(value = "sbbh") String sbbh) {
        String deviceId = sbbh != null ? sbbh.split("_")[0] : "";
        String channelId = sbbh != null ? sbbh.split("_")[1] : "";
        VideoDeviceData videoDeviceData = OpenIotApi.queryVideoDevice(deviceId,channelId);
        return HttpResult.ok(videoDeviceData);
    }


    @PostMapping("/updateDevice")
    @ApiOperation("修改设备信息")
    public HttpResult updateDevice(@RequestBody DeviceDTO deviceDTO) {
        Device device = new Device();
        device.setId(deviceDTO.getId());
        device.setCatalogChild(deviceDTO.getCatalogChild());
        device.setSbbh(deviceDTO.getSbbh());
        device.setSbmc(deviceDTO.getSbmc());
        device.setCustomName(deviceDTO.getCustomName());
        device.setMonitorCrop(deviceDTO.getMonitorCrop());
        device.setMonitorTarget(deviceDTO.getMonitorTarget());
        device.setOrgId(deviceDTO.getOrgId());
        device.setCollectFrequency(deviceDTO.getCollectFrequency());
        device.setIsSendProvince(deviceDTO.getIsSendProvince());
        boolean flag = deviceService.updateById(device);
        return HttpResult.ok(flag);
    }

}
