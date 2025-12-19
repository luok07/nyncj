package com.zdww.agro.iotserver.vo;

import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class DeviceStatictisVO {

    private String sbbh;

    private String title;

    private List<String> collectTimeList;

    private Map<String,Object> dataList;

}
