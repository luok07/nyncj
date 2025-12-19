package com.gsww.iot.model;

import java.util.List;

public class DeviceHisDataDto {

    private Long count;
    private List<DeviceData> list;

    public Long getCount() {
        return count;
    }

    public void setCount(Long count) {
        this.count = count;
    }

    public List<DeviceData> getList() {
        return list;
    }

    public void setList(List<DeviceData> list) {
        this.list = list;
    }
}
