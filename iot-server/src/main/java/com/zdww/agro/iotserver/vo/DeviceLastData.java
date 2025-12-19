package com.zdww.agro.iotserver.vo;

import lombok.Data;

@Data
public class DeviceLastData {

    private String collectDate;
    private String deviceType;
    private String deviceName;
    private String lastData;

}
