package com.zdww.agro.iotserver.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import com.gsww.iot.api.OpenIotApi;
import com.gsww.iot.model.DeviceData;
import com.zdww.agro.iotserver.entity.Device;
import com.zdww.agro.iotserver.entity.MongoDeviceData;
import com.zdww.agro.iotserver.service.DeviceHisDataSyncService;
import com.zdww.agro.iotserver.service.DeviceService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class DeviceHisDataSyncServiceImpl implements DeviceHisDataSyncService {

    @Autowired
    private MongoTemplate mongoTemplate;
    @Autowired
    private DeviceService deviceService;

    @Override
    public void syncDeviceHisData() {
        List<Device> list = deviceService.list();
        String startTime = DateUtil.format(DateUtil.yesterday(), "yyyy-MM-dd 00:00:00");
        String endTime = DateUtil.format(DateUtil.date(), "yyyy-MM-dd 00:00:00");
        log.info("历史数据同步，起始时间：{},截止时间：{}", startTime, endTime);

        for (Device device : list) {
            log.info("同步设备 " + device.getSbmc() + " , 编码： " + device.getSbbh());
            oneTask(startTime, endTime, device);
        }

    }

    private void oneTask(String startTime, String endTime, Device device) {
        List<DeviceData> deviceDataList;
        int pageNo = 1;
        int count = 0;
        do {
            deviceDataList = OpenIotApi.queryDeviceHisDataList(device.getSbbh(), pageNo, 200, startTime, endTime);
            for (DeviceData deviceData : deviceDataList) {
                MongoDeviceData mongoDeviceData = BeanUtil.toBean(deviceData, MongoDeviceData.class);
                mongoDeviceData.setId(String.format("%s_%s", deviceData.getDeviceId(), deviceData.getDataTime()));
                // 使用save方法，存在即更新
                mongoTemplate.save(mongoDeviceData);
            }
            pageNo++;
            count += deviceDataList.size();
        } while (ObjectUtil.isNotEmpty(deviceDataList));
        log.info(device.getSbmc() + " 同步数据量：" + count);
    }

}
