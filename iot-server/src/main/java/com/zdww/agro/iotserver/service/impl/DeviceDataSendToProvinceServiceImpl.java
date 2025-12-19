package com.zdww.agro.iotserver.service.impl;

import cn.hutool.json.JSONObject;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.gsww.iot.api.OpenIotApi;
import com.gsww.iot.model.DataItem;
import com.gsww.iot.model.DeviceData;
import com.gsww.iot.model.ProvinceSendResult;
import com.zdww.agro.iotserver.entity.Device;
import com.zdww.agro.iotserver.entity.SendToProvinceLog;
import com.zdww.agro.iotserver.service.DeviceDataSendToProvinceService;
import com.zdww.agro.iotserver.service.DeviceService;
import com.zdww.agro.iotserver.service.SendToProvinceLogService;
import com.zdww.agro.utils.TimeHelper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Slf4j
@Service
public class DeviceDataSendToProvinceServiceImpl implements DeviceDataSendToProvinceService{

    @Autowired
    private DeviceService deviceService;
    @Autowired
    private SendToProvinceLogService sendToProvinceLogService;







    public void sendDeviceToProvince(String minute) {

        List<Device> deviceList = deviceService.lambdaQuery().eq(Device::getIsSendProvince,"1").eq(Device::getCollectFrequency,minute).list();
        for (Device device : deviceList) {
            DeviceData deviceData = OpenIotApi.queryLastData(device.getSbbh());
            //log.info("最新数据======"+ TimeHelper.getCurrentTime(),deviceData != null ? deviceData.toString():"");
            if (deviceData == null) {
                continue;
            }

            String[] array = device.getMonitorTarget().split("，");
            ArrayList<String> keyList = new ArrayList<>(Arrays.asList(array));

            List<DataItem> dataItems = deviceData.getDataItems();
            HashMap<String,Object> dataMap = new HashMap<>();
            HashMap<String,Object> originMap = new HashMap<>();
            for(DataItem dataItem : dataItems){
                originMap.put(dataItem.getKey(),dataItem.getValue());
                for(String key : keyList){
                    if(dataItem.getKey().equals(key)){
                        dataMap.put(dataItem.getKey(),dataItem.getValue());
                    }
                }

            }

            log.info("开始向省平台推送===================info"+dataMap.toString());
            ProvinceSendResult res = OpenIotApi.sendToProvince(dataMap,device.getSbbh());
            log.info("向省平台推送结果===================info"+res.toString());

            QueryWrapper<SendToProvinceLog> queryWrapper = new QueryWrapper<>();
            queryWrapper.eq("sbbh",device.getSbbh());
            SendToProvinceLog sendToProvinceLog = sendToProvinceLogService.getOne(queryWrapper);
            JSONObject jsonObject1 = new JSONObject(dataMap);
            JSONObject jsonObject2 = new JSONObject(originMap);
            if(sendToProvinceLog == null){
                sendToProvinceLog = new SendToProvinceLog();
                sendToProvinceLog.setStartTime(TimeHelper.getCurrentTime());
                sendToProvinceLog.setSbbh(device.getSbbh());
                sendToProvinceLog.setContent("code="+res.getCode()+",desc="+res.getDesc());
                sendToProvinceLog.setMonitorTarget(jsonObject1.toString());
                sendToProvinceLog.setOriginMonitorTarget(jsonObject2.toString());
                sendToProvinceLogService.save(sendToProvinceLog);
            }else{
                sendToProvinceLog.setStartTime(TimeHelper.getCurrentTime());
                sendToProvinceLog.setContent("code="+res.getCode()+",desc="+res.getDesc());
                sendToProvinceLog.setMonitorTarget(jsonObject1.toString());
                sendToProvinceLog.setOriginMonitorTarget(jsonObject2.toString());
                sendToProvinceLogService.updateById(sendToProvinceLog);
            }


        }
    }




}
