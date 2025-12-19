package com.gsww.iot.model;

import java.util.List;

public class DeviceData {

    private List<DataItem> dataItems;
    private String deviceId;
    private String dataTime;

    private String deviceName;

    public List<DataItem> getDataItems() {
        return dataItems;
    }

    public void setDataItems(List<DataItem> dataItems) {
        this.dataItems = dataItems;
    }

    public String getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }

    public String getDataTime() {
        return dataTime;
    }

    public void setDataTime(String dataTime) {
        this.dataTime = dataTime;
    }

    public String getDeviceName() {
        return deviceName;
    }

    public void setDeviceName(String deviceName) {
        this.deviceName = deviceName;
    }

    @Override
    public String toString() {
        return "DeviceData{" +
                "dataItems=" + dataItems +
                ", deviceId='" + deviceId + '\'' +
                ", dataTime='" + dataTime + '\'' +
                ", deviceName='" + deviceName + '\'' +
                '}';
    }
}
