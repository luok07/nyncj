package com.zdww.agro.iotserver.service.impl;

import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.gsww.iot.api.OpenIotApi;
import com.gsww.iot.model.*;
import com.zdww.agro.iotserver.entity.Department;
import com.zdww.agro.iotserver.entity.Device;
import com.zdww.agro.iotserver.service.BasicDataSyncService;
import com.zdww.agro.iotserver.service.CatalogService;
import com.zdww.agro.iotserver.service.DepartmentService;
import com.zdww.agro.iotserver.service.DeviceService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Slf4j
@Service
public class BasicDataSyncServiceImpl implements BasicDataSyncService {

    @Autowired
    private CatalogService catalogService;
    @Autowired
    private DepartmentService departmentService;
    @Autowired
    private DeviceService deviceService;

    @Override
    public void syncCatolog() {
        List<Catalog> catalogs = OpenIotApi.queryCatalogInfoList();
        if (catalogs.isEmpty()) {
            return;
        }
        List<Catalog> children = catalogs.get(0).getChildren();
        List<com.zdww.agro.iotserver.entity.Catalog> catalogList = new ArrayList<>();
        for (Catalog catalog : children) {
            com.zdww.agro.iotserver.entity.Catalog cata = new com.zdww.agro.iotserver.entity.Catalog()
                    .setCatalogName(catalog.getCatalog_name()).setCatalogType(catalog.getCatalog_type()).setCatalogNumber(catalog.getCatalog_number()).setIcon(catalog.getIcon()).setState(catalog.getState());
            catalogList.add(cata);
        }
        catalogService.saveOrUpdateBatch(catalogList);
    }

    @Override
    public void syncDepertment() {
        List<Unit> units = OpenIotApi.queryUnitInfoList("", "");
        List<Department> departments = new ArrayList<>();
        for (Unit unit : units) {
            Department department = new Department().setUnitId(unit.getUnit_id()).setUnitUuid(unit.getUnit_uuid()).setDeviceCount(unit.getDeviceCount()).setGroupUuid(unit.getGroup_uuid()).setUnitAddress(unit.getUnit_address()).setOnlineDeviceCount(unit.getOnlineDeviceCount()).setUnitContact(unit.getUnit_contact()).setUnitName(unit.getUnit_name()).setUnitPhone(unit.getUnit_phone()).setUnitCreatetime(unit.getUnit_createtime()).setUnitState(unit.getUnit_state());
            departments.add(department);
        }
        departmentService.saveOrUpdateBatch(departments);
    }

    @Override
    public void syncDevice() {
        // 设备需要分页进行处理 每次处理20条数据
        int page = 1;
        List<DeviceInfo> deviceInfos;
        do {
            deviceInfos = OpenIotApi.queryDeviceInfoList(page, 200);
            List<Device> devices = new ArrayList<>();
            for (DeviceInfo deviceInfo : deviceInfos) {
                if(!"05".equals(deviceInfo.getCatalog_child())){
                    Device device = new Device()
                            .setId(deviceInfo.getId())
                            .setSbbh(deviceInfo.getSbbh())
                            .setSbmc(deviceInfo.getSbmc())
                            .setSecretkey(deviceInfo.getSecretkey())
                            .setUserUuid(deviceInfo.getUser_uuid())
                            .setOnlinestate(deviceInfo.getOnlinestate())
                            .setState(deviceInfo.getState())
                            .setLat(deviceInfo.getLat())
                            .setLng(deviceInfo.getLng())
                            .setLastdatatime(deviceInfo.getLastdatatime())
                            .setChartUrlNet(deviceInfo.getChart_url_net())
                            .setChartUrl(deviceInfo.getChart_url())
                            .setUnitUuid(deviceInfo.getUnit_uuid())
                            .setUuid(deviceInfo.getUuid())
                            .setCarport(deviceInfo.getCarport())
                            .setIsfee(deviceInfo.getIsfee())
                            .setCreatetime(deviceInfo.getCreatetime())
                            .setCatalogChild(deviceInfo.getCatalog_child())
                            .setSblb(deviceInfo.getSblb())
                            .setAzwz(deviceInfo.getAzwz())
                            .setProductUuid(deviceInfo.getProduct_uuid())
                            .setUpdatetime(deviceInfo.getUpdatetime())
                            .setEquipUuid(deviceInfo.getEquip_uuid())
                            .setSbzt(deviceInfo.getSbzt())
                            .setCatalogParent(deviceInfo.getCatalog_parent())
                            ;
                    devices.add(device);
                }

            }
            deviceService.saveOrUpdateBatch(devices);
            page++;
        } while (!deviceInfos.isEmpty());

    }

