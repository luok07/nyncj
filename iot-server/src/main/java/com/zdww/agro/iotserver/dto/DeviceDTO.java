package com.zdww.agro.iotserver.dto;

import lombok.Data;

@Data
public class DeviceDTO {

    private long id;

    private String sbmc;

    private String customName;

    private String sbbh;

    private String catalogChild;

    private int orgId;

    private String monitorTarget;

    private String monitorCrop;

    private Integer collectFrequency;

    private String isSendProvince;
}
