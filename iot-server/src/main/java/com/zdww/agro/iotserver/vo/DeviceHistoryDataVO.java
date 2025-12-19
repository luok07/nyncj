package com.zdww.agro.iotserver.vo;

import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class DeviceHistoryDataVO {

    private String sbmc;

    private List<String> collectTimeList;

    private Map<String,Object> dataList;
}
