package com.zdww.agro.iotserver.vo;

import com.gsww.iot.model.DataItem;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class LastDataVO {

    private Map<String,String> data;
    private List<DataItem> dataItemList;
}