    @Override
    public void syncDeviceOnlineState() {
        int page = 1;
        List<DeviceInfo> deviceInfos;
        do {
            deviceInfos = OpenIotApi.queryDeviceInfoList(page, 200);
            List<Device> devices = new ArrayList<>();
            for (DeviceInfo deviceInfo : deviceInfos) {
                if(!"05".equals(deviceInfo.getCatalog_child())){
                    Device device = new Device()
                            .setId(deviceInfo.getId())
                            .setOnlinestate(deviceInfo.getOnlinestate());
                    devices.add(device);
                }

            }
            deviceService.updateDeviceOnlineState(devices);
            page++;
        } while (!deviceInfos.isEmpty());
    }

    @Override
    public void syncDeviceLastData() {
        List<Device> deviceList = deviceService.list();
        for (Device device : deviceList) {
            //如果是视频监控，调取接口获取直播地址
            if("05".equals(device.getCatalogChild())){

//                String deviceId = device.getSbbh() != null ? device.getSbbh().split("_")[0] : "";
//                String channelId = device.getSbbh() != null ? device.getSbbh().split("_")[1] : "";
//                VideoDeviceData videoDeviceData = OpenIotApi.queryVideoDevice(deviceId,channelId);
//                if(videoDeviceData == null){
//                    continue;
//                }
//                deviceService.lambdaUpdate().eq(Device::getId, device.getId())
//                        .set(Device::getLastdata,videoDeviceData.getFmp4())
//                        .set(Device::getLastdatatime, TimeHelper.getCurrentTime())
//                        .update();
            }else{
                DeviceData deviceData = OpenIotApi.queryLastData(device.getSbbh());
                //log.info("最新数据======"+ TimeHelper.getCurrentTime(),deviceData != null ? deviceData.toString():"");
                if (deviceData == null) {
                    continue;
                }

                List<DataItem> dataItems = deviceData.getDataItems();
                device.setLastdata(JSON.toJSONString(dataItems));
                deviceService.lambdaUpdate().eq(Device::getId, device.getId())
                        .set(Device::getLastdata,JSON.toJSONString(dataItems))
                        .set(Device::getLastdatatime, deviceData.getDataTime())
                        .update();
            }

        }
    }

    @Override
    public void excuteGetDeviceInfo() {
        // 设备需要分页进行处理 每次处理20条数据
        int page = 1;
        List<DeviceInfo> deviceInfos;
        do {
            deviceInfos = OpenIotApi.queryDeviceInfoList(page, 500);
            log.info("page===="+page);
            for(DeviceInfo deviceInfo : deviceInfos){
                log.info("获取到的设备===="+deviceInfo.getSbmc()+" : "+deviceInfo.getSbbh());
            }

            page++;
        } while (!deviceInfos.isEmpty());


    }

    @Override
    public void excuteGetDeviceDataInfo(String sbhh) {
        DeviceData deviceData = OpenIotApi.queryLastData(sbhh);
        if(deviceData != null){
            if(null != deviceData.getDataItems()){
                List<DataItem> list = deviceData.getDataItems();
                for(DataItem dataItem : list){
                    log.info("获取到的设备的监测数据===="+dataItem.toString());
                }
            }
        }

    }


}
