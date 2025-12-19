package com.zdww.agro.iotserver.vo;

import lombok.Data;

import java.util.List;

@Data
public class DeciveCityVO {

    private String city;
    private String areaCode;
    private Long deviceNum;
    private Long onlineNum;
    private Long offlineNum;
    private List<DeviceTypeDistributeVO> deviceTypeDistributeList;
}
