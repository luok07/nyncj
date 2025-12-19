package com.zdww.agro.iotserver.service;

public interface BasicDataSyncService {

    /**
     * 同步资源目录
     */
    void syncCatolog();

    /**
     * 同步单位信息
     */
    void syncDepertment();

    /**
     * 同步设备信息
     */
    void syncDevice();

    /**
     * 同步设备在线状态
     */
    void syncDeviceOnlineState();

    /**
     * 同步设备最新采集数据
     */
    void syncDeviceLastData();

    /**
     * 测试从市平台拉取的设备
     */
    void excuteGetDeviceInfo();

    /**
     * 测试从市平台拉取的某个设备的监测数据
     */

    void excuteGetDeviceDataInfo(String sbhh);



}
