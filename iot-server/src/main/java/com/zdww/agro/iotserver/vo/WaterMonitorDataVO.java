package com.zdww.agro.iotserver.vo;

import lombok.Data;
import lombok.experimental.Accessors;

@Accessors(chain = true)
@Data
public class WaterMonitorDataVO {
    // WTemp dissolveO
    private DeviceHisDataVO wTemp;
    private DeviceHisDataVO dissolveO;
}
