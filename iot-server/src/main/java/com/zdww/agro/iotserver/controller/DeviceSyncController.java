package com.zdww.agro.iotserver.controller;

import com.zdww.agro.iotserver.dto.HttpResult;
import com.zdww.agro.iotserver.service.DeviceService;
import com.zdww.agro.iotserver.vo.DeviceHistoryDataVO;
import com.zdww.agro.iotserver.vo.DeviceLastDataVO;
import com.zdww.agro.iotserver.vo.DeviceTypeDistributeVO;
import com.zdww.agro.iotserver.vo.VideoUrlVO;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * <p>
 * 为数据中心同步数据 前端控制器
 * </p>
 *
 * @author songhaozhao
 * @since 2022-12-16
 */
@RestController
@RequestMapping("/iotDevice/")
public class DeviceSyncController {

    @Autowired
    private DeviceService deviceService;

    @GetMapping(value = "/getIotCatalog")
    @ApiOperation(value = "通过安装园区名称查询园区内各类型设备数量")
    public HttpResult<List<DeviceTypeDistributeVO>> getIotCatalog(@ApiParam(name = "name", value = "园区名称") @RequestParam(value = "name") String name) {
        List<DeviceTypeDistributeVO> list = deviceService.getIotCatalog(name);
        return HttpResult.ok(list);
    }

    @GetMapping(value = "/getDeviceData")
    @ApiOperation(value = "通过安装园区名称查询园区内各类型设备实时数据")
    public HttpResult<List<DeviceLastDataVO>> getDeviceData(@ApiParam(name = "name", value = "园区名称") @RequestParam(value = "name") String name) {
        List<DeviceLastDataVO> lastdata = deviceService.getDeviceData(name);
        return HttpResult.ok(lastdata);
    }

    @GetMapping(value = "/getVideoUrl")
    @ApiOperation(value = "通过安装园区名称查询园区内视频监控播放地址")
    public HttpResult<List<VideoUrlVO>> getVideoUrl(@ApiParam(name = "name", value = "园区名称") @RequestParam(value = "name") String name) {
        List<VideoUrlVO> videoUrls = deviceService.getVideoUrl(name);
        return HttpResult.ok(videoUrls);
    }

    @GetMapping(value = "/getHistoryData")
    @ApiOperation(value = "通过安装园区名称查询园区内各设备历史数据-折线图")
    public HttpResult<List<DeviceHistoryDataVO>> getHistoryData(@ApiParam(name = "name", value = "园区名称") @RequestParam(value = "name") String name) {
        List<DeviceHistoryDataVO> dataVOList = deviceService.getHistoryData(name);
        return HttpResult.ok(dataVOList);
    }

}
