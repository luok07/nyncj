package com.zdww.agro.iotserver.service;

public interface ScheduleTaskService {

    boolean startCorn(String taskCode);

    boolean stopCorn(String taskCode);

    void excuteOnce();

    void excuteLastData();

    void excuteDevice();

    void excuteGetDeviceInfo();

    void excuteGetDeviceDataInfo(String sbbh);

}
