package com.zdww.agro.iotserver.vo;

import lombok.Data;

@Data
public class DeviceVO {

    private Long id;
    private String deviceName;
    private String lat;
    private String lng;

}
