package com.gsww.iot.model;

public class Unit {

    private Integer onlineDeviceCount;
    private Integer deviceCount;
    private String unit_name;
    private String unit_address;
    private String unit_contact;
    private String group_uuid;
    private String unit_state;
    private String unit_uuid;
    private Long unit_id;
    private String unit_phone;
    private String unit_createtime;

    public String getUnit_name() {
        return unit_name;
    }

    public void setUnit_name(String unit_name) {
        this.unit_name = unit_name;
    }

    public String getUnit_address() {
        return unit_address;
    }

    public void setUnit_address(String unit_address) {
        this.unit_address = unit_address;
    }

    public String getUnit_contact() {
        return unit_contact;
    }

    public void setUnit_contact(String unit_contact) {
        this.unit_contact = unit_contact;
    }

    public String getGroup_uuid() {
        return group_uuid;
    }

    public void setGroup_uuid(String group_uuid) {
        this.group_uuid = group_uuid;
    }

    public String getUnit_state() {
        return unit_state;
    }

    public void setUnit_state(String unit_state) {
        this.unit_state = unit_state;
    }

    public String getUnit_uuid() {
        return unit_uuid;
    }

    public void setUnit_uuid(String unit_uuid) {
        this.unit_uuid = unit_uuid;
    }

    public Long getUnit_id() {
        return unit_id;
    }

    public void setUnit_id(Long unit_id) {
        this.unit_id = unit_id;
    }

    public String getUnit_phone() {
        return unit_phone;
    }

    public void setUnit_phone(String unit_phone) {
        this.unit_phone = unit_phone;
    }

    public String getUnit_createtime() {
        return unit_createtime;
    }

    public void setUnit_createtime(String unit_createtime) {
        this.unit_createtime = unit_createtime;
    }

    public Integer getOnlineDeviceCount() {
        return onlineDeviceCount;
    }

    public void setOnlineDeviceCount(Integer onlineDeviceCount) {
        this.onlineDeviceCount = onlineDeviceCount;
    }

    public Integer getDeviceCount() {
        return deviceCount;
    }

    public void setDeviceCount(Integer deviceCount) {
        this.deviceCount = deviceCount;
    }
}
