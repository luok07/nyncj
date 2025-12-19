package com.gsww.iot.model;

import java.util.Date;

public class DeviceInfo {

    private String secretkey;
    private String sbbh;
    private String sbmc;
    private String user_uuid;

    private Integer onlinestate;

    private Long id;

    private String state;

    private String lat;
    private String lng;

    private Date lastdatatime;
    private String chart_url_net;
    private String chart_url;
    private String unit_uuid;
    private String uuid;

    private String carport;

    private String isfee;
    private Date createtime;

    private String catalog_child;
    private Integer sblb;
    private String azwz;
    private String product_uuid;
    private Date updatetime;
    private String equip_uuid;
    private String sbzt;
    private String catalog_parent;

    public String getSbbh() {
        return sbbh;
    }

    public void setSbbh(String sbbh) {
        this.sbbh = sbbh;
    }

    public Date getLastdatatime() {
        return lastdatatime;
    }

    public void setLastdatatime(Date lastdatatime) {
        this.lastdatatime = lastdatatime;
    }

    public String getChart_url_net() {
        return chart_url_net;
    }

    public void setChart_url_net(String chart_url_net) {
        this.chart_url_net = chart_url_net;
    }

    public String getChart_url() {
        return chart_url;
    }

    public void setChart_url(String chart_url) {
        this.chart_url = chart_url;
    }

    public String getUnit_uuid() {
        return unit_uuid;
    }

    public void setUnit_uuid(String unit_uuid) {
        this.unit_uuid = unit_uuid;
    }

    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public String getSbmc() {
        return sbmc;
    }

    public void setSbmc(String sbmc) {
        this.sbmc = sbmc;
    }

    public String getUser_uuid() {
        return user_uuid;
    }

    public void setUser_uuid(String user_uuid) {
        this.user_uuid = user_uuid;
    }

    public Integer getOnlinestate() {
        return onlinestate;
    }

    public void setOnlinestate(Integer onlinestate) {
        this.onlinestate = onlinestate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getLat() {
        return lat;
    }

    public void setLat(String lat) {
        this.lat = lat;
    }

    public String getLng() {
        return lng;
    }

    public void setLng(String lng) {
        this.lng = lng;
    }

    public String getIsfee() {
        return isfee;
    }

    public void setIsfee(String isfee) {
        this.isfee = isfee;
    }

    public Date getCreatetime() {
        return createtime;
    }

    public void setCreatetime(Date createtime) {
        this.createtime = createtime;
    }

    public String getCatalog_child() {
        return catalog_child;
    }

    public void setCatalog_child(String catalog_child) {
        this.catalog_child = catalog_child;
    }

    public Integer getSblb() {
        return sblb;
    }

    public void setSblb(Integer sblb) {
        this.sblb = sblb;
    }

    public String getAzwz() {
        return azwz;
    }

    public void setAzwz(String azwz) {
        this.azwz = azwz;
    }

    public String getProduct_uuid() {
        return product_uuid;
    }

    public void setProduct_uuid(String product_uuid) {
        this.product_uuid = product_uuid;
    }

    public Date getUpdatetime() {
        return updatetime;
    }

    public void setUpdatetime(Date updatetime) {
        this.updatetime = updatetime;
    }

    public String getEquip_uuid() {
        return equip_uuid;
    }

    public void setEquip_uuid(String equip_uuid) {
        this.equip_uuid = equip_uuid;
    }

    public String getSbzt() {
        return sbzt;
    }

    public void setSbzt(String sbzt) {
        this.sbzt = sbzt;
    }

    public String getCatalog_parent() {
        return catalog_parent;
    }

    public void setCatalog_parent(String catalog_parent) {
        this.catalog_parent = catalog_parent;
    }

    public String getSecretkey() {
        return secretkey;
    }

    public void setSecretkey(String secretkey) {
        this.secretkey = secretkey;
    }

    public String getCarport() {
        return carport;
    }

    public void setCarport(String carport) {
        this.carport = carport;
    }
}
