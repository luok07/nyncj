package com.zdww.agro.iotserver.entity;

import com.gsww.iot.model.DataItem;
import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.util.Date;
import java.util.List;

@Data
@Document("device_data")
public class MongoDeviceData {
    // mongo中的数据类型增加id字段，取 deviceId_dataTime,防止数据重复
    private String id;
    private List<DataItem> dataItems;
    private String deviceId;
    private Date dataTime;

    private String deviceName;


}
