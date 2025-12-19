package com.zdww.agro.iotserver.vo;

import lombok.Data;

@Data
public class DevicePageVO {

    private int id;

    private String sbmc;

    private String sbbh;

    private String catalogName;

    private String catalogChild;

    private String areaCode;

    private String areaName;

    private String unitName;

    private String orgName;

    private String lastdatatime;

    private String onlinestate;

    private String orgId;

    private String customName;

    private String monitorCrop;

    private String monitorTarget;

    private Integer collectFrequency;

    private String isSendProvince;

    private String lastdata;
}
