package com.zdww.agro.iotserver.vo;

import lombok.Data;

import java.util.List;

@Data
public class DeviceHisDataVO {

    private List<String> collectTimeList;
    private List<Double> valueList;
}
