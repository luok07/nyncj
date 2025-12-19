package com.zdww.agro.iotserver.vo;

import com.gsww.iot.model.DataItem;
import com.zdww.agro.iotserver.entity.Device;
import lombok.Data;

import java.util.List;

@Data
public class DeviceInfoVO extends Device {

    private String unitName;
    private List<DataItem> dataItems;

}
